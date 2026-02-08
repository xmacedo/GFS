package br.com.xmacedo.gfs.master;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/master")
public class MasterController {
    private final MetadataService metadataService;

    public MasterController(MetadataService metadataService) {
        this.metadataService = metadataService;
    }
}
