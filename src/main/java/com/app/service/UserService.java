package com.app.service;

import com.app.dao.UserDAO;
import com.app.model.User;
import com.app.util.ReadInputUtil;

import java.util.List;

public class UserService {
    private final UserDAO dao = new UserDAO();

    public void createUser() {
        String name = ReadInputUtil.readStringInput("Name: ");
        String email = ReadInputUtil.readStringInput("Email: ");
        int age = ReadInputUtil.readIntInput("Age: ");
        User u = new User(name, email, age);

        dao.createConnection();
        dao.createUser(u);
        dao.closeConnection();
    }

    public void readAllUsers() {
        dao.createConnection();
        List<User> users = dao.readAllUsers();
        dao.closeConnection();

        if (!users.isEmpty()) {
            for (User u : users) {
                System.out.printf("%nID: %d%nName: %s%nEmail: %s%nAge: %d%n",
                        u.getId(),
                        u.getName(),
                        u.getEmail(),
                        u.getAge());
            }
        } else {
            System.out.println("No users in db");
        }
    }

    public void updateUserEmail() {
        int id = ReadInputUtil.readIntInput("ID: ");
        String newEmail = ReadInputUtil.readStringInput("New Email: ");
        try{
            dao.createConnection();
            dao.updateUser(id, newEmail);
            dao.closeConnection();
        } catch (Exception ex) {
            System.out.println("Error updating user's email: " + ex.getMessage());
        }
    }

    public void deleteUser() {
        int id = ReadInputUtil.readIntInput("ID: ");

        dao.createConnection();
        dao.deleteUser(id);
        dao.closeConnection();
    }
}
