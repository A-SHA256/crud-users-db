package com.app.dao;

import com.app.model.User;
import com.app.util.DBUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private static Connection conn;
    private static final Logger log = LoggerFactory.getLogger(UserDAO.class);

    public void createConnection() {
        try{
            if(conn == null || conn.isClosed()) {
                conn = DBUtil.getConnection();
            }
        } catch (SQLException ex) {
            log.error("Error connecting to db: {}", ex.getMessage());
        }
    }

    public void createUser(User u) {
        String q = "INSERT INTO crud_users(name, email, age) VALUES(?, ?, ?);";

        try(PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, u.getName());
            ps.setString(2, u.getEmail());
            ps.setInt(3, u.getAge());
            ps.executeUpdate();
            log.info("User '{}' created", u.getName());
        } catch (SQLException ex) {
            log.error("Error adding user: {}", ex.getMessage());
        }
    }

    public List<User> readAllUsers() {
        List<User> users = new ArrayList<>();
        String q = "SELECT * FROM crud_users;";
        try(Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(q);
            while(rs.next()) {
                User u = new User(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4));
                users.add(u);
            }
            log.info("Users read");
        } catch (SQLException ex) {
            log.error("Error reading all users: {}", ex.getMessage());
        }
        return users;
    }

    public void updateUser(int id, String email) throws SQLException {
        String q = "UPDATE crud_users SET email = ? WHERE id = ?;";
        try(PreparedStatement ps = conn.prepareStatement(q)) {
            conn.setAutoCommit(false);
            ps.setString(1, email);
            ps.setInt(2, id);
            int qStatus = ps.executeUpdate();
            conn.commit();
            if (qStatus == 1) {
                log.info("User '{}' email updated: {}", id, email);
            } else {
                log.info("User '{}' email not updated: No such user", id);
            }
        } catch (SQLException ex) {
            try{
                if(conn != null && !conn.isClosed()) {
                    conn.rollback();
                    log.info("Rollback successful");
                }
            } catch (SQLException ex1) {
                log.error("Error while rollback: {}", ex.getMessage());
            }
            log.error("Error updating user's email: {}", ex.getMessage());
        } finally {
            if(conn != null && !conn.isClosed()) {
                conn.setAutoCommit(true);
            }
        }
    }

    public void deleteUser(int id) {
        String q = "DELETE FROM crud_users WHERE id = ?;";
        try(PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setInt(1, id);
            int qStatus = ps.executeUpdate();
            if (qStatus == 1) {
                log.info("User '{}' deleted", id);
            } else {
                log.info("User '{}' email not deleted: No such user", id);
            }
        } catch (SQLException ex) {
            log.error("Error deleting user: {}", ex.getMessage());
        }
    }

    public void closeConnection() {
        try{
            if(conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException ex) {
            log.error("Error closing connection: {}", ex.getMessage());
        }
    }
}
