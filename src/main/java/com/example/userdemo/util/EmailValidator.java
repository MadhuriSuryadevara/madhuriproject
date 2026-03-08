package com.example.userdemo.util;

import com.example.userdemo.exception.InvalidEmailFormatException;

import java.util.regex.Pattern;

public class EmailValidator {

    private static final String Email_Pattern =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private static final Pattern pattern =  Pattern.compile(Email_Pattern);

    public void validate(String email) throws InvalidEmailFormatException {

        if (email == null || email.trim().isEmpty()) {

            throw new InvalidEmailFormatException("Email can not be empty");
        }
        if (!pattern.matcher(email).matches()){
            throw new InvalidEmailFormatException("Invalid email format");
        }
    }



    public static boolean isValid(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return pattern.matcher(email).matches();
    }
}
