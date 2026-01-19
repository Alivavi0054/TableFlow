package az.developia.restaurantservice.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TableResponse {
    private Long id;
    private String tableNumber;
    private Integer capacity;
    private Boolean available;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}