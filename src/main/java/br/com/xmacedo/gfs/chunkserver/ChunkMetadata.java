package br.com.xmacedo.gfs.chunkserver;

import java.util.List;
import java.util.UUID;

public class ChunkMetadata {
    private UUID chunkId;
    private List<String> replicas;
    private String primary;

    public ChunkMetadata(UUID chunkId, List<String> replicas, String primary) {
        this.chunkId = chunkId;
        this.replicas = replicas;
        this.primary = primary;
    }
    public UUID getChunkId() {
        return chunkId;
    }
    public List<String> getReplicas() {
        return replicas;
    }
    public String getPrimary() {
        return primary;
    }
}
