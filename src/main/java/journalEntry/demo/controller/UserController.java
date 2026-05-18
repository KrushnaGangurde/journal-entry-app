package journalEntry.demo.controller;

import journalEntry.demo.entity.EntryResponseEntity;
import journalEntry.demo.entity.LoginRequest;
import journalEntry.demo.entity.LoginResponse;
import journalEntry.demo.entity.UserEntity;
import journalEntry.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/journal")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/create-user")
    public ResponseEntity<EntryResponseEntity> registerUser(@RequestBody UserEntity entry){
        EntryResponseEntity response = userService.createUser(entry);
        if(response.getSuccess()){
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){
        LoginResponse response =
                userService.loginUser(request.getEmail(), request.getPassword());
        if(response.getIsSuccessed()){
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @GetMapping("/get-all-users")
    public List<UserEntity> getAllUser(){
        return userService.getAllUsers();
    }
}
