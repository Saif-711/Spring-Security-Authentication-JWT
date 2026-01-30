package Service;
import Config.JwtHelper;
import Dto.LoginRequest;
import Dto.SignupRequest;
import Model.User;
import Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import Exception.*;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtHelper jwtHelper;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public String register(SignupRequest request) {
        if (userRepo.existsByEmail(request.email())) {
            throw CustomResponseException.BadRequest("Email already registered");
        }
        User user = new User();
        user.setEmail(request.email());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        userRepo.save(user);
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        return jwtHelper.generateToken(claims, user);
    }

    public String login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.email(),
                        loginRequest.password()
                )
        );
        //here can add more claims
        User user = userRepo.findByEmail(loginRequest.email())
                .orElseThrow(() -> CustomResponseException.BadCredentials());
        Map<String,Object>claims=new HashMap<>();
        claims.put("userId",user.getId());
        //
        return jwtHelper.generateToken(claims,user);
    }
}
