package repository;

import db.Database;
import model.User;

import java.sql.*;

import java.util.*;


public class UserRepository {

    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

public void save(User user) {
    String sql = "INSERT INTO users(username, password, role) VALUES (?, ?, ?)";

    try (Connection conn = Database.connect();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, user.getUsername());
        stmt.setString(2, user.getPassword());
        stmt.setString(3, user.getRole());

        stmt.executeUpdate();

    } catch (Exception e) {
        throw new RuntimeException("Username already exists");
    }
}


    public List<User> findAll() {
    List<User> list = new ArrayList<>();

    String sql = "SELECT * FROM users";

    try (Connection conn = Database.connect();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            list.add(new User(
                rs.getInt("id"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("role")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}


public void deleteAll() {
    String sql = "DELETE FROM users";

    try (Connection conn = Database.connect();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}




}