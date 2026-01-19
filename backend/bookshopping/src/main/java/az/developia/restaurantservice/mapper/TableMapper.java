package az.developia.restaurantservice.mapper;

import az.developia.restaurantservice.entity.TableEntity;
import az.developia.restaurantservice.response.TableResponse;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TableMapper {

    private final ModelMapper modelMapper = new ModelMapper();

    public TableResponse toResponse(TableEntity table) {
        return modelMapper.map(table, TableResponse.class);
    }
}