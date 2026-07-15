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
