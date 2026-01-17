package az.developia.restaurantservice.service;

import az.developia.restaurantservice.entity.RoleEntity;
import az.developia.restaurantservice.entity.UserEntity;
import az.developia.restaurantservice.exception.CustomException;
import az.developia.restaurantservice.repository.RoleRepository;
import az.developia.restaurantservice.repository.UserRepository;
import az.developia.restaurantservice.request.AddWaiterRequest;
import az.developia.restaurantservice.response.WaiterResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class WaiterService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public WaiterResponse addWaiter(AddWaiterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new CustomException("Username already exists", "Bad Request", 400);
        }
        RoleEntity waiterRole = roleRepository.findByName("ROLE_WAITER")
                .orElseThrow(() -> new CustomException("Waiter role not found", "Internal Server Error", 500));
        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        user.setRoles(Set.of(waiterRole));
        user = userRepository.save(user);
        WaiterResponse response = new WaiterResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setName(user.getName());
        return response;
    }

    public WaiterResponse updateWaiter(Long id, AddWaiterRequest request) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new CustomException("Waiter not found", "Not Found", 404));
        if (!user.getRoles().stream().anyMatch(role -> "ROLE_WAITER".equals(role.getName()))) {
            throw new CustomException("User is not a waiter", "Bad Request", 400);
        }
        if (!request.getUsername().equals(user.getUsername()) && userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new CustomException("Username already exists", "Bad Request", 400);
        }
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        user = userRepository.save(user);
        WaiterResponse response = new WaiterResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setName(user.getName());
        return response;
    }

    public void deleteWaiter(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new CustomException("Waiter not found", "Not Found", 404));
        if (!user.getRoles().stream().anyMatch(role -> "ROLE_WAITER".equals(role.getName()))) {
            throw new CustomException("User is not a waiter", "Bad Request", 400);
        }
        userRepository.deleteById(id);
    }

    public Page<WaiterResponse> getWaiters(Pageable pageable, String name) {
        Specification<UserEntity> spec = (root, query, cb) -> cb.equal(root.join("roles").get("name"), "ROLE_WAITER");
        if (name != null && !name.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
        }
        Page<UserEntity> entities = userRepository.findAll(spec, pageable);
        return entities.map(entity -> {
            WaiterResponse response = new WaiterResponse();
            response.setId(entity.getId());
            response.setUsername(entity.getUsername());
            response.setName(entity.getName());
            return response;
        });
    }
}