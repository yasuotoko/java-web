package com.zbf.listener;

import com.zbf.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.context.ContextLoaderListener;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

public class HelloContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("创建spring上下文,然后放到ServletContext 中");
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext("com.zbf.service");
        ServletContext servletContext = sce.getServletContext();
        servletContext.setAttribute("applicationContext",applicationContext);
    }
}
