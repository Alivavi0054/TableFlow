package az.developia.restaurantservice.service;

import az.developia.restaurantservice.entity.CustomerEntity;
import az.developia.restaurantservice.entity.UserEntity;
import az.developia.restaurantservice.exception.CustomException;
import az.developia.restaurantservice.mapper.CustomerMapper;
import az.developia.restaurantservice.repository.CustomerRepository;
import az.developia.restaurantservice.repository.RoleRepository;
import az.developia.restaurantservice.repository.UserRepository;
import az.developia.restaurantservice.request.AddCustomerRequest;
import az.developia.restaurantservice.request.UpdateCustomerRequest;
import az.developia.restaurantservice.response.CustomerResponse;
import az.developia.restaurantservice.response.FileResponse;
import az.developia.restaurantservice.response.MessageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final RoleRepository roleRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final FileService fileService;

    public MessageResponse register(AddCustomerRequest request) {
        userService.isUsernameExists(request.getUsername());

        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        CustomerEntity customer = new CustomerEntity();
        customer.setName(request.getName());
        customer.setSurname(request.getSurname());
        customer.setPhone(request.getPhone());
        customer.setEmail(request.getEmail());
        customer.setBirthday(request.getBirthday());
        customer.setUser(user);

        customerRepository.save(customer);

        roleRepository.assignCustomerRoles(user.getId());

        return new MessageResponse("Uğurla qeydiyyat edildi");
    }

    public MessageResponse update(UpdateCustomerRequest request) {
        UserEntity user = userService.getCurrentUser();

        userService.isUsernameExists(request.getUsername());
        user.setUsername(request.getUsername());
        userRepository.save(user);

        CustomerEntity customer = customerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new CustomException("Müştəri tapılmadı", "Not found", 404));

        customer.setName(request.getName());
        customer.setSurname(request.getSurname());
        customer.setPhone(request.getPhone());
        customer.setEmail(request.getEmail());
        customer.setBirthday(request.getBirthday());

        customerRepository.save(customer);

        return new MessageResponse("Uğurla redaktə edildi");
    }

    @Transactional
    public MessageResponse delete() {
        UserEntity user = userService.getCurrentUser();
        userRepository.delete(user);
        return new MessageResponse("Hesab silindi");
    }

    public FileResponse uploadPicture(MultipartFile file) throws IOException {
        UserEntity user = userService.getCurrentUser();
        CustomerEntity customer = customerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new CustomException("Müştəri tapılmadı", "Not found", 404));

        String pictureUrl = fileService.uploadFile(file)
                .getBody().getUuidName();
        customer.setProfilePictureUrl(pictureUrl);
        customerRepository.save(customer);

        return new FileResponse(pictureUrl);
    }

    public MessageResponse deletePicture() {
        UserEntity user = userService.getCurrentUser();
        CustomerEntity customer = customerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new CustomException("Müştəri tapılmadı", "Not found", 404));
        fileService.deleteFile(customer.getProfilePictureUrl());
        customer.setProfilePictureUrl(null);
        customerRepository.save(customer);

        return new MessageResponse("Şəkil silindi");
    }

    public CustomerResponse getCurrentCustomer() {
        UserEntity user = userService.getCurrentUser();
        CustomerEntity customer = customerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new CustomException("Müştəri tapılmadı", "Not found", 404));
        return CustomerMapper.toDTO(customer);
    }
}
