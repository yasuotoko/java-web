package com.zbf.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;

@WebFilter("/*")
public class MyHelloFilter02 implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println(request.getServerName() +"MyHelloFilter02 start filter ");

        chain.doFilter(request,response);

        System.out.println(request.getServerName() +"MyHelloFilter02 start filter ");
    }

    @Override
    public void destroy() {
    }
}
