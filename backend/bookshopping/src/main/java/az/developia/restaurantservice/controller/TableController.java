package az.developia.restaurantservice.controller;

import az.developia.restaurantservice.entity.TableEntity;
import az.developia.restaurantservice.mapper.TableMapper;
import az.developia.restaurantservice.request.AddTableRequest;
import az.developia.restaurantservice.response.MessageResponse;
import az.developia.restaurantservice.response.TableResponse;
import az.developia.restaurantservice.service.TableService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tables")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TableController {

    private final TableService tableService;
    private final TableMapper tableMapper;

    @GetMapping
    @Operation(summary = "Get all tables")
    public List<TableResponse> getAllTables() {
        return tableService.getAllTables().stream()
                .map(tableMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get table by ID")
    public TableResponse getTableById(@PathVariable Long id) {
        return tableMapper.toResponse(tableService.getTableById(id));
    }

    @GetMapping("/available")
    @Operation(summary = "Get available tables")
    public List<TableResponse> getAvailableTables() {
        return tableService.getAvailableTables().stream()
                .map(tableMapper::toResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Create a new table")
    public TableResponse createTable(@RequestBody @Valid AddTableRequest request) {
        TableEntity table = new TableEntity();
        table.setTableNumber(request.getTableNumber());
        table.setCapacity(request.getCapacity());
        table.setAvailable(request.getAvailable() != null ? request.getAvailable() : true);
        return tableMapper.toResponse(tableService.createTable(table));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Update table")
    public TableResponse updateTable(@PathVariable Long id, @RequestBody @Valid AddTableRequest request) {
        TableEntity tableDetails = new TableEntity();
        tableDetails.setTableNumber(request.getTableNumber());
        tableDetails.setCapacity(request.getCapacity());
        tableDetails.setAvailable(request.getAvailable());
        return tableMapper.toResponse(tableService.updateTable(id, tableDetails));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Delete table")
    public MessageResponse deleteTable(@PathVariable Long id) {
        tableService.deleteTable(id);
        return new MessageResponse("Table deleted successfully");
    }

    @PutMapping("/{id}/mark-available")
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Mark table as available")
    public TableResponse markTableAsAvailable(@PathVariable Long id) {
        return tableMapper.toResponse(tableService.markTableAsAvailable(id));
    }

    @PutMapping("/{id}/mark-occupied")
    @PreAuthorize("hasAuthority('ROLE_ADD_PRODUCT')")
    @Operation(summary = "Mark table as occupied")
    public TableResponse markTableAsOccupied(@PathVariable Long id) {
        return tableMapper.toResponse(tableService.markTableAsOccupied(id));
    }
}