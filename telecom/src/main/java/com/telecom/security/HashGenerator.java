package com.telecom.security;


public class HashGenerator {

    public static void main(String[] args){

        System.out.println(
            "admin123 = "
            + PasswordUtil.hashPassword("admin123")
        );


        System.out.println(
            "staff123 = "
            + PasswordUtil.hashPassword("staff123")
        );


        System.out.println(
            "view123 = "
            + PasswordUtil.hashPassword("view123")
        );

    }

}
