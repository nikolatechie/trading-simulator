package com.nikolagrujic.tradingsimulator;

import com.nikolagrujic.tradingsimulator.service.StockService;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.HttpRequestHandler;
import org.springframework.web.servlet.handler.SimpleUrlHandlerMapping;

import java.util.HashMap;
import java.util.Map;

/**
 * Bean-based mapping and servlet registration for the admin retrieve endpoint.
 * Registers both handler and a servlet mapping so the endpoint is reachable whether
 * the application is deployed at root or with an application context (e.g. "/api").
 */
@Configuration
public class AdminRetrieveHandlerConfig {

    private static final String PATH_WITH_API = "/api/admin/stocks/retrieve";
    private static final String PATH_NO_API = "/admin/stocks/retrieve";

    @Bean
    public HttpRequestHandler adminRetrieveHandler(StockService stockService) {
        return new AdminRetrieveHttpRequestHandler(stockService);
    }

    @Bean
    public SimpleUrlHandlerMapping adminRetrieveMapping(HttpRequestHandler adminRetrieveHandler) {
        SimpleUrlHandlerMapping mapping = new SimpleUrlHandlerMapping();
        Map<String, Object> urlMap = new HashMap<>();
        // Register both variants: with "/api" prefix and without.
        urlMap.put(PATH_WITH_API, adminRetrieveHandler);
        urlMap.put(PATH_NO_API, adminRetrieveHandler);
        mapping.setUrlMap(urlMap);
        // Ensure this mapping is checked before static resource handler mappings
        mapping.setOrder(Integer.MIN_VALUE + 1);
        return mapping;
    }

    @Bean
    public ServletRegistrationBean<AdminRetrieveServlet> adminRetrieveServletRegistration(StockService stockService) {
        AdminRetrieveServlet servlet = new AdminRetrieveServlet(stockService);
        ServletRegistrationBean<AdminRetrieveServlet> reg = new ServletRegistrationBean<>(servlet, PATH_WITH_API, PATH_NO_API);
        reg.setName("AdminRetrieveServlet");
        reg.setLoadOnStartup(1);
        return reg;
    }
}
