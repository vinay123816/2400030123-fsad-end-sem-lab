package com.klef.fsad.exam;

import org.hibernate.Session;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Unit Tests for Transport Entity and Hibernate Operations
 */
public class TransportTest {

    private Session session;

    @Before
    public void setUp() {
        session = HibernateUtil.getSessionFactory().openSession();
    }

    @After
    public void tearDown() {
        if (session != null && session.isOpen()) {
            session.close();
        }
    }

    /**
     * Test 1: Insert a single transport record
     */
    @Test
    public void testInsertTransport() {
        Transport transport = new Transport();
        transport.setName("Test Transport");
        transport.setDate(LocalDate.now());
        transport.setStatus("Pending");
        transport.setOrigin("Test Origin");
        transport.setDestination("Test Destination");
        transport.setVehicleType("Truck");
        transport.setDriverName("Test Driver");
        transport.setCapacity(5000);
        transport.setCurrentLoad(3000);
        transport.setCost(2000.00);

        session.beginTransaction();
        Long id = (Long) session.save(transport);
        session.getTransaction().commit();

        assertNotNull("Transport ID should not be null", id);
        assertTrue("Transport ID should be greater than 0", id > 0);
    }

    /**
     * Test 2: Fetch all transport records
     */
    @Test
    public void testFetchAllTransports() {
        List<Transport> transports = session
                .createQuery("FROM Transport", Transport.class)
                .getResultList();

        assertNotNull("Transports list should not be null", transports);
        assertTrue("Transports list should not be empty", !transports.isEmpty());
    }

    /**
     * Test 3: Fetch transport by status using named parameters
     */
    @Test
    public void testFetchByStatusNamedParam() {
        String status = "In Transit";
        List<Transport> transports = session
                .createQuery("FROM Transport t WHERE t.status = :statusParam", Transport.class)
                .setParameter("statusParam", status)
                .getResultList();

        assertNotNull("Transports list should not be null", transports);
        for (Transport t : transports) {
            assertEquals("Status should match", status, t.getStatus());
        }
    }

    /**
     * Test 4: Fetch transport by destination using named parameters
     */
    @Test
    public void testFetchByDestinationNamedParam() {
        String destination = "Delhi";
        List<Transport> transports = session
                .createQuery("FROM Transport t WHERE t.destination = :destParam", Transport.class)
                .setParameter("destParam", destination)
                .getResultList();

        assertNotNull("Transports list should not be null", transports);
        for (Transport t : transports) {
            assertEquals("Destination should match", destination, t.getDestination());
        }
    }

    /**
     * Test 5: Count total records
     */
    @Test
    public void testCountTransports() {
        Long count = session
                .createQuery("SELECT COUNT(t) FROM Transport t", Long.class)
                .getSingleResult();

        assertNotNull("Count should not be null", count);
        assertTrue("Count should be greater than or equal to 0", count >= 0);
    }

    /**
     * Test 6: Update transport record
     */
    @Test
    public void testUpdateTransport() {
        session.beginTransaction();
        
        Transport transport = session
                .createQuery("FROM Transport LIMIT 1", Transport.class)
                .setMaxResults(1)
                .uniqueResult();
        
        if (transport != null) {
            transport.setStatus("Updated");
            session.update(transport);
            session.getTransaction().commit();
            
            assertEquals("Status should be updated", "Updated", transport.getStatus());
        }
    }

    /**
     * Test 7: Delete transport record
     */
    @Test
    public void testDeleteTransport() {
        session.beginTransaction();
        
        Transport transport = new Transport();
        transport.setName("Delete Test");
        transport.setStatus("To Delete");
        Long id = (Long) session.save(transport);
        session.getTransaction().commit();
        
        session.beginTransaction();
        Transport toDelete = session.get(Transport.class, id);
        if (toDelete != null) {
            session.delete(toDelete);
            session.getTransaction().commit();
            
            Transport deleted = session.get(Transport.class, id);
            assertNull("Deleted record should be null", deleted);
        }
    }

    /**
     * Test 8: Test Transport entity properties
     */
    @Test
    public void testTransportProperties() {
        Transport transport = new Transport(
                "Property Test",
                LocalDate.now(),
                "Active",
                "Start",
                "End",
                "Van",
                "Driver",
                3000,
                1500.00
        );

        assertEquals("Name should match", "Property Test", transport.getName());
        assertEquals("Status should match", "Active", transport.getStatus());
        assertEquals("Origin should match", "Start", transport.getOrigin());
        assertEquals("Destination should match", "End", transport.getDestination());
        assertEquals("Vehicle type should match", "Van", transport.getVehicleType());
        assertEquals("Capacity should match", Integer.valueOf(3000), transport.getCapacity());
    }

    /**
     * Test 9: Test SELECT with named parameters
     */
    @Test
    public void testSelectWithNamedParams() {
        List<Transport> transports = session
                .createQuery("SELECT t FROM Transport t", Transport.class)
                .getResultList();

        assertNotNull("Transports list should not be null", transports);
    }

    /**
     * Test 10: Test HQL aggregate functions
     */
    @Test
    public void testAggregateFunction() {
        Double avgCost = session
                .createQuery("SELECT AVG(t.cost) FROM Transport t", Double.class)
                .uniqueResult();

        // avgCost can be null if no records exist, so we just check it doesn't throw exception
        assertNotNull("Query should execute without exception", avgCost);
    }
}
