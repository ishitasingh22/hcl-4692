package com.hcl.srp;

public class UserRepository {

    public void save(String email, String pwd) {
        System.out.println("Insert into users");
        System.out.println("User saved: " + email);
    }
}
