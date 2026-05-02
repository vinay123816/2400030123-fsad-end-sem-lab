package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

/**
 * Advanced HQL Operations - Reference Examples
 * 
 * This class demonstrates advanced HQL operations that can be used
 * with the Transport entity. These are reference examples for students.
 */
public class AdvancedHQLOperations {

    /**
     * Example 1: HQL with Multiple Named Parameters
     */
    public static void queryWithMultipleParams(Session session) {
        String hql = "FROM Transport t WHERE t.status = :status AND t.destination = :dest";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        query.setParameter("status", "In Transit");
        query.setParameter("dest", "Delhi");
        
        List<Transport> results = query.getResultList();
        System.out.println("Records matching status and destination: " + results.size());
    }

    /**
     * Example 2: HQL with IN Clause
     */
    public static void queryWithInClause(Session session) {
        String hql = "FROM Transport t WHERE t.status IN (:statuses)";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        query.setParameter("statuses", List.of("In Transit", "Pending"));
        
        List<Transport> results = query.getResultList();
        System.out.println("Records with specified statuses: " + results.size());
    }

    /**
     * Example 3: HQL with LIKE Clause
     */
    public static void queryWithLike(Session session) {
        String hql = "FROM Transport t WHERE t.name LIKE :namePattern";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        query.setParameter("namePattern", "%Cargo%");
        
        List<Transport> results = query.getResultList();
        System.out.println("Records with 'Cargo' in name: " + results.size());
    }

    /**
     * Example 4: HQL with ORDER BY
     */
    public static void queryWithOrderBy(Session session) {
        String hql = "FROM Transport t ORDER BY t.date DESC";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        
        List<Transport> results = query.getResultList();
        System.out.println("Records ordered by date (descending): " + results.size());
    }

    /**
     * Example 5: HQL with BETWEEN
     */
    public static void queryWithBetween(Session session) {
        String hql = "FROM Transport t WHERE t.cost BETWEEN :minCost AND :maxCost";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        query.setParameter("minCost", 1000.0);
        query.setParameter("maxCost", 2500.0);
        
        List<Transport> results = query.getResultList();
        System.out.println("Records within cost range: " + results.size());
    }

    /**
     * Example 6: HQL with PROJECTION (SELECT specific columns)
     */
    public static void queryWithProjection(Session session) {
        String hql = "SELECT t.id, t.name, t.destination FROM Transport t";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        
        List<Object[]> results = query.getResultList();
        for (Object[] row : results) {
            System.out.println("ID: " + row[0] + ", Name: " + row[1] + ", Destination: " + row[2]);
        }
    }

    /**
     * Example 7: HQL with GROUP BY and HAVING
     */
    public static void queryWithGroupBy(Session session) {
        String hql = "SELECT t.destination, COUNT(t) FROM Transport t GROUP BY t.destination HAVING COUNT(t) > 1";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        
        List<Object[]> results = query.getResultList();
        System.out.println("Destinations with more than 1 transport: ");
        for (Object[] row : results) {
            System.out.println(row[0] + ": " + row[1]);
        }
    }

    /**
     * Example 8: HQL with DISTINCT
     */
    public static void queryWithDistinct(Session session) {
        String hql = "SELECT DISTINCT t.status FROM Transport t";
        Query<String> query = session.createQuery(hql, String.class);
        
        List<String> statuses = query.getResultList();
        System.out.println("Distinct statuses: " + statuses);
    }

    /**
     * Example 9: HQL with LIMIT and OFFSET (Pagination)
     */
    public static void queryWithPagination(Session session, int pageNumber, int pageSize) {
        String hql = "FROM Transport t";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        
        // setFirstResult for OFFSET
        query.setFirstResult((pageNumber - 1) * pageSize);
        // setMaxResults for LIMIT
        query.setMaxResults(pageSize);
        
        List<Transport> results = query.getResultList();
        System.out.println("Page " + pageNumber + " with " + pageSize + " records: " + results.size());
    }

    /**
     * Example 10: HQL with NULL Check
     */
    public static void queryWithNullCheck(Session session) {
        String hql = "FROM Transport t WHERE t.description IS NOT NULL";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        
        List<Transport> results = query.getResultList();
        System.out.println("Records with description: " + results.size());
    }

    /**
     * Example 11: HQL with String Functions
     */
    public static void queryWithStringFunctions(Session session) {
        String hql = "SELECT UPPER(t.name), LENGTH(t.name) FROM Transport t";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        
        List<Object[]> results = query.getResultList();
        for (Object[] row : results) {
            System.out.println("Upper: " + row[0] + ", Length: " + row[1]);
        }
    }

