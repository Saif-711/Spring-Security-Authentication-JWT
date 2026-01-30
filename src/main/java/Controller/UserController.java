package Controller;

import Dto.UserDto;
import Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/users")
@RestController
public class UserController {

//    private final AuthService authService;
//
//    public UserController(AuthService authService) {
//        this.authService = authService;
//    }
//
//    @GetMapping("/me")
//    public ResponseEntity<UserDto> me() {
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        User currentUser = (User) auth.getPrincipal();
//        UserDto dto = authService.toUserDto(currentUser);
//        return ResponseEntity.ok(dto);
//    }
}
