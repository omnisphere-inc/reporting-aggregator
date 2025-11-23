package com.omnisphere.reportingaggregator.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.reportingaggregator.client.ReconciliationClient;
@RestController
@RequestMapping("/reportingaggregator")
public class ReportingaggregatorController {
    private final ReconciliationClient reconciliationClient;
    public ReportingaggregatorController(ReconciliationClient reconciliationClient) {
        this.reconciliationClient = reconciliationClient;
    }

    @GetMapping("/{id}")
    public String getReportingaggregator(@PathVariable String id) {
        String reconciliationData = reconciliationClient.fetchReconciliation(id);        return "reporting-aggregator data for ID: " + id;
    }
}
