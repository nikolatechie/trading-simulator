package com.nikolagrujic.tradingsimulator;

import com.nikolagrujic.tradingsimulator.service.StockService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet mapped at container level to ensure the admin retrieve endpoint is reachable
 * even if DispatcherServlet mappings or component scanning do not expose the controller.
 */
public class AdminRetrieveServlet extends HttpServlet {

    private final StockService stockService;

    public AdminRetrieveServlet(StockService stockService) {
        this.stockService = stockService;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            stockService.startRetrievingStocks();
            resp.setStatus(HttpServletResponse.SC_ACCEPTED);
            resp.setContentType("text/plain");
            resp.getWriter().write("Stock retrieval started (servlet).");
        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.setContentType("text/plain");
            resp.getWriter().write("Failed to start stock retrieval: " + e.getMessage());
        }
    }
}
