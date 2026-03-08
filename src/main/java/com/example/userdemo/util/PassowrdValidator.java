package com.example.userdemo.util;

import com.example.userdemo.exception.InvalidEmailFormatException;

import java.util.regex.Pattern;

public class PassowrdValidator {

    private static final String password_pattern =
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

    private static final Pattern pattern = Pattern.compile(password_pattern);

    public void validate(String password) throws InvalidEmailFormatException {
        if(password == null || password.trim().isEmpty()){
            throw new InvalidEmailFormatException("Password can not be Empty");
        }
        if(password.length() <8){
            throw new InvalidEmailFormatException("Password must be 8 characters long");
        }
        if(!pattern.matcher(password).matches()){
            throw new InvalidEmailFormatException("Password contains invalid characters");
        }
    }

    public static boolean isStrong(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        return pattern.matcher(password).matches();
    }
}