    /**
     * Example 12: HQL with Numeric Aggregate Functions
     */
    public static void queryWithAggregates(Session session) {
        String hql = "SELECT COUNT(t), SUM(t.cost), AVG(t.cost), MIN(t.cost), MAX(t.cost) FROM Transport t";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        
        Object[] result = query.uniqueResult();
        if (result != null) {
            System.out.println("Count: " + result[0]);
            System.out.println("Sum: " + result[1]);
            System.out.println("Average: " + result[2]);
            System.out.println("Min: " + result[3]);
            System.out.println("Max: " + result[4]);
        }
    }

    /**
     * Example 13: HQL with Date Functions
     */
    public static void queryWithDateFunctions(Session session, int year, int month) {
        String hql = "FROM Transport t WHERE YEAR(t.date) = :year AND MONTH(t.date) = :month";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        query.setParameter("year", year);
        query.setParameter("month", month);
        
        List<Transport> results = query.getResultList();
        System.out.println("Records for " + year + "-" + month + ": " + results.size());
    }

    /**
     * Example 14: HQL with CASE Statement
     */
    public static void queryWithCaseStatement(Session session) {
        String hql = "SELECT t.id, t.name, " +
                "CASE WHEN t.cost > 2500 THEN 'Expensive' " +
                "     WHEN t.cost > 1500 THEN 'Moderate' " +
                "     ELSE 'Cheap' END " +
                "FROM Transport t";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        
        List<Object[]> results = query.getResultList();
        for (Object[] row : results) {
            System.out.println("ID: " + row[0] + ", Name: " + row[1] + ", Category: " + row[2]);
        }
    }

    /**
     * Example 15: HQL UPDATE Statement
     */
    public static void updateWithHQL(Session session) {
        String hql = "UPDATE Transport t SET t.status = :newStatus WHERE t.status = :oldStatus";
        Query<?> query = session.createQuery(hql);
        query.setParameter("newStatus", "Updated");
        query.setParameter("oldStatus", "Pending");
        
        int updatedRows = query.executeUpdate();
        System.out.println("Updated rows: " + updatedRows);
    }

    /**
     * Example 16: HQL DELETE Statement
     */
    public static void deleteWithHQL(Session session) {
        String hql = "DELETE FROM Transport t WHERE t.status = :status";
        Query<?> query = session.createQuery(hql);
        query.setParameter("status", "Cancelled");
        
        int deletedRows = query.executeUpdate();
        System.out.println("Deleted rows: " + deletedRows);
    }

    /**
     * Example 17: Named Query (Can be defined in annotations)
     * 
     * Usage: Define in Transport class:
     * @NamedQuery(name = "findByStatus", 
     *             query = "FROM Transport t WHERE t.status = :status")
     */
    public static void namedQueryExample(Session session) {
        Query<Transport> query = session.getNamedQuery("findByStatus");
        query.setParameter("status", "In Transit");
        
        List<Transport> results = query.getResultList();
        System.out.println("Results from named query: " + results.size());
    }

    /**
     * Example 18: HQL with Complex WHERE Clause
     */
    public static void complexWhereClause(Session session) {
        String hql = "FROM Transport t WHERE " +
                "(t.status = :status OR t.status = :status2) AND " +
                "t.cost > :minCost AND " +
                "t.destination IN (:destinations)";
        
        Query<Transport> query = session.createQuery(hql, Transport.class);
        query.setParameter("status", "In Transit");
        query.setParameter("status2", "Pending");
        query.setParameter("minCost", 1500.0);
        query.setParameter("destinations", List.of("Delhi", "Pune", "Mumbai"));
        
        List<Transport> results = query.getResultList();
        System.out.println("Complex query results: " + results.size());
    }

    /**
     * Example 19: HQL Subquery
     */
    public static void subqueryExample(Session session) {
        String hql = "FROM Transport t WHERE t.cost > " +
                "(SELECT AVG(t2.cost) FROM Transport t2)";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        
        List<Transport> results = query.getResultList();
        System.out.println("Records with above average cost: " + results.size());
    }

    /**
     * Example 20: Performance Tips
     */
    public static void performanceTips(Session session) {
        // Tip 1: Use setReadOnly for read-only operations
        String hql = "FROM Transport t";
        Query<Transport> query = session.createQuery(hql, Transport.class);
        query.setReadOnly(true);
        
        // Tip 2: Set batch size
        query.setFetchSize(10);
        
        // Tip 3: Use setMaxResults to limit results
        query.setMaxResults(100);
        
        List<Transport> results = query.getResultList();
        System.out.println("Performance optimized query: " + results.size());
    }
}
