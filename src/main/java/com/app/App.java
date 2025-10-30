package com.app;

import com.app.service.UserService;
import com.app.util.ReadInputUtil;

public class App {
    public static void main(String[] args) {
        UserService uService = new UserService();
        boolean r = true;
        while(r) {
            System.out.println("1. Create User");
            System.out.println("2. Read All Users");
            System.out.println("3. Update User's Email");
            System.out.println("4. Delete User");
            System.out.println("5. Exit");

            int option = ReadInputUtil.readIntInput("Option: ");

            switch (option) {
                case 1 -> uService.createUser();
                case 2 -> uService.readAllUsers();
                case 3 -> uService.updateUserEmail();
                case 4 -> uService.deleteUser();
                case 5 -> r = false;
                default -> System.out.println("Invalid option");
            }
        }
    }
}
