import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DeliveryDAO {

    Connection con;

    public DeliveryDAO() {
        con = DBConnection.getConnection();
    }

    // ADD DELIVERY
    public void addDelivery(Delivery d) {

        try {

            String query = "INSERT INTO delivery(source_location, destination_location, delivery_date, status, vehicle_id, driver_id) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, d.getSourceLocation());
            ps.setString(2, d.getDestinationLocation());
            ps.setString(3, d.getDeliveryDate());
            ps.setString(4, d.getStatus());
            ps.setInt(5, d.getVehicleId());
            ps.setInt(6, d.getDriverId());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Delivery Added Successfully");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }


// UPDATE DELIVERY
public void updateDelivery(Delivery d) {

    try {

        String query = "UPDATE delivery SET source_location=?, destination_location=?, delivery_date=?, status=?, vehicle_id=?, driver_id=? WHERE delivery_id=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, d.getSourceLocation());
        ps.setString(2, d.getDestinationLocation());
        ps.setString(3, d.getDeliveryDate());
        ps.setString(4, d.getStatus());
        ps.setInt(5, d.getVehicleId());
        ps.setInt(6, d.getDriverId());

        ps.setInt(7, d.getDeliveryId());

        int rows = ps.executeUpdate();

        if(rows > 0) {
            System.out.println("Delivery Updated Successfully");
        } else {
            System.out.println("Delivery ID Not Found");
        }

    } catch (Exception e) {
        System.out.println(e);
    }
}


// DELETE DELIVERY

public void deleteDelivery(int deliveryId) {

    try {

        String query = "DELETE FROM delivery WHERE delivery_id=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, deliveryId);

        int rows = ps.executeUpdate();

        if(rows > 0) {
            System.out.println("Delivery Deleted Successfully");
        } else {
            System.out.println("Delivery ID Not Found");
        }

    } catch (Exception e) {
        System.out.println(e);
    }
}


// SEARCH DELIVERY
public void searchDelivery(int deliveryId) {

    try {

        String query = "SELECT * FROM delivery WHERE delivery_id=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, deliveryId);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            System.out.println("\n----- DELIVERY FOUND -----\n");

            System.out.println(
                    "Delivery ID: " + rs.getInt("delivery_id") +
                    " | Source: " + rs.getString("source_location") +
                    " | Destination: " + rs.getString("destination_location") +
                    " | Date: " + rs.getString("delivery_date") +
                    " | Status: " + rs.getString("status") +
                    " | Vehicle ID: " + rs.getInt("vehicle_id") +
                    " | Driver ID: " + rs.getInt("driver_id")
            );

        } else {

            System.out.println("Delivery Not Found");
        }

    } catch (Exception e) {
        System.out.println(e);
    }
}

// VIEW PENDING DELIVERIES
public void viewPendingDeliveries() {

    try {

        String query = "SELECT * FROM delivery WHERE status='Pending'";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n----- PENDING DELIVERIES -----\n");

        while(rs.next()) {

            System.out.println(
                    "Delivery ID: " + rs.getInt("delivery_id") +
                    " | Source: " + rs.getString("source_location") +
                    " | Destination: " + rs.getString("destination_location") +
                    " | Date: " + rs.getString("delivery_date") +
                    " | Status: " + rs.getString("status")
            );
        }

    } catch (Exception e) {
        System.out.println(e);
    }
}

// VIEW DELIVERED DELIVERIES
public void viewDeliveredDeliveries() {

    try {

        String query = "SELECT * FROM delivery WHERE status='Delivered'";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n----- DELIVERED DELIVERIES -----\n");

        while(rs.next()) {

            System.out.println(
                    "Delivery ID: " + rs.getInt("delivery_id") +
                    " | Source: " + rs.getString("source_location") +
                    " | Destination: " + rs.getString("destination_location") +
                    " | Date: " + rs.getString("delivery_date") +
                    " | Status: " + rs.getString("status")
            );
        }

    } catch (Exception e) {
        System.out.println(e);
    }
}

// PENDING DELIVERIES COUNT
public int getPendingDeliveryCount() {

    int count = 0;

    try {

        String query = "SELECT COUNT(*) FROM delivery WHERE status='Pending'";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            count = rs.getInt(1);
        }

    } catch (Exception e) {

        System.out.println(e);
    }

    return count;
}

// DELIVERED DELIVERIES COUNT
public int getDeliveredDeliveryCount() {

    int count = 0;

    try {

        String query = "SELECT COUNT(*) FROM delivery WHERE status='Delivered'";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            count = rs.getInt(1);
        }

    } catch (Exception e) {

        System.out.println(e);
    }

    return count;
}


    // VIEW DELIVERIES
    public void viewDeliveries() {

        try {

            String query = "SELECT * FROM delivery";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- DELIVERY LIST -----\n");

            while(rs.next()) {

                System.out.println(
                        "Delivery ID: " + rs.getInt("delivery_id") +
                        " | Source: " + rs.getString("source_location") +
                        " | Destination: " + rs.getString("destination_location") +
                        " | Date: " + rs.getString("delivery_date") +
                        " | Status: " + rs.getString("status") +
                        " | Vehicle ID: " + rs.getInt("vehicle_id") +
                        " | Driver ID: " + rs.getInt("driver_id")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}