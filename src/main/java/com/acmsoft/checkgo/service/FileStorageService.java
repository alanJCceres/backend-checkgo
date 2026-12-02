package com.acmsoft.checkgo.service;

import com.acmsoft.checkgo.exception.BadRequestException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.UUID;

@Service
public class FileStorageService {
    private final Path root;
    private final String publicBaseUrl;

    private static final Set<String> ALLOWED_TYPES = Set.of("image/jpeg", "image/png");
    private static final DateTimeFormatter FILE_TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss").withZone(ZoneOffset.UTC);

    public FileStorageService(
            @Value("${app.storage.upload-dir}") String uploadDir,
            @Value("${app.storage.public-base-url}") String publicBaseUrl) {
        this.root = Paths.get(uploadDir).toAbsolutePath().normalize();
        this.publicBaseUrl = publicBaseUrl.replaceAll("/+$", "");
    }

    public String save(Instant dateTimeServerCheck,MultipartFile file, String subFolder) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("La fotografía es obligatoria");
        }
        if (!ALLOWED_TYPES.contains(file.getContentType())) {
            throw new BadRequestException("Formato de imagen no permitido (solo JPG o PNG)");
        }

        String extension = "image/png".equals(file.getContentType()) ? ".png" : ".jpg";
        String timestamp = FILE_TIMESTAMP.format(dateTimeServerCheck);
        String fileName = timestamp + "_" + UUID.randomUUID() + extension;
        Path relative = Paths.get(subFolder, fileName);
        Path target = root.resolve(relative).normalize();

        if (!target.startsWith(root)) {
            throw new BadRequestException("Ruta inválida");
        }

        try {
            Files.createDirectories(target.getParent());
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo guardar la fotografía", e);
        }
        return relative.toString().replace("\\", "/");
    }

    public void delete(String relativePath) {
        try {
            Files.deleteIfExists(root.resolve(relativePath).normalize());
        } catch (IOException ignored) { }
    }

    public String buildUrl(String relativePath) {
        if (relativePath == null) return null;
        return publicBaseUrl + "/" + relativePath;
    }
}
