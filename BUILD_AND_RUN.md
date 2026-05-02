# Build and Run Guide

## Prerequisites

Before running this project, ensure you have the following installed:

1. **Java Development Kit (JDK) 11 or higher**
   ```bash
   java -version
   ```

2. **Maven 3.6 or higher**
   ```bash
   mvn -version
   ```

3. **MySQL Server 5.7 or higher**
   ```bash
   mysql --version
   ```

4. **MySQL Running**
   - Windows: Start MySQL service from Services
   - Mac/Linux: `sudo systemctl start mysql` or `mysql.server start`

## Database Setup

### Option 1: Using SQL Script

1. Open MySQL command line or MySQL Workbench
2. Run the following commands:

```bash
# Connect to MySQL
mysql -u root -p

# Execute setup script
source path/to/database-setup.sql;
```

### Option 2: Manual Setup

```bash
# Connect to MySQL
mysql -u root -p

# Create database
CREATE DATABASE fsadendexam;

# Exit MySQL
EXIT;
```

### Verify Database Creation

```bash
mysql -u root -p
SHOW DATABASES;
USE fsadendexam;
SHOW TABLES;
EXIT;
```

## Configuration

### Update Database Credentials (if different)

Edit `src/main/resources/hibernate.cfg.xml`:

```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/fsadendexam</property>
<property name="hibernate.connection.username">your_username</property>
<property name="hibernate.connection.password">your_password</property>
```

## Building the Project

### Clean Build

```bash
cd d:\2400030123-fsad-end-sem-lab
mvn clean
```

### Compile Code

```bash
mvn compile
```

### Full Build (Recommended)

```bash
mvn clean install
```

### Output
- Compiled classes: `target/classes/`
- JAR file: `target/HibernateHQLProject-1.0-SNAPSHOT.jar`

### Build with Skipping Tests

```bash
mvn clean install -DskipTests
```

## Running the Application

### Method 1: Using Maven exec plugin

```bash
cd d:\2400030123-fsad-end-sem-lab
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

### Method 2: Using Compiled Classes

```bash
# Set up classpath and run
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo" -Dexec.classpathScope=runtime
```

### Method 3: Using JAR file

```bash
# First build the JAR
mvn package

# Run the JAR
java -cp target/HibernateHQLProject-1.0-SNAPSHOT.jar:target/dependency/* com.klef.fsad.exam.ClientDemo
```

## Expected Output

When you run the application, you should see:

```
╔════════════════════════════════════════════════════════════════════════╗
║        Hibernate HQL Operations on Transport Entity                    ║
║        Database: fsadendexam                                           ║
║        Package: com.klef.fsad.exam                                     ║
╚════════════════════════════════════════════════════════════════════════╝

>>> STEP 1: Inserting Transport Records...

✓ Transport record inserted successfully!
  Transport ID: 1

✓ Transport record inserted successfully!
  Transport ID: 2

[... more records inserted ...]

========== FETCHING ALL TRANSPORT RECORDS ==========
Total Records Found: 4
===================================================

Record #1:
  ID: 1
  Name: Express Cargo
  Date: 2026-05-02
  Status: In Transit
  Origin: Mumbai
  Destination: Delhi
  Vehicle Type: Truck
  Driver Name: Rajesh Kumar
  Capacity: 5000
  Current Load: 4500
  Cost: ₹2500.0
  Description: High-priority freight shipment

[... more records ...]

>>> STEP 2: View All Records Using HQL with Named Parameters
[Output continues...]

╔════════════════════════════════════════════════════════════════════════╗
║        All HQL Operations Completed Successfully!                      ║
╚════════════════════════════════════════════════════════════════════════╝
```

## Troubleshooting

### Issue: "Connection refused"
- **Cause**: MySQL not running
- **Solution**: Start MySQL service

```bash
# Windows
net start MySQL80

# Mac/Linux
sudo systemctl start mysql
```

### Issue: "Access denied for user 'root'@'localhost'"
- **Cause**: Wrong database credentials
- **Solution**: Update credentials in `hibernate.cfg.xml`

### Issue: "Cannot find class com.mysql.cj.jdbc.Driver"
- **Cause**: MySQL JDBC driver not downloaded
- **Solution**: Run `mvn dependency:resolve`

### Issue: "Table 'fsadendexam.transport' doesn't exist"
- **Cause**: Database not initialized
- **Solution**: Run database setup script

### Issue: Build errors with compilation
- **Cause**: Java version mismatch
- **Solution**: Ensure JDK 11 or higher is installed and set as default

```bash
javac -version
```

### Issue: "mvn: command not found"
- **Cause**: Maven not installed or not in PATH
- **Solution**: Download and install Maven, add to PATH

## IDE Integration

### IntelliJ IDEA
1. Open project folder
2. File → Open
3. Select the project directory
4. Right-click on pom.xml → Add as Maven Project
5. Run → Edit Configurations → Add New → Application
6. Set Main Class to `com.klef.fsad.exam.ClientDemo`
7. Run the configuration

### Eclipse
1. File → Import → Existing Maven Projects
2. Select project directory
3. Right-click project → Run As → Maven build
4. Goals: `clean install`
5. After build, right-click → Run As → Java Application
6. Select `ClientDemo` class

### VS Code
1. Install extension: "Extension Pack for Java"
2. Open project folder
3. Press Ctrl+` to open terminal
4. Run: `mvn clean install`
5. Run: `mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"`

## Maven Goals Reference

| Goal | Description |
|------|-------------|
| `clean` | Delete target directory |
| `compile` | Compile source code |
| `test` | Run unit tests |
| `package` | Create JAR file |
| `install` | Install JAR in local repository |
| `deploy` | Deploy to remote repository |

## Performance Tips

1. **First Run**: May take longer due to Hibernate initialization and table creation
2. **Subsequent Runs**: Faster as tables already exist
3. **Connection Pooling**: Configured for optimal performance
4. **Index Usage**: Database indexes created for faster queries

## Debugging

Enable debug mode:

```bash
mvn -X exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

Check logs:
- Maven logs: Console output
- Hibernate logs: Check `simplelogger.properties`
- Database logs: MySQL error log

## Memory Configuration

For large datasets, increase JVM memory:

```bash
export MAVEN_OPTS="-Xmx1024m -Xms512m"
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

Or on Windows:

```bash
set MAVEN_OPTS=-Xmx1024m -Xms512m
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

## Next Steps

1. Verify all records are inserted correctly
2. Test different HQL queries
3. Modify the ClientDemo to test additional operations
4. Commit changes to GitHub
5. Document any issues or improvements

---

For more information on Maven, visit: [Maven Official Documentation](https://maven.apache.org/guides/)
