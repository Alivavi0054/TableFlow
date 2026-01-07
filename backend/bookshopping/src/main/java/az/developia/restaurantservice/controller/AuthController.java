package az.developia.restaurantservice.controller;

import az.developia.restaurantservice.request.LoginRequest;
import az.developia.restaurantservice.request.RegisterRequest;
import az.developia.restaurantservice.response.LoginResponse;
import az.developia.restaurantservice.response.MessageResponse;
import az.developia.restaurantservice.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Register first admin account")
    public MessageResponse register(@RequestBody @Valid RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    @Operation(summary = "Login to account")
    public LoginResponse login(@RequestBody @Valid LoginRequest request) {
        return authService.login(request);
    }
}
