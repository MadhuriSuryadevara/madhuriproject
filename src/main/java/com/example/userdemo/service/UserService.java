package com.example.userdemo.service;

import com.example.userdemo.dto.UserRegistrationRequest;
import com.example.userdemo.dto.UserRegistrationResponse;
import com.example.userdemo.entity.UserEntity;
import com.example.userdemo.exception.EmailAlreadyExistsException;
import com.example.userdemo.exception.InvalidAgeException;
import com.example.userdemo.repository.UserRepository;
import com.example.userdemo.util.EmailValidator;
import com.example.userdemo.util.PassowrdValidator;
import com.example.userdemo.util.UserNameGenerator;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

@Service

public class UserService {
    private UserRepository userRepository;
    private UserNameGenerator userNameGenerator;
    private final BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
    private static final int MINIMUM_AGE = 13;
    public UserService(UserRepository userRepository, UserNameGenerator userNameGenerator) {
        this.userRepository = userRepository;
        this.userNameGenerator = userNameGenerator;

    }

    public void checkEmailAvailability(String email) throws EmailAlreadyExistsException {
        if(userRepository.existsByEmailIgnoreCase(email)){
            throw new EmailAlreadyExistsException("Email already exists");
        }
    }

    public void validateAge(LocalDate dateOfBirth) throws InvalidAgeException {
        int age = Period.between((dateOfBirth), LocalDate.now()).getYears();
        if(age<MINIMUM_AGE){
            throw new InvalidAgeException("Users below 13 years are not allowed");
        }

    }

    /*
    *
    * Building User Entity from Userregistration Details
    *  */

    public UserEntity buildUser(UserRegistrationRequest userRegistrationRequest ,String username, String hashedpassword){

        UserEntity userEntity = new UserEntity();
        userEntity.setFirstName(userRegistrationRequest.getFirstName());
        userEntity.setLastName(userRegistrationRequest.getLastName());
        userEntity.setEmail(userRegistrationRequest.getEmail().toLowerCase());
        userEntity.setUsername(username);
        userEntity.setPasswordHash(hashedpassword);
        userEntity.setPhoneNumber(userRegistrationRequest.getPhonenumber());
        userEntity.setDateOfBirth(userRegistrationRequest.getDateOfBirth());
        userEntity.setRole("CUSTOMER");
        userEntity.setAccountStatus("Pending Verification");
        userEntity.setEmailVerified(false);

        return userEntity;
    }


    private void sendVerificationEmail(String email, String token) {
        System.out.println("====================================");
        System.out.println("[EMAIL NOTIFICATION]");
        System.out.println("To: " + email);
        System.out.println("Subject: Verify Your Account");
        System.out.println("Body: Please verify your account by clicking the link below:");
        System.out.println("http://localhost:8080/api/users/verify?token=" + token);
        System.out.println("====================================");
    }

    private UserRegistrationResponse buildResponse(UserEntity userEntity){
        String fullname = userEntity.getFirstName()+""+userEntity.getLastName();
        return new UserRegistrationResponse(userEntity.getId(),userEntity.getUsername(),userEntity.getEmail(),fullname,"Registration Successful");
    }
    public UserRegistrationResponse registerUser(UserRegistrationRequest request) throws EmailAlreadyExistsException, InvalidAgeException {

        EmailValidator.isValid(request.getEmail());
        checkEmailAvailability(request.getEmail());
        PassowrdValidator.isStrong(request.getPassword());
        if (request.getDateOfBirth()!=null){
            validateAge(request.getDateOfBirth());
        }
        String username = userNameGenerator.generateFromEmail(request.getEmail());
        String hashedpassword = passwordEncoder.encode(request.getPassword());

        UserEntity user = buildUser(request,username,hashedpassword);
        String verificationtoken = UUID.randomUUID().toString();
        user.setVerificationToken(verificationtoken);
        UserEntity saveduser = userRepository.save(user);


        return buildResponse(saveduser);
    }

}
