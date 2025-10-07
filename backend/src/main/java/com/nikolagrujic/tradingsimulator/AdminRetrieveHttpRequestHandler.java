package com.nikolagrujic.tradingsimulator;

import com.nikolagrujic.tradingsimulator.service.StockService;
import org.springframework.web.HttpRequestHandler;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Lightweight HttpRequestHandler that delegates the call to StockService.startRetrievingStocks().
 * This avoids relying on controller/component-scan for this single endpoint.
 */
public class AdminRetrieveHttpRequestHandler implements HttpRequestHandler {

    private final StockService stockService;

    public AdminRetrieveHttpRequestHandler(StockService stockService) {
        this.stockService = stockService;
    }

    @Override
    public void handleRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            stockService.startRetrievingStocks();
            response.setStatus(HttpServletResponse.SC_ACCEPTED);
            response.setContentType("text/plain");
            response.getWriter().write("Stock retrieval started (handler).");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.setContentType("text/plain");
            response.getWriter().write("Failed to start stock retrieval: " + e.getMessage());
        }
    }
}
