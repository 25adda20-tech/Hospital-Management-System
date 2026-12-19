
package ex4;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // User Registration
    public boolean register(User user) {

        String sql = "INSERT INTO hospital_users " +
                     "(username, password, email) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());

            int result = ps.executeUpdate();

            System.out.println("Registration successful!");
            return result > 0;

        } catch (SQLException e) {

            System.out.println("REGISTRATION DATABASE ERROR:");
            e.printStackTrace();

            return false;
        }
    }

    // User Login
    public User login(String username, String password) {

        String sql = "SELECT * FROM hospital_users " +
                     "WHERE username = ? AND password = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setEmail(rs.getString("email"));

                    return user;
                }
            }

        } catch (SQLException e) {

            System.out.println("LOGIN DATABASE ERROR:");
            e.printStackTrace();
        }

        return null;
    }

    // Display All Registered Users
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM hospital_users ORDER BY id DESC";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));

                Timestamp timestamp = rs.getTimestamp("created_at");

                if (timestamp != null) {
                    user.setCreatedAt(timestamp.toString());
                }

                users.add(user);
            }

        } catch (SQLException e) {

            System.out.println("FETCH USERS DATABASE ERROR:");
            e.printStackTrace();
        }

        return users;
    }
}
