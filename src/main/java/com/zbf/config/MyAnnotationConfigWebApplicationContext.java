package com.zbf.config;

import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;

public class MyAnnotationConfigWebApplicationContext extends AnnotationConfigWebApplicationContext {

    public MyAnnotationConfigWebApplicationContext() {
//        super.scan("com.zbf.service");
        super.register(AppConfig.class);
    }
}
