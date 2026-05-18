package journalEntry.demo.service;

import journalEntry.demo.entity.EntryResponseEntity;
import journalEntry.demo.entity.LoginResponse;
import journalEntry.demo.entity.UserEntity;
import journalEntry.demo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public EntryResponseEntity createUser(UserEntity user) {
        EntryResponseEntity response = new EntryResponseEntity();
        try {
            userRepo.save(user);
            response.setMessage("User created successfully");
            response.setSuccess(true);

        } catch (Exception e) {
            response.setSuccess(false);
            response.setMessage("Something went wrong");
        }
        return response;
    }

    public LoginResponse loginUser(String email, String password) {
        LoginResponse response = new LoginResponse();
        try {
            UserEntity user = userRepo.findByEmailAndPassword(email, password);
            if (user != null) {
                response.setIsSuccessed(true);
                response.setMessage("Login successful");
                response.setUserId(user.getUserId());
            } else {
                response.setIsSuccessed(false);
                response.setMessage("Invalid email or password");
            }
        } catch (Exception e) {
            response.setIsSuccessed(false);
            response.setMessage("Something went wrong");
        }
        return response;
    }

    public List<UserEntity> getAllUsers(){
        return userRepo.findAll();
    }

}