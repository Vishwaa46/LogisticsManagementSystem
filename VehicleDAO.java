import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VehicleDAO {

    Connection con;

    public VehicleDAO() {
        con = DBConnection.getConnection();
    }

// VIEW ALL VEHICLES
public void viewVehicles() {

    try {

        String query = "SELECT * FROM vehicle";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n----- VEHICLE LIST -----\n");

        while(rs.next()) {

            System.out.println(
                    "ID: " + rs.getInt("vehicle_id") +
                    " | Number: " + rs.getString("vehicle_number") +
                    " | Type: " + rs.getString("vehicle_type") +
                    " | Capacity: " + rs.getInt("capacity") +
                    " | Fuel: " + rs.getString("fuel_type") +
                    " | Status: " + rs.getString("status")
            );
        }

    } catch (Exception e) {
        System.out.println(e);
    }
}


// DELETE VEHICLE
public void deleteVehicle(int vehicleId) {

    try {

        String query = "DELETE FROM vehicle WHERE vehicle_id=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, vehicleId);

        int rows = ps.executeUpdate();

        if(rows > 0) {
            System.out.println("Vehicle Deleted Successfully");
        } else {
            System.out.println("Vehicle ID Not Found");
        }

    } catch (Exception e) {
        System.out.println(e);
    }
}


// UPDATE VEHICLE
public void updateVehicle(Vehicle v) {

    try {

        String query = "UPDATE vehicle SET vehicle_number=?, vehicle_type=?, capacity=?, fuel_type=?, status=? WHERE vehicle_id=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, v.getVehicleNumber());
        ps.setString(2, v.getVehicleType());
        ps.setInt(3, v.getCapacity());
        ps.setString(4, v.getFuelType());
        ps.setString(5, v.getStatus());

        ps.setInt(6, v.getVehicleId());

        int rows = ps.executeUpdate();

        if(rows > 0) {
            System.out.println("Vehicle Updated Successfully");
        } else {
            System.out.println("Vehicle ID Not Found");
        }

    } catch (Exception e) {
        System.out.println(e);
    }
}


// SEARCH VEHICLE BY ID
public void searchVehicle(int vehicleId) {

    try {

        String query = "SELECT * FROM vehicle WHERE vehicle_id=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, vehicleId);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            System.out.println("\n----- VEHICLE FOUND -----\n");

            System.out.println(
                    "ID: " + rs.getInt("vehicle_id") +
                    " | Number: " + rs.getString("vehicle_number") +
                    " | Type: " + rs.getString("vehicle_type") +
                    " | Capacity: " + rs.getInt("capacity") +
                    " | Fuel: " + rs.getString("fuel_type") +
                    " | Status: " + rs.getString("status")
            );

        } else {

            System.out.println("Vehicle Not Found");
        }

    } catch (Exception e) {
        System.out.println(e);
    }
}

// TOTAL VEHICLES
public int getVehicleCount() {

    int count = 0;

    try {

        String query = "SELECT COUNT(*) FROM vehicle";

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

    // INSERT VEHICLE
    public void addVehicle(Vehicle v) {

        try {

            String query = "INSERT INTO vehicle(vehicle_number, vehicle_type, capacity, fuel_type, status) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, v.getVehicleNumber());
            ps.setString(2, v.getVehicleType());
            ps.setInt(3, v.getCapacity());
            ps.setString(4, v.getFuelType());
            ps.setString(5, v.getStatus());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Vehicle Added Successfully");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}