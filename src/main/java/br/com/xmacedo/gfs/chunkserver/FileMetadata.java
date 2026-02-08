package br.com.xmacedo.gfs.chunkserver;

import java.util.List;
import java.util.UUID;

public class FileMetadata {

    private String fileName;
    private List<UUID> chunks = List.of();

    public FileMetadata(String fileName) {
        this.fileName = fileName;
    }

    public void addChunk(UUID chunkId) {
        chunks.add(chunkId);
    }

    public List<UUID> getChunks() {
        return chunks;
    }
}
