package com.nikolagrujic.tradingsimulator.controller;

import com.nikolagrujic.tradingsimulator.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/stocks")
public class StockAdminController {

    private final StockService stockService;

    @Autowired
    public StockAdminController(StockService stockService) {
        this.stockService = stockService;
    }

    @PostMapping("/retrieve-manual")
    public ResponseEntity<String> triggerStockRetrieval() {
        try {
            stockService.startRetrievingStocks();
            return ResponseEntity.accepted().body("Stock retrieval started.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to start stock retrieval: " + e.getMessage());
        }
    }
}
