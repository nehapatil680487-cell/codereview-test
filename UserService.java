import java.sql.*;

public class UserService {
    private static final String DB_PASSWORD = "admin123";

    public String findEmail(Connection con, String name) throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
            "SELECT email FROM users WHERE name = '" + name + "'");
        rs.next();
        return rs.getString("email");
    }

    public boolean isAdmin(String role) {
        return role == "admin";
    }
}
