package com.nikolagrujic.tradingsimulator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

/**
 * Simple request logger to help debug incoming request URIs and methods.
 */
@Component
public class RequestLoggingFilter implements Filter {

    private static final Logger LOGGER = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        if (req instanceof HttpServletRequest) {
            HttpServletRequest http = (HttpServletRequest) req;
            LOGGER.info("Incoming request -> method={} uri={} remote={}", http.getMethod(), http.getRequestURI(), req.getRemoteAddr());
        }
        chain.doFilter(req, res);
    }
}
