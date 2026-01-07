package az.developia.restaurantservice.service;

import az.developia.restaurantservice.entity.UserEntity;
import az.developia.restaurantservice.exception.CustomException;
import az.developia.restaurantservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public void isUsernameExists(String username) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new CustomException("İstifadəçi artıq mövcuddur", "Bad Request", 400);
        }
    }

    public UserEntity getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new CustomException("İstifadəçi tapılmadı", "Not found", 404));
    }
}
