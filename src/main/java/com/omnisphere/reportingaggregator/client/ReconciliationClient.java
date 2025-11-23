package com.omnisphere.reportingaggregator.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ReconciliationClient {

    private final WebClient client = WebClient.create("http://reconciliation-service:8080");

    public String fetchReconciliation(String id) {
        return client.get()
                .uri("/v2/reconciliation/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
