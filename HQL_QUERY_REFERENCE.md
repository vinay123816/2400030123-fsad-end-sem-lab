# HQL Query Reference Guide

## Overview of HQL (Hibernate Query Language)

HQL is an object-oriented query language similar to SQL, but works with persistent objects instead of database tables.

---

## Basic Syntax

```
FROM EntityName [AS alias]
SELECT [DISTINCT] property [AS propertyAlias]
WHERE conditions
GROUP BY property [HAVING conditions]
ORDER BY property [ASC | DESC]
```

---

## Query Categories

### 1. SELECT Queries (Read Operations)

#### 1.1 Fetch All Records
```java
// Basic query
String hql = "FROM Transport";
Query<Transport> query = session.createQuery(hql, Transport.class);
List<Transport> results = query.getResultList();

// With SELECT keyword (explicit)
String hql = "SELECT t FROM Transport t";
```

#### 1.2 With WHERE Clause
```java
String hql = "FROM Transport t WHERE t.status = :statusParam";
Query<Transport> query = session.createQuery(hql, Transport.class);
query.setParameter("statusParam", "In Transit");
List<Transport> results = query.getResultList();
```

#### 1.3 Multiple Conditions (AND/OR)
```java
String hql = "FROM Transport t WHERE (t.status = :status OR t.status = :status2) " +
             "AND t.cost > :minCost";
```

#### 1.4 IN Clause
```java
String hql = "FROM Transport t WHERE t.status IN (:statusList)";
query.setParameter("statusList", Arrays.asList("In Transit", "Pending"));
```

#### 1.5 LIKE Pattern Matching
```java
String hql = "FROM Transport t WHERE t.name LIKE :namePattern";
query.setParameter("namePattern", "%Cargo%");
// Results: 'Express Cargo', 'Cargo Service', etc.
```

#### 1.6 BETWEEN Clause
```java
String hql = "FROM Transport t WHERE t.cost BETWEEN :minCost AND :maxCost";
query.setParameter("minCost", 1000.0);
query.setParameter("maxCost", 2500.0);
```

#### 1.7 IS NULL / IS NOT NULL
```java
String hql = "FROM Transport t WHERE t.description IS NOT NULL";
String hql = "FROM Transport t WHERE t.driverName IS NULL";
```

#### 1.8 ORDER BY
```java
String hql = "FROM Transport t ORDER BY t.date DESC";
String hql = "FROM Transport t ORDER BY t.cost ASC, t.date DESC";
```

#### 1.9 Pagination (LIMIT and OFFSET)
```java
Query<Transport> query = session.createQuery("FROM Transport t", Transport.class);
query.setFirstResult(0);      // OFFSET 0
query.setMaxResults(10);      // LIMIT 10
List<Transport> page = query.getResultList();
```

#### 1.10 DISTINCT
```java
String hql = "SELECT DISTINCT t.status FROM Transport t";
Query<String> query = session.createQuery(hql, String.class);
List<String> statuses = query.getResultList();
```

### 2. Projection Queries (SELECT Specific Columns)

```java
// Select single property
String hql = "SELECT t.name FROM Transport t";
Query<String> query = session.createQuery(hql, String.class);
List<String> names = query.getResultList();

// Select multiple properties
String hql = "SELECT t.id, t.name, t.destination FROM Transport t";
Query<Object[]> query = session.createQuery(hql, Object[].class);
List<Object[]> results = query.getResultList();
// Access: row[0], row[1], row[2]

// Select with alias
String hql = "SELECT new map(t.id as id, t.name as name) FROM Transport t";
```

### 3. Aggregate Functions

#### 3.1 COUNT
```java
String hql = "SELECT COUNT(t) FROM Transport t";
Long count = session.createQuery(hql, Long.class).getSingleResult();

String hql = "SELECT COUNT(t) FROM Transport t WHERE t.status = :status";
```

#### 3.2 SUM
```java
String hql = "SELECT SUM(t.cost) FROM Transport t";
Double totalCost = session.createQuery(hql, Double.class).getSingleResult();
```

