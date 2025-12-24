//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.akash.usermanagement;

import com.akash.usermanagement.model.Role;
import com.akash.usermanagement.model.User;
import com.akash.usermanagement.repository.InMemoryUserRepository;
import com.akash.usermanagement.repository.UserRepository;
import com.akash.usermanagement.service.UserService;

import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserRepository repo = new InMemoryUserRepository();
        UserService userService = new UserService(repo);
      //  User user = new User("1", "akash", "akash1@gmail.com", "secret123", Role.USER);
        //System.out.println(user);
       // repo.save(user);
        System.out.print(repo.findByEmail("akash1@mail.com"));

        while(true){
            System.out.println("\n1. Create User");
            System.out.println("2. List Users");
            System.out.println("3. Find Users");
            System.out.println("4. Delete Users");
            System.out.println("5. Exit");

            System.out.print("choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try{
                switch(choice){
                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Password: ");
                        String password = sc.nextLine();

                        userService.createUser(name, email, password);
                        System.out.println("User created successfully");
                        break;

                    case 2:
                        userService.getAllUsers().forEach(user -> System.out.println(user));
                        break;

                    case 3:
                        System.out.println("Email: ");
                        String findEmail = sc.nextLine();
                        System.out.println(userService.findByEmail(findEmail));
                        break;

                    case 4:
                        System.out.println("Email: ");
                        String deleteEmail = sc.nextLine();
                        userService.deleteUser(deleteEmail);
                        System.out.println("user deleted");
                        break;

                    case 5:
                        System.out.println("exiting.....");
                        return;

                    default:
                        System.out.println("Invalid option");
                }
            }
            catch (Exception e){
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}