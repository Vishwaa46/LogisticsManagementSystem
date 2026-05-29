public class Delivery {

    private int deliveryId;
    private String sourceLocation;
    private String destinationLocation;
    private String deliveryDate;
    private String status;
    private int vehicleId;
    private int driverId;

    // Constructor
    public Delivery(String sourceLocation,
                    String destinationLocation,
                    String deliveryDate,
                    String status,
                    int vehicleId,
                    int driverId) {

        this.sourceLocation = sourceLocation;
        this.destinationLocation = destinationLocation;
        this.deliveryDate = deliveryDate;
        this.status = status;
        this.vehicleId = vehicleId;
        this.driverId = driverId;
    }

    // GETTERS

    public int getDeliveryId() {
        return deliveryId;
    }

    public String getSourceLocation() {
        return sourceLocation;
    }

    public String getDestinationLocation() {
        return destinationLocation;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public String getStatus() {
        return status;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public int getDriverId() {
        return driverId;
    }

    // SETTERS

    public void setDeliveryId(int deliveryId) {
        this.deliveryId = deliveryId;
    }

    public void setSourceLocation(String sourceLocation) {
        this.sourceLocation = sourceLocation;
    }

    public void setDestinationLocation(String destinationLocation) {
        this.destinationLocation = destinationLocation;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }
}