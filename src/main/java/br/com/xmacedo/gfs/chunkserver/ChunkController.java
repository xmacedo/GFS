package br.com.xmacedo.gfs.chunkserver;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/chunk")
public class ChunkController {
    private StorageService storageService;

    public ChunkController(StorageService storageService) {
        this.storageService = storageService;
    }

    @PostMapping("/{id}/append")
    public void append(@PathVariable UUID id, @RequestBody byte[] data) throws IOException {
        storageService.append(id, data);
    }

    @GetMapping("{id}")
    public byte[] read(@PathVariable UUID id) throws IOException {
        return storageService.read(id);
    }

}
