package com.threadspace.model;

public class User {


    private int id;
    private String username;
    private String email;
    private String password;

    public User(int id,String username,String email,String password){
        //this is constructor

        //this.id==ye field ka and id=constructor
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;

    }

    public String getUsername() {
        return username;
    }

    public int getId(){
        return  id;
    }

    public String getEmail(){
        return email;
    }


    /*
    * id = 30;
    * username = Tanmay30
    * email = tanmay30@gmail.com;
    * password = ********
    *
    * Why private?
    * This is your first OOP concept: Encapsulation.
    * public String password;
    * then anywhere in the code someone could do:
    * user.password = "123";
    * private String password;
    * Now only the User class controls access to it
    *
    *
    * What is a Constructor?
      Think of it like filling out a registration form.
      why this when we like login eg we dont want like ths
        * id = 0
        username = null
        email = null
        password = null hame values chaiye compulsary
    * ye null java deta hai if we do not write anything
    * so we use constructor
    *Inside your User class, create this constructor:
    *public User(int id, String username, String email,
    * String password) {

}
    *understanding "this"
    * lets look at constructor
    * public User(int id, String username, String email,
    * String password) {
            }
    *

    */

}
