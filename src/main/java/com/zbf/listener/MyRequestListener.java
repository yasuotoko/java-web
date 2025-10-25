package com.zbf.listener;

import com.zbf.service.HelloService;
import com.zbf.utiles.MyWebApplicationContextUtils;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.request.RequestContextListener;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletRequest;
import javax.servlet.ServletRequestEvent;
import javax.servlet.ServletRequestListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class MyRequestListener implements ServletRequestListener
{
    @Override
    public void requestInitialized(ServletRequestEvent sre){
        ServletRequest servletRequest = sre.getServletRequest();
        String serverName = servletRequest.getServerName();
        ApplicationContext webApplicationContext = WebApplicationContextUtils.getWebApplicationContext(servletRequest.getServletContext());
        assert webApplicationContext != null;
        HelloService helloService = (HelloService)webApplicationContext.getBean("helloService");
        System.out.println("我的 requestListener: "+helloService.sayHello() + ":" + serverName);
    }

    @Override
    public void requestDestroyed(ServletRequestEvent sre) {
        System.out.println("我的 requestListener: "+"is destroyed");
    }

}
