import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDAO {

    Connection con;

    public AdminDAO() {

        con = DBConnection.getConnection();
    }

    // LOGIN METHOD
    public boolean login(String username, String password) {

        try {

            String query = "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                return true;
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        return false;
    }
}