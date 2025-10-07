package com.nikolagrujic.tradingsimulator.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Proxy controller placed in the 'service' package to ensure the endpoint is registered
 * even if controller package scanning is not picking up the controller package.
 * It simply delegates to the existing StockService.startRetrievingStocks().
 */
@RestController
@RequestMapping("/api/admin/stocks")
public class AdminProxyController {

    private final StockService stockService;
    private static final Logger LOGGER = LoggerFactory.getLogger(AdminProxyController.class);

    @Autowired
    public AdminProxyController(StockService stockService) {
        this.stockService = stockService;
    }

    @PostMapping("/retrieve")
    public ResponseEntity<String> triggerStockRetrieval() {
        try {
            LOGGER.info(
                "Retrieving Stocks..."
            );
            stockService.startRetrievingStocks();
            return ResponseEntity.accepted().body("Stock retrieval started (proxy).");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to start stock retrieval: " + e.getMessage());
        }
    }
}
