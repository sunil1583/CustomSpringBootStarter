package dev.danvega.jps;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class RequestLogger implements Filter {

    private final Logger logger = LoggerFactory.getLogger(RequestLogger.class);
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest)servletRequest;

        logger.info("Requested endpoint - {} {}", request.getMethod(), request.getRequestURI());

        filterChain.doFilter(request, servletResponse);
    }
}
