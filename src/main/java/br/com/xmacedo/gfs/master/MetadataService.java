package br.com.xmacedo.gfs.master;

import br.com.xmacedo.gfs.chunkserver.ChunkMetadata;
import br.com.xmacedo.gfs.chunkserver.FileMetadata;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class MetadataService {
    private final Map<String, FileMetadata> files = new ConcurrentHashMap<>();
    private final Map<UUID, ChunkMetadata> chunks = new ConcurrentHashMap<>();

    private final List<String> chunkServers = List.of("cs1", "cs2", "cs3");

    public UUID allocateChunk(String fileName) {
        var chunkId = UUID.randomUUID();
        List<String> replicas = chunkServers.subList(0, chunkServers.size() - 1);

        ChunkMetadata meta = new ChunkMetadata(chunkId, replicas, chunkServers.get(0));
        chunks.put(chunkId, meta);
        files.get(fileName).addChunk(chunkId);

        return chunkId;
    }

    public ChunkMetadata getChunkMetadata(UUID chunkId) {
        return chunks.get(chunkId);
    }

}
