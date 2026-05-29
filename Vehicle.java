public class Vehicle {
    private int vehicleId;
    private String vehicleNumber;
    private String vehicleType;
    private int capacity;
    private String fuelType;
    private String status;
// SETTERS

public void setVehicleId(int vehicleId) {
    this.vehicleId = vehicleId;
}

public void setVehicleNumber(String vehicleNumber) {
    this.vehicleNumber = vehicleNumber;
}

public void setVehicleType(String vehicleType) {
    this.vehicleType = vehicleType;
}

public void setCapacity(int capacity) {
    this.capacity = capacity;
}

public void setFuelType(String fuelType) {
    this.fuelType = fuelType;
}

public void setStatus(String status) {
    this.status = status;
}
    // Constructor
    public Vehicle(String vehicleNumber, String vehicleType,
                   int capacity, String fuelType, String status) {

        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.capacity = capacity;
        this.fuelType = fuelType;
        this.status = status;
    }

    // Getters
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public int getVehicleId() {
        return vehicleId;
}
    public String getVehicleType() {
        return vehicleType;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getFuelType() {
        return fuelType;
    }

    public String getStatus() {
        return status;
    }
}