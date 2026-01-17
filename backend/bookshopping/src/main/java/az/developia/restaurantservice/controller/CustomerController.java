package az.developia.restaurantservice.controller;

import az.developia.restaurantservice.request.AddCustomerRequest;
import az.developia.restaurantservice.request.UpdateCustomerRequest;
import az.developia.restaurantservice.response.CustomerResponse;
import az.developia.restaurantservice.response.FileResponse;
import az.developia.restaurantservice.response.MessageResponse;
import az.developia.restaurantservice.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @Operation(summary = "Müştəri qeydiyyatı apisi")
    public MessageResponse register(@RequestBody @Valid AddCustomerRequest request) {
        return customerService.register(request);
    }

    @GetMapping("/me")
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    @Operation(summary = "Müştəri öz profilinə baxması üçün istifadə edilən api")
    public CustomerResponse getCurrentCustomer() {
        return customerService.getCurrentCustomer();
    }

    @PutMapping
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    @Operation(summary = "Müştəri öz profil məlumatlarını redaktə edilməsi apisi")
    public MessageResponse update(@RequestBody @Valid UpdateCustomerRequest request) {
        return customerService.update(request);
    }

    @PostMapping(value = "/upload-picture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    @Operation(summary = "Profil şəkli yükləmək apisi")
    public FileResponse uploadPicture(@RequestParam(name = "file") MultipartFile file) throws IOException {
        return customerService.uploadPicture(file);
    }

    @DeleteMapping("/delete-picture")
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    @Operation(summary = "Profil şəkli silmək apisi")
    public MessageResponse deletePicture() {
        return customerService.deletePicture();
    }

    @DeleteMapping
    @PreAuthorize("hasAuthority('ROLE_CUSTOMER')")
    @Operation(summary = "Hesab silmə apisi")
    public MessageResponse delete() {
        return customerService.delete();
    }
}
