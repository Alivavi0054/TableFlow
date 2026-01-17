package az.developia.restaurantservice.controller;

import az.developia.restaurantservice.request.AddWaiterRequest;
import az.developia.restaurantservice.response.MessageResponse;
import az.developia.restaurantservice.response.WaiterResponse;
import az.developia.restaurantservice.service.WaiterService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/waiters")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class WaiterController {

    private final WaiterService waiterService;

    @PostMapping
    @PreAuthorize("hasRole('RESTAURANT_ADMIN')")
    @Operation(summary = "Add a new waiter")
    public WaiterResponse addWaiter(@RequestBody @Valid AddWaiterRequest request) {
        return waiterService.addWaiter(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('RESTAURANT_ADMIN')")
    @Operation(summary = "Update waiter")
    public WaiterResponse updateWaiter(@PathVariable Long id, @RequestBody @Valid AddWaiterRequest request) {
        return waiterService.updateWaiter(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('RESTAURANT_ADMIN')")
    @Operation(summary = "Delete waiter")
    public MessageResponse deleteWaiter(@PathVariable Long id) {
        waiterService.deleteWaiter(id);
        return new MessageResponse("Waiter deleted successfully");
    }

    @GetMapping
    @PreAuthorize("hasRole('RESTAURANT_ADMIN')")
    @Operation(summary = "Get waiters with pagination and search")
    public Page<WaiterResponse> getWaiters(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String name) {
        Pageable pageable = PageRequest.of(page, size);
        return waiterService.getWaiters(pageable, name);
    }
}