package org.example;

import org.mindrot.jbcrypt.BCrypt;


public class HashPassword {
    static void main() {
        String password = "admin";
        String hash = BCrypt.hashpw(password, BCrypt.gensalt());
        System.out.println(hash);
    }
}