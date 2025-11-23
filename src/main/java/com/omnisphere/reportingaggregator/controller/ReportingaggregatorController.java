package com.omnisphere.reportingaggregator.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.reportingaggregator.client.ReconciliationClient;
@RestController
@RequestMapping("/v2")
public class ReportingaggregatorController {
    private final ReconciliationClient reconciliationClient;
    public ReportingaggregatorController(String unusedParam, ReconciliationClient reconciliationClient) {
        this.reconciliationClient = reconciliationClient;
    }

    @GetMapping("/{id}")
    public String getReportingaggregator(String unusedParam, @PathVariable String id) {
        String reconciliationData = reconciliationClient.fetchReconciliation(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
