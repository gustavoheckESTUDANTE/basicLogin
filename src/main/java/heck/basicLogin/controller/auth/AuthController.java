package heck.basicLogin.controller.auth;

import heck.basicLogin.domain.entity.User;
import heck.basicLogin.dto.login.request.LoginRequestDTO;
import heck.basicLogin.dto.login.request.RegisterUserRequestDTO;
import heck.basicLogin.dto.login.response.LoginResponseDTO;
import heck.basicLogin.dto.login.response.RegisterUserResponseDTO;
import heck.basicLogin.service.user.AuthService;
import heck.basicLogin.service.user.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    public AuthController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login (
            @Valid @RequestBody LoginRequestDTO request
    ) {
        LoginResponseDTO response = authService.login(request);

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponseDTO> register (
            @Valid @RequestBody
            RegisterUserRequestDTO request
    ) {

        RegisterUserResponseDTO newUserDTO = userService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(newUserDTO);
    }
}
