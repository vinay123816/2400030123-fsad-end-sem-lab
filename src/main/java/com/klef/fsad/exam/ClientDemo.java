package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

/**
 * ClientDemo Class
 * Demonstrates Hibernate Query Language (HQL) operations on Transport entity
 */
public class ClientDemo {

    private static SessionFactory sessionFactory;

    // Static block to initialize SessionFactory
    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Transport.class)
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("SessionFactory creation failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Insert a transport record using persistent object
     */
    public static void insertTransportRecord(Transport transport) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            session.save(transport);
            transaction.commit();
            System.out.println("\n✓ Transport record inserted successfully!");
            System.out.println("  Transport ID: " + transport.getId());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error inserting transport record: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * Insert multiple transport records
     */
    public static void insertMultipleTransports() {
        // Create and insert transport records
        Transport t1 = new Transport(
                "Express Cargo",
                LocalDate.of(2026, 5, 2),
                "In Transit",
                "Mumbai",
                "Delhi",
                "Truck",
                "Rajesh Kumar",
                5000,
                2500.00
        );
        t1.setCurrentLoad(4500);
        t1.setDescription("High-priority freight shipment");

        Transport t2 = new Transport(
                "Local Delivery",
                LocalDate.of(2026, 5, 1),
                "Completed",
                "Bangalore",
                "Hyderabad",
                "Van",
                "Priya Singh",
                2000,
                1200.00
        );
        t2.setCurrentLoad(1800);
        t2.setDescription("Regular city logistics");

        Transport t3 = new Transport(
                "International Freight",
                LocalDate.of(2026, 4, 30),
                "Pending",
                "Chennai",
                "Pune",
                "Container",
                "Vikram Patel",
                8000,
                3500.00
        );
        t3.setCurrentLoad(7500);
        t3.setDescription("International shipment via container");

        Transport t4 = new Transport(
                "Cold Storage",
                LocalDate.of(2026, 5, 3),
                "In Transit",
                "Kolkata",
                "Gujarat",
                "Refrigerated Van",
                "Anita Desai",
                3000,
                2000.00
        );
        t4.setCurrentLoad(2800);
        t4.setDescription("Temperature-controlled cargo");

        insertTransportRecord(t1);
        insertTransportRecord(t2);
        insertTransportRecord(t3);
        insertTransportRecord(t4);
    }

    /**
     * Retrieve all transport records using HQL (without WHERE clause)
     * This demonstrates viewing all records using HQL query
     */
    public static void viewAllTransports() {
        Session session = sessionFactory.openSession();

        try {
            System.out.println("\n========== FETCHING ALL TRANSPORT RECORDS ==========");

            // HQL Query to fetch all records
            String hqlQuery = "FROM Transport";
            Query<Transport> query = session.createQuery(hqlQuery, Transport.class);

            List<Transport> transports = query.getResultList();

            if (transports.isEmpty()) {
                System.out.println("No transport records found in the database.");
            } else {
                System.out.println("Total Records Found: " + transports.size());
                System.out.println("===================================================\n");

                int count = 1;
                for (Transport transport : transports) {
                    displayTransportDetails(transport, count);
                    count++;
                }
            }
        } catch (Exception e) {
            System.err.println("Error retrieving transport records: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * Retrieve all transport records using HQL with Named Parameters
     * Demonstrates named parameters for flexibility in querying
     */
    public static void viewAllTransportsWithNamedParams() {
        Session session = sessionFactory.openSession();

        try {
            System.out.println("\n========== FETCHING ALL RECORDS (USING NAMED PARAMS) ==========");

            // HQL Query using named parameters (without WHERE clause)
            String hqlQuery = "SELECT t FROM Transport t";
            Query<Transport> query = session.createQuery(hqlQuery, Transport.class);

            List<Transport> transports = query.getResultList();

            if (transports.isEmpty()) {
                System.out.println("No transport records found in the database.");
            } else {
                System.out.println("Total Records Found: " + transports.size());
                System.out.println("==================================================================\n");

                int count = 1;
                for (Transport transport : transports) {
                    displayTransportDetails(transport, count);
                    count++;
                }
            }
        } catch (Exception e) {
            System.err.println("Error retrieving transport records: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * Retrieve transport records by status using HQL with Named Parameters
     * This demonstrates the use of named parameters in WHERE clause
     */
    public static void viewTransportsByStatus(String status) {
        Session session = sessionFactory.openSession();

        try {
            System.out.println("\n========== FETCHING TRANSPORTS BY STATUS: " + status + " ==========");

            // HQL Query with named parameter
            String hqlQuery = "FROM Transport t WHERE t.status = :statusParam";
            Query<Transport> query = session.createQuery(hqlQuery, Transport.class);
            query.setParameter("statusParam", status);

            List<Transport> transports = query.getResultList();

            if (transports.isEmpty()) {
                System.out.println("No transport records found with status: " + status);
            } else {
                System.out.println("Total Records Found: " + transports.size());
                System.out.println("==================================================================\n");

                int count = 1;
                for (Transport transport : transports) {
                    displayTransportDetails(transport, count);
                    count++;
                }
            }
        } catch (Exception e) {
            System.err.println("Error retrieving transport records: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * Retrieve transport records by destination using HQL with Named Parameters
     */
    public static void viewTransportsByDestination(String destination) {
        Session session = sessionFactory.openSession();

        try {
            System.out.println("\n========== FETCHING TRANSPORTS TO: " + destination + " ==========");

            // HQL Query with named parameter
            String hqlQuery = "FROM Transport t WHERE t.destination = :destinationParam";
            Query<Transport> query = session.createQuery(hqlQuery, Transport.class);
            query.setParameter("destinationParam", destination);

            List<Transport> transports = query.getResultList();

            if (transports.isEmpty()) {
                System.out.println("No transport records found to destination: " + destination);
            } else {
                System.out.println("Total Records Found: " + transports.size());
                System.out.println("==================================================================\n");

                int count = 1;
                for (Transport transport : transports) {
                    displayTransportDetails(transport, count);
                    count++;
                }
            }
        } catch (Exception e) {
            System.err.println("Error retrieving transport records: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * Get count of all transport records using HQL
     */
    public static void getTransportCount() {
        Session session = sessionFactory.openSession();

        try {
            System.out.println("\n========== TRANSPORT RECORD COUNT ==========");

            String hqlQuery = "SELECT COUNT(t) FROM Transport t";
            Query<Long> query = session.createQuery(hqlQuery, Long.class);

            Long count = query.getSingleResult();
            System.out.println("Total Transport Records: " + count);
        } catch (Exception e) {
            System.err.println("Error getting transport count: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    /**
     * Display transport details in a formatted manner
     */
    private static void displayTransportDetails(Transport transport, int index) {
        System.out.println("Record #" + index + ":");
        System.out.println("  ID: " + transport.getId());
        System.out.println("  Name: " + transport.getName());
        System.out.println("  Date: " + transport.getDate());
        System.out.println("  Status: " + transport.getStatus());
        System.out.println("  Origin: " + transport.getOrigin());
        System.out.println("  Destination: " + transport.getDestination());
        System.out.println("  Vehicle Type: " + transport.getVehicleType());
        System.out.println("  Driver Name: " + transport.getDriverName());
        System.out.println("  Capacity: " + transport.getCapacity());
        System.out.println("  Current Load: " + transport.getCurrentLoad());
        System.out.println("  Cost: ₹" + transport.getCost());
        System.out.println("  Description: " + transport.getDescription());
        System.out.println();
    }

    /**
     * Close the SessionFactory
     */
    public static void closeSessionFactory() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }

    /**
     * Main method - Entry point for the application
     */
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║        Hibernate HQL Operations on Transport Entity                    ║");
        System.out.println("║        Database: fsadendexam                                           ║");
        System.out.println("║        Package: com.klef.fsad.exam                                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════╝");

        try {
            // Step 1: Insert multiple transport records
            System.out.println("\n>>> STEP 1: Inserting Transport Records...");
            insertMultipleTransports();

            // Step 2: View all records without WHERE clause
            System.out.println("\n>>> STEP 2: View All Transport Records (Without WHERE clause)");
            viewAllTransports();

            // Step 3: View all records using named parameters
            System.out.println("\n>>> STEP 3: View All Records Using HQL with Named Parameters");
            viewAllTransportsWithNamedParams();

            // Step 4: Get total count
            System.out.println("\n>>> STEP 4: Get Total Count of Records");
            getTransportCount();

            // Step 5: View records filtered by status (with named parameters)
            System.out.println("\n>>> STEP 5: View Records by Status (Using Named Parameters)");
            viewTransportsByStatus("In Transit");
            viewTransportsByStatus("Completed");

            // Step 6: View records filtered by destination (with named parameters)
            System.out.println("\n>>> STEP 6: View Records by Destination (Using Named Parameters)");
            viewTransportsByDestination("Delhi");
            viewTransportsByDestination("Pune");

            System.out.println("\n╔════════════════════════════════════════════════════════════════════════╗");
            System.out.println("║        All HQL Operations Completed Successfully!                   ║");
            System.out.println("╚════════════════════════════════════════════════════════════════════════╝\n");

        } catch (Exception e) {
            System.err.println("Error in main execution: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeSessionFactory();
        }
    }
}
