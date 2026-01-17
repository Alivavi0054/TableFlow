package az.developia.restaurantservice.service;

import az.developia.restaurantservice.response.FileResponse;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileService {

    // ✅ This method fixes the missing getter
    @Value("${file.upload-dir}")
    private String fileLocation;

    @PostConstruct
    public void init() {
        try {
            Path uploadPath = Paths.get(fileLocation);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory!", e);
        }
    }

    public ResponseEntity<FileResponse> uploadFile(MultipartFile file) throws IOException {
        // Get stream from file
        InputStream stream = file.getInputStream();

        // Get file original name
        String originalFilename = file.getOriginalFilename();

        if (originalFilename == null) {
            throw new RuntimeException("Fayl null ola bilməz");
        }

        if(!(originalFilename.endsWith(".png") || originalFilename.endsWith(".jpg") ||
        originalFilename.endsWith(".jpeg"))) {
            throw new RuntimeException("Yüklənən fayl .png, .jpg, .jpeg formatında olmalıdır");
        }

        if (file.getSize() > 2_000_000) {
            //throw new CustomException("Faylın ölçüsü çoxdur. Maksimum 5 MB", "file size is too big", "bad req", 400, null);
            throw new RuntimeException("Faylın ölçüsü çoxdur. Maksimum 2 MB");
        }

        // Create random name
        UUID uuid = UUID.randomUUID();
        String randomName = uuid.toString();

        // Get file original name without extension
        String fileNameWithoutExtension = originalFilename.substring(0, originalFilename.lastIndexOf('.'));

        // File random name for saving on disk
        String fileRandomName = originalFilename.replace(fileNameWithoutExtension, randomName);

        // Save file to disk
        Files.copy(stream, Paths.get(fileLocation + fileRandomName), StandardCopyOption.REPLACE_EXISTING);

        // Create file entity object

        FileResponse created = new FileResponse(fileRandomName);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{uuidName}")
                .buildAndExpand(created.getUuidName()).toUri();

        return ResponseEntity.created(location).body(created);
    }


    public void deleteFile(String fileName) {
        Path filePath = Paths.get(fileLocation, fileName);
        try {
            if (Files.exists(filePath)) {
                Files.delete(filePath);
            }
        } catch (IOException e) {
            throw new RuntimeException("Fayl silinmədi");
        }
    }

    public String getFileLocation() {
        return fileLocation;
    }

}
