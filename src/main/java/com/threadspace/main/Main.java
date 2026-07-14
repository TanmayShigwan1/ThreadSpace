package com.threadspace.main;
import com.threadspace.model.User;



public class Main {
    public static void main(String[] args) {
        User user1 = new User(1, "Tanmay", "tanmay@gmail.com", "1234");
        User user2 = new User(2, "Tejas", "tejas@gmail.com", "3006");
        User user3 = new User(3, "Advait", "advait@gmail.com", "0903");


        System.out.println(user1.getUsername());
        System.out.println(user1.getId());
    }
}
