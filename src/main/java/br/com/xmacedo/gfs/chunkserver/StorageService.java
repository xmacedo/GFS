package br.com.xmacedo.gfs.chunkserver;

import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.UUID;

@Service
public class StorageService {

    private static final Path BASE_PATH = Path.of("data");

    public void append(UUID chunkId, byte[] data) throws IOException {
        Files.createDirectories(BASE_PATH);
        Path file = BASE_PATH.resolve(chunkId.toString());
        Files.write(file, data, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public byte[] read(UUID chunkId) throws IOException {
        Path file = BASE_PATH.resolve(chunkId.toString());
        return Files.readAllBytes(file);
    }

}
