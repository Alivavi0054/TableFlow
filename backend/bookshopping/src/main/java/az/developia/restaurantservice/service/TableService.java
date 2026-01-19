package az.developia.restaurantservice.service;

import az.developia.restaurantservice.entity.TableEntity;
import az.developia.restaurantservice.exception.CustomException;
import az.developia.restaurantservice.repository.TableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TableService {

    private final TableRepository tableRepository;

    public List<TableEntity> getAllTables() {
        return tableRepository.findAll();
    }

    public TableEntity getTableById(Long id) {
        return tableRepository.findById(id)
                .orElseThrow(() -> new CustomException("Table not found", "Not Found", 404));
    }

    public TableEntity getTableByNumber(String tableNumber) {
        return tableRepository.findByTableNumber(tableNumber)
                .orElseThrow(() -> new CustomException("Table not found", "Not Found", 404));
    }

    public List<TableEntity> getAvailableTables() {
        return tableRepository.findAll().stream()
                .filter(TableEntity::getAvailable)
                .toList();
    }

    public TableEntity createTable(TableEntity table) {
        return tableRepository.save(table);
    }

    public TableEntity updateTable(Long id, TableEntity tableDetails) {
        TableEntity table = getTableById(id);
        table.setTableNumber(tableDetails.getTableNumber());
        table.setCapacity(tableDetails.getCapacity());
        table.setAvailable(tableDetails.getAvailable());
        return tableRepository.save(table);
    }

    public void deleteTable(Long id) {
        TableEntity table = getTableById(id);
        tableRepository.delete(table);
    }

    public TableEntity markTableAsAvailable(Long id) {
        TableEntity table = getTableById(id);
        table.setAvailable(true);
        return tableRepository.save(table);
    }

    public TableEntity markTableAsOccupied(Long id) {
        TableEntity table = getTableById(id);
        table.setAvailable(false);
        return tableRepository.save(table);
    }
}