#### 3.3 AVG
```java
String hql = "SELECT AVG(t.cost) FROM Transport t";
Double avgCost = session.createQuery(hql, Double.class).getSingleResult();
```

#### 3.4 MIN / MAX
```java
String hql = "SELECT MIN(t.cost) FROM Transport t";
Double minCost = session.createQuery(hql, Double.class).getSingleResult();

String hql = "SELECT MAX(t.capacity) FROM Transport t";
Integer maxCapacity = session.createQuery(hql, Integer.class).getSingleResult();
```

#### 3.5 Multiple Aggregates
```java
String hql = "SELECT COUNT(t), SUM(t.cost), AVG(t.cost), MIN(t.cost), MAX(t.cost) " +
             "FROM Transport t";
Object[] result = session.createQuery(hql, Object[].class).uniqueResult();
```

### 4. GROUP BY and HAVING

```java
// Group by status
String hql = "SELECT t.status, COUNT(t) FROM Transport t GROUP BY t.status";
List<Object[]> results = session.createQuery(hql, Object[].class).getResultList();
// Results: ("In Transit", 2), ("Pending", 1), etc.

// With HAVING clause
String hql = "SELECT t.destination, COUNT(t) FROM Transport t " +
             "GROUP BY t.destination HAVING COUNT(t) > 1";
```

### 5. String Functions

```java
// UPPER / LOWER
String hql = "SELECT UPPER(t.name) FROM Transport t";
String hql = "SELECT LOWER(t.destination) FROM Transport t";

// LENGTH
String hql = "SELECT t.name, LENGTH(t.name) FROM Transport t";

// SUBSTRING
String hql = "SELECT SUBSTRING(t.name, 1, 5) FROM Transport t";

// CONCAT
String hql = "SELECT CONCAT(t.origin, ' -> ', t.destination) FROM Transport t";

// TRIM / LTRIM / RTRIM
String hql = "SELECT TRIM(t.name) FROM Transport t";
```

### 6. Date Functions

```java
// YEAR / MONTH / DAY
String hql = "SELECT t FROM Transport t WHERE YEAR(t.date) = 2026";
String hql = "SELECT t FROM Transport t WHERE MONTH(t.date) = 5";

// CURRENT_DATE / CURRENT_TIMESTAMP
String hql = "SELECT t FROM Transport t WHERE t.date > CURRENT_DATE";

// Date arithmetic
String hql = "SELECT t FROM Transport t WHERE t.date < CURRENT_DATE - 7";
```

### 7. Conditional Expressions (CASE)

```java
String hql = "SELECT t.name, " +
             "CASE WHEN t.cost > 2500 THEN 'Expensive' " +
             "     WHEN t.cost > 1500 THEN 'Moderate' " +
             "     ELSE 'Cheap' END as priceCategory " +
             "FROM Transport t";
```

### 8. Subqueries

```java
// Get records with above-average cost
String hql = "FROM Transport t WHERE t.cost > (SELECT AVG(t2.cost) FROM Transport t2)";

// Get records for top destinations
String hql = "FROM Transport t WHERE t.destination IN " +
             "(SELECT t2.destination FROM Transport t2 GROUP BY t2.destination " +
             "HAVING COUNT(t2) > 1)";
```

---

## UPDATE and DELETE Queries

### UPDATE
```java
String hql = "UPDATE Transport t SET t.status = :newStatus WHERE t.status = :oldStatus";
Query<?> query = session.createQuery(hql);
query.setParameter("newStatus", "Updated");
query.setParameter("oldStatus", "Pending");
int updatedCount = query.executeUpdate();
```

### DELETE
```java
String hql = "DELETE FROM Transport t WHERE t.status = :status";
Query<?> query = session.createQuery(hql);
query.setParameter("status", "Cancelled");
int deletedCount = query.executeUpdate();
```

---

## Named Parameters (Best Practice)

### Positional Parameters (Avoid)
```java
String hql = "FROM Transport t WHERE t.status = ? AND t.destination = ?";
query.setParameter(0, "In Transit");
query.setParameter(1, "Delhi");
```

