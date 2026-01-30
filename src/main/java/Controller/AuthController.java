package Controller;

import Dto.LoginRequest;
import Dto.SignupRequest;
import Model.User;
import Repository.UserRepo;
import Service.AuthService;
import Service.UserService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import Exception.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private UserService userService;

    @PostMapping("/register")
   public ResponseEntity<GlobalResponse<String>> register(@Valid @RequestBody SignupRequest request) {
       String token = authService.register(request);
       return new ResponseEntity<>(new GlobalResponse<>(token), HttpStatus.CREATED);
   }

   @PostMapping("/login")
   public ResponseEntity<GlobalResponse<String>> login(@Valid @RequestBody LoginRequest loginRequest) {
       String token = authService.login(loginRequest);
       return new ResponseEntity<>(new GlobalResponse<>(token), HttpStatus.OK);
   }
   @GetMapping
    public ResponseEntity<GlobalResponse<List<User>>> getAllUsers() {
       List<User>users=userService.getUsers();
       return new ResponseEntity<>(new GlobalResponse<>(users), HttpStatus.OK);
   }
}
