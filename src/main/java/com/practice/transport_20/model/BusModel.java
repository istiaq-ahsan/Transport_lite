package com.practice.transport_20.model;

import java.time.LocalDateTime;

public class BusModel {

    private Long id;
    private String busNumber;
    private String routeName;
    private String driverName;
    private String driverPhone;
    private int capacity;
    private int availableSeats;
    private String currentLocation;
    private String schedule;
    private String semester;
    private String status;
    private String busType; // MALE | FEMALE
    private String busFor;  // STUDENT | STAFF | TEACHER
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // CONSTRUCTORS =================
    public BusModel() {
    }

    public BusModel(Long id, String busNumber, String routeName, String driverName, String driverPhone,
            int capacity, int availableSeats, String currentLocation, String schedule, String semester,
            String status, String busType, String busFor) {
        this.id = id;
        this.busNumber = busNumber;
        this.routeName = routeName;
        this.driverName = driverName;
        this.driverPhone = driverPhone;
        this.capacity = capacity;
        this.availableSeats = availableSeats;
        this.currentLocation = currentLocation;
        this.schedule = schedule;
        this.semester = semester;
        this.status = status;
        this.busType = busType;
        this.busFor = busFor;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // GETTERS & SETTERS =================
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getDriverPhone() {
        return driverPhone;
    }

    public void setDriverPhone(String driverPhone) {
        this.driverPhone = driverPhone;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBusType() {
        return busType;
    }

    public void setBusType(String busType) {
        this.busType = busType;
    }

    public String getBusFor() {
        return busFor;
    }

    public void setBusFor(String busFor) {
        this.busFor = busFor;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    // toString =================
    @Override
    public String toString() {
        return "Bus{" +
                "id=" + id +
                ", busNumber='" + busNumber + '\'' +
                ", routeName='" + routeName + '\'' +
                ", busType='" + busType + '\'' +
                ", busFor='" + busFor + '\'' +
                ", schedule='" + schedule + '\'' +
                ", availableSeats=" + availableSeats +
                ", currentLocation='" + currentLocation + '\'' +
                '}';
    }
}

