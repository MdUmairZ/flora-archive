package com.flowerspecies.service;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

public class ImageStorageService {
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(".jpg", ".webp");

    public String storeFlowerImage(Part imagePart, ServletContext context) throws IOException {
        if (imagePart == null || imagePart.getSize() == 0) {
            return null;
        }
        String extension = extensionOf(imagePart.getSubmittedFileName());
        try (var input = imagePart.getInputStream()) {
            if (!ALLOWED_EXTENSIONS.contains(extension) || !matchesImageType(input.readNBytes(12), extension)) {
                throw new IllegalArgumentException("Upload a valid JPG or WEBP flower image.");
            }
        }
        String fileName = UUID.randomUUID() + extension;
        Path targetDirectory = uploadDirectory(context);
        Files.createDirectories(targetDirectory);
        imagePart.write(targetDirectory.resolve(fileName).toString());
        return fileName;
    }

    public void removeUploadedImage(String fileName, ServletContext context) throws IOException {
        Files.deleteIfExists(uploadDirectory(context).resolve(fileName));
    }

    private Path uploadDirectory(ServletContext context) throws IOException {
        String uploadRoot = context.getRealPath("/images/flowers");
        if (uploadRoot == null) {
            throw new IOException("Tomcat did not provide a writable webapp upload directory.");
        }
        return Path.of(uploadRoot);
    }

    private String extensionOf(String fileName) {
        int dot = fileName == null ? -1 : fileName.lastIndexOf('.');
        return dot < 0 ? "" : fileName.substring(dot).toLowerCase(Locale.ROOT);
    }

    private boolean matchesImageType(byte[] header, String extension) {
        if (extension.equals(".jpg")) {
            return header.length >= 3 && header[0] == (byte) 0xff
                    && header[1] == (byte) 0xd8 && header[2] == (byte) 0xff;
        }
        return header.length == 12
                && Arrays.equals(header, 0, 4, new byte[]{'R', 'I', 'F', 'F'}, 0, 4)
                && Arrays.equals(header, 8, 12, new byte[]{'W', 'E', 'B', 'P'}, 0, 4);
    }
}
