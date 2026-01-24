package az.developia.restaurantservice.service;

import az.developia.restaurantservice.entity.RoleEntity;
import az.developia.restaurantservice.entity.UserEntity;
import az.developia.restaurantservice.exception.CustomException;
import az.developia.restaurantservice.repository.RoleRepository;
import az.developia.restaurantservice.repository.UserRepository;
import az.developia.restaurantservice.request.LoginRequest;
import az.developia.restaurantservice.request.RegisterRequest;
import az.developia.restaurantservice.response.LoginResponse;
import az.developia.restaurantservice.response.MessageResponse;
import az.developia.restaurantservice.utility.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationConfiguration authenticationConfiguration;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public MessageResponse register(RegisterRequest request) {
        if (userRepository.count() > 0) {
            throw new CustomException("Restaurant account already exists", "Bad Request", 400);
        }
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new CustomException("Username already exists", "Bad Request", 400);
        }
        RoleEntity adminRole = roleRepository.findByName("ROLE_RESTAURANT_ADMIN")
                .orElseThrow(() -> new CustomException("Admin role not found", "Internal Server Error", 500));
        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getUsername()); // or some default
        user.setRoles(Set.of(adminRole));
        userRepository.save(user);
        return new MessageResponse("Restaurant account created successfully");
    }

    public LoginResponse login(LoginRequest request) {
        try {
            AuthenticationManager authenticationManager = authenticationConfiguration.getAuthenticationManager();
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(),
                            request.getPassword())
            );
        } catch (Exception e) {
            if (e instanceof BadCredentialsException) {
                throw new CustomException("Invalid credentials", "Bad Request", 400);
            } else {
                throw new CustomException("Authentication failed: " + e.getMessage(), "Internal Server Error", 500);
            }
        }
        UserDetails user = userDetailsService.loadUserByUsername(request.getUsername());
        String accessToken = jwtUtil.generateAccessToken(user);

        String role = user.getAuthorities().stream()
                .map(auth -> auth.getAuthority())
                .filter(auth -> auth.equals("ROLE_RESTAURANT_ADMIN") || auth.equals("ROLE_WAITER"))
                .findFirst()
                .orElse(user.getAuthorities().stream()
                        .findFirst()
                        .map(auth -> auth.getAuthority())
                        .orElse("ROLE_USER"));

        return new LoginResponse(request.getUsername(), accessToken, role);
    }
}
