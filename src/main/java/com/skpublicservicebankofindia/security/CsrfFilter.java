package com.skpublicservicebankofindia.security;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.UUID;

@WebFilter("*.jsp")
public class CsrfFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpSession session = httpRequest.getSession(true);

        if (session.getAttribute("CSRF_TOKEN") == null) {
            session.setAttribute("CSRF_TOKEN", UUID.randomUUID().toString());
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
