import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DriverDAO {

    Connection con;

    public DriverDAO() {

        con = DBConnection.getConnection();
    }

    // ADD DRIVER
    public void addDriver(Driver d) {

        try {

            String query = "INSERT INTO driver(name, license_number, phone, experience) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, d.getName());
            ps.setString(2, d.getLicenseNumber());
            ps.setString(3, d.getPhone());
            ps.setInt(4, d.getExperience());

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println("Driver Added Successfully");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // VIEW DRIVERS
    public void viewDrivers() {

        try {

            String query = "SELECT * FROM driver";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- DRIVER LIST -----\n");

            while(rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("driver_id") +
                        " | Name: " + rs.getString("name") +
                        " | License: " + rs.getString("license_number") +
                        " | Phone: " + rs.getString("phone") +
                        " | Experience: " + rs.getInt("experience") + " years"
                );
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // SEARCH DRIVER
    public void searchDriver(int driverId) {

        try {

            String query = "SELECT * FROM driver WHERE driver_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, driverId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("\n----- DRIVER FOUND -----\n");

                System.out.println(
                        "ID: " + rs.getInt("driver_id") +
                        " | Name: " + rs.getString("name") +
                        " | License: " + rs.getString("license_number") +
                        " | Phone: " + rs.getString("phone") +
                        " | Experience: " + rs.getInt("experience") + " years"
                );

            } else {

                System.out.println("Driver Not Found");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // UPDATE DRIVER
    public void updateDriver(Driver d) {

        try {

            String query = "UPDATE driver SET name=?, license_number=?, phone=?, experience=? WHERE driver_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, d.getName());
            ps.setString(2, d.getLicenseNumber());
            ps.setString(3, d.getPhone());
            ps.setInt(4, d.getExperience());
            ps.setInt(5, d.getDriverId());

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println("Driver Updated Successfully");

            } else {

                System.out.println("Driver ID Not Found");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // DELETE DRIVER
    public void deleteDriver(int driverId) {

        try {

            String query = "DELETE FROM driver WHERE driver_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, driverId);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println("Driver Deleted Successfully");

            } else {

                System.out.println("Driver ID Not Found");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // TOTAL DRIVERS
    public int getDriverCount() {

        int count = 0;

        try {

            String query = "SELECT COUNT(*) FROM driver";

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
}
