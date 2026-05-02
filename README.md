# Hibernate HQL Project - Transport Entity

## Project Overview
This is a Maven-based Hibernate project that demonstrates Hibernate Query Language (HQL) operations on a Transport entity class. The project is built for FSAD End Semester Lab examination.

## Database Configuration
- **Database Name**: `fsadendexam`
- **Host**: localhost
- **Port**: 3306
- **Username**: root
- **Password**: root (configurable in `hibernate.cfg.xml`)

## Project Structure
```
2400030123-fsad-end-sem-lab/
├── pom.xml                                    # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/klef/fsad/exam/
│   │   │       ├── Transport.java             # Entity class
│   │   │       ├── ClientDemo.java            # Demo class with HQL operations
│   │   │       └── HibernateUtil.java         # Utility class
│   │   └── resources/
│   │       └── hibernate.cfg.xml              # Hibernate configuration
│   └── test/
└── README.md                                   # This file
```

## Entity Class: Transport
The Transport class represents a transportation record with the following attributes:

| Attribute | Type | Description |
|-----------|------|-------------|
| id | Long | Primary key (auto-generated) |
| name | String | Name of the transport/shipment |
| date | LocalDate | Date of transport |
| status | String | Status (In Transit, Completed, Pending, etc.) |
| origin | String | Origin location |
| destination | String | Destination location |
| vehicleType | String | Type of vehicle (Truck, Van, Container, etc.) |
| driverName | String | Name of the driver |
| capacity | Integer | Vehicle capacity |
| currentLoad | Integer | Current load in vehicle |
| cost | Double | Cost of transportation |
| description | String | Additional description |

## Key Features

### 1. Insert Records Using Persistent Object
- The `insertTransportRecord()` method demonstrates inserting a Transport object using Hibernate's `save()` method
- Supports transaction management with commit and rollback

### 2. View All Records (Without WHERE Clause)
- `viewAllTransports()` - Uses HQL query `FROM Transport` to fetch all records
- `viewAllTransportsWithNamedParams()` - Demonstrates fetching using `SELECT` with named parameters

### 3. HQL with Named Parameters
- `viewTransportsByStatus()` - Filters by status using named parameter `:statusParam`
- `viewTransportsByDestination()` - Filters by destination using named parameter `:destinationParam`

### 4. Additional Features
- `getTransportCount()` - Count total records using HQL `SELECT COUNT()`
- Exception handling and transaction management
- Formatted output for better readability

## Building the Project

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher
- MySQL 5.7 or higher
- MySQL JDBC Driver

### Setup Steps

1. **Create Database**:
   ```sql
   CREATE DATABASE fsadendexam;
   ```

2. **Configure Database Connection**:
   Edit `src/main/resources/hibernate.cfg.xml` if using different credentials:
   ```xml
   <property name="hibernate.connection.url">jdbc:mysql://localhost:3306/fsadendexam</property>
   <property name="hibernate.connection.username">root</property>
   <property name="hibernate.connection.password">root</property>
   ```

3. **Build with Maven**:
   ```bash
   mvn clean install
   ```

4. **Run the Application**:
   ```bash
   mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
   ```

## HQL Queries Demonstrated

### 1. Insert Records
```java
// Using persistent object
Transport transport = new Transport(...);
session.save(transport);
```

### 2. Fetch All Records (No WHERE Clause)
```java
// HQL Query
String hqlQuery = "FROM Transport";
Query<Transport> query = session.createQuery(hqlQuery, Transport.class);
List<Transport> transports = query.getResultList();
```

### 3. Named Parameters Query
```java
// HQL Query with named parameter
String hqlQuery = "FROM Transport t WHERE t.status = :statusParam";
Query<Transport> query = session.createQuery(hqlQuery, Transport.class);
query.setParameter("statusParam", "In Transit");
List<Transport> transports = query.getResultList();
```

### 4. Count Records
```java
// HQL Count Query
String hqlQuery = "SELECT COUNT(t) FROM Transport t";
Query<Long> query = session.createQuery(hqlQuery, Long.class);
Long count = query.getSingleResult();
```

## Dependencies

| Dependency | Version | Purpose |
|------------|---------|---------|
| Hibernate Core | 5.6.14.Final | ORM Framework |
| MySQL Connector | 8.0.33 | Database Driver |
| SLF4J | 1.7.36 | Logging |
| JUnit | 4.13.2 | Testing |

## Execution Flow in ClientDemo

1. Insert multiple transport records
2. Fetch all records without WHERE clause
3. Fetch all records using named parameters
4. Get total record count
5. Filter records by status (In Transit, Completed)
6. Filter records by destination (Delhi, Pune)

## Package Information
- **Package Name**: `com.klef.fsad.exam`
- **Entity Class**: `Transport.java`
- **Demo Class**: `ClientDemo.java`
- **Utility Class**: `HibernateUtil.java`

## Database Auto-DDL
The project uses `hbm2ddl.auto = update`, which means:
- Tables are automatically created on first run
- Schema updates are applied on subsequent runs
- Existing data is preserved

## Logging
The project uses SLF4J with simple binding for logging. Hibernate SQL statements are formatted and displayed for debugging purposes.

## Error Handling
- All database operations include try-catch blocks
- Transaction rollback on errors
- Detailed error messages printed to console

## Future Enhancements
- Implement update operations
- Implement delete operations with HQL
- Add pagination support
- Add sorting capabilities
- Implement custom queries with joins
- Add date-range filtering

## Author
FSAD End Semester Lab Examination - 2026

## Repository
GitHub Repository: `2400030123-FSADENDSEMLAB`

## Notes
- Ensure MySQL service is running before executing the application
- Update database credentials if different from defaults
- The first run may take longer as Hibernate creates tables
- Check Hibernate logs for SQL generation and execution details

---
**Last Updated**: May 2, 2026
