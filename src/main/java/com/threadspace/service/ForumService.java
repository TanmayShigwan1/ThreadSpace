package com.threadspace.service;
import java.util.ArrayList;
import com.threadspace.model.User;
public class ForumService {
    private ArrayList<User> users = new ArrayList<>();
    private int nextUserId = 1;  // +1 every user eg tanmay id=1 rahul id=2;

    public void registerUser(String username, String email, String password) {
        for (User user : users) {

            if(user.getEmail().equals(email)){
               System.out.println("Email Already Exists");
               return;
           }
        }
        User user=new User(nextUserId,username,email,password);


            users.add(user);
            nextUserId++;
            System.out.println("Registration Successful!");
        }



    public void showAllUsers() {

        System.out.println("DEBUG: Users in list = " + users.size());

        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }

        System.out.println("\n========== Registered Users ==========");

        for (User user : users) {

            System.out.println(
                    "ID: " + user.getId() +
                            " | Username: " + user.getUsername() +
                            " | Email: " + user.getEmail()
            );
        }
    }
    }




   /*
   *   User enters details
              │
              ▼
   Search all users (Linear Search)
              │
              ▼
         Duplicate?
          /       \
         Yes     No
          │      │
  Print Error     Create User
     │                │
   return             ▼
              Add to ArrayList
                     │
                     ▼
                 Increase ID
                     │
                     ▼
         Registration Successful*/
