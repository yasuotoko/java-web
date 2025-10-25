package com.zbf.utiles;

import org.springframework.context.ApplicationContext;

import javax.servlet.ServletContext;

public class MyWebApplicationContextUtils{

    public static ApplicationContext getWebApplicationContext(ServletContext servletContext){
        return (ApplicationContext) servletContext.getAttribute("applicationContext");
    }


}
