package br.com.xmacedo.gfs.client;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class HeartbeatClient {
    private final RestTemplate restTemplate = new RestTemplate();

    @Scheduled(fixedRate = 5000)
    public void sendHeartbeat() {
        restTemplate.postForLocation("","");
    }
}
