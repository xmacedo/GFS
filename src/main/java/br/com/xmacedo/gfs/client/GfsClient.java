package br.com.xmacedo.gfs.client;

import br.com.xmacedo.gfs.chunkserver.ChunkMetadata;
import org.springframework.web.client.RestTemplate;
import java.util.UUID;

public class GfsClient {
    private final RestTemplate rest = new RestTemplate();
    private final String master = "http://master:8080";

    public void append(String filename, byte[] data) {
        UUID chunkId =
                rest.postForObject(
                        master + "/allocate?file=" + filename,
                        null,
                        UUID.class
                );

        ChunkMetadata meta =
                rest.getForObject(
                        master + "/chunk/" + chunkId,
                        ChunkMetadata.class
                );

        for (String replica : meta.getReplicas()) {
            rest.postForLocation(
                    replica + "/chunk/" + chunkId + "/append",
                    data
            );
        }
    }
}
