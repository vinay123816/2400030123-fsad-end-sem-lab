package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Transport Entity Class
 * Represents a transport record with various attributes
 */
@Entity
@Table(name = "transport")
public class Transport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transport_id")
    private Long id;

    @Column(name = "transport_name", nullable = false, length = 100)
    private String name;

    @Column(name = "transport_date")
    private LocalDate date;

    @Column(name = "transport_status", length = 50)
    private String status;

    @Column(name = "origin", length = 100)
    private String origin;

    @Column(name = "destination", length = 100)
    private String destination;

    @Column(name = "vehicle_type", length = 50)
    private String vehicleType;

    @Column(name = "driver_name", length = 100)
    private String driverName;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "current_load")
    private Integer currentLoad;

    @Column(name = "cost")
    private Double cost;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    // Constructors
    public Transport() {
    }

    public Transport(String name, LocalDate date, String status) {
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public Transport(String name, LocalDate date, String status, String origin, 
                     String destination, String vehicleType, String driverName, 
                     Integer capacity, Double cost) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.origin = origin;
        this.destination = destination;
        this.vehicleType = vehicleType;
        this.driverName = driverName;
        this.capacity = capacity;
        this.cost = cost;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getCurrentLoad() {
        return currentLoad;
    }

    public void setCurrentLoad(Integer currentLoad) {
        this.currentLoad = currentLoad;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Transport{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", driverName='" + driverName + '\'' +
                ", capacity=" + capacity +
                ", currentLoad=" + currentLoad +
                ", cost=" + cost +
                ", description='" + description + '\'' +
                '}';
    }
}
