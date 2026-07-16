package com.threadspace.main;
import com.threadspace.model.User;
import com.threadspace.service.ForumService;
import java.util.*;




public class Main {
    public static void main(String[] args) {




        Scanner scanner = new Scanner(System.in);


        ForumService forumService = new ForumService();

        while (true) {

            // Print the menu
           System.out.println("========== ThreadSpace ==========");
           System.out.println("1 .Register");
            System.out.println("2. View All Users");
           System.out.println("3. Exit");
           System.out.println("Enter Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String password = scanner.nextLine();

                    forumService.registerUser(username, email, password);
                    break;

                case 2:
                    forumService.showAllUsers();
                    break;

                case 3:
                        System.out.println("Goodbye!");
                        scanner.close();
                        return;


                default:

                    System.out.println("Invalid Choice! Please try again.");

            }




        }






    }
}
