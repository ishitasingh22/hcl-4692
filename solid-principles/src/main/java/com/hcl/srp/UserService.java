package com.hcl.srp;

public class UserService {

    private final UserValidator validator;
    private final UserRepository repository;
    private final EmailService emailService;

    public UserService() {
        validator = new UserValidator();
        repository = new UserRepository();
        emailService = new EmailService();
    }

    public void register(String email, String pwd) {

        validator.validate(email, pwd);

        repository.save(email, pwd);

        emailService.sendEmail(email);
    }
}