### Named Parameters (Recommended)
```java
String hql = "FROM Transport t WHERE t.status = :status AND t.destination = :destination";
query.setParameter("status", "In Transit");
query.setParameter("destination", "Delhi");
```

### Multiple Value Parameters
```java
String hql = "FROM Transport t WHERE t.status IN (:statusList)";
query.setParameter("statusList", Arrays.asList("In Transit", "Pending", "Completed"));
```

---

## Query Configuration Methods

```java
// Set result limit
query.setMaxResults(10);

// Set offset for pagination
query.setFirstResult(20);

// Set fetch size for batch loading
query.setFetchSize(50);

// Set read-only mode (performance optimization)
query.setReadOnly(true);

// Get single result
Transport transport = query.uniqueResult();

// Get list
List<Transport> list = query.getResultList();

// Get first result
Transport firstResult = query.getResultList().stream()
                              .findFirst()
                              .orElse(null);

// Scroll results
ScrollableResults sr = query.scroll();
```

---

## Common Query Patterns

### Pattern 1: Simple Fetch All
```java
String hql = "FROM Transport";
List<Transport> all = session.createQuery(hql, Transport.class).getResultList();
```

### Pattern 2: Fetch with Filter
```java
String hql = "FROM Transport t WHERE t.destination = :dest";
Query<Transport> query = session.createQuery(hql, Transport.class);
query.setParameter("dest", "Delhi");
List<Transport> filtered = query.getResultList();
```

### Pattern 3: Count with Filter
```java
String hql = "SELECT COUNT(t) FROM Transport t WHERE t.status = :status";
Long count = session.createQuery(hql, Long.class)
                    .setParameter("status", "In Transit")
                    .getSingleResult();
```

### Pattern 4: Paginated Results
```java
int pageSize = 10;
int pageNumber = 2;
List<Transport> page = session.createQuery("FROM Transport t ORDER BY t.id", Transport.class)
    .setFirstResult((pageNumber - 1) * pageSize)
    .setMaxResults(pageSize)
    .getResultList();
```

### Pattern 5: Aggregation
```java
String hql = "SELECT new map(" +
             "t.destination as destination, " +
             "COUNT(t) as count, " +
             "AVG(t.cost) as avgCost) " +
             "FROM Transport t GROUP BY t.destination";
List<Map> stats = session.createQuery(hql, Map.class).getResultList();
```

---

## Best Practices

1. **Use Named Parameters**: Always use named parameters instead of positional
2. **Set Read-Only for Reads**: Use `setReadOnly(true)` for read-only queries
3. **Use Pagination**: Always limit results with `setMaxResults()`
4. **Avoid N+1 Queries**: Use joins to fetch related data
5. **Use Projections**: Select only needed columns
6. **Index Frequently Queried Columns**: Add @Index on entity properties
7. **Use DISTINCT Carefully**: Only when necessary
8. **Cache Query Results**: For frequently run queries
9. **Use Native Queries Sparingly**: Use HQL for ORM benefits
10. **Transaction Management**: Always manage transactions properly

---

## Query Optimization Tips

```java
// Fetch with JOIN
String hql = "SELECT t FROM Transport t JOIN t.related r WHERE r.id = :id";

// Use projection to reduce data transfer
String hql = "SELECT t.id, t.name FROM Transport t";

// Set fetch size for batch processing
query.setFetchSize(100);

// Use setReadOnly for large result sets
query.setReadOnly(true);

// Use DISTINCT carefully
String hql = "SELECT DISTINCT t.destination FROM Transport t";
```

---

## Error Handling

```java
try {
    List<Transport> results = session.createQuery(hqlQuery, Transport.class)
                                     .getResultList();
} catch (Exception e) {
    // Handle query execution errors
    System.err.println("Query error: " + e.getMessage());
}
```

---

## References

- [Hibernate HQL Reference](https://docs.jboss.org/hibernate/orm/5.6/userguide/html_single/Hibernate_User_Guide.html#hql)
- [JPA Query Language](https://jakarta.ee/specifications/persistence/3.0/jakarta-persistence-spec-3.0.html)

---

**Last Updated**: May 2, 2026
