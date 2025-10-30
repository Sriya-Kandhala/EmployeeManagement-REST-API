package com.restapi.employee.javaconfig;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.restapi.employee.model.AppInfo;
import com.restapi.employee.model.ServerInfo;

@Configuration
@PropertySource("classpath:myprops.properties")
public class JavaConfiguration {

    @Bean
    public AppInfo appInfo() {
        AppInfo appInfo = new AppInfo();
        appInfo.setAppname("Sathyatech App");
        appInfo.setVersion("v1.01");
        appInfo.setMessage("This is a Spring managed object");
        return appInfo;
    }

    @Value("${spring.application.name}")
    private String appName;

    @Value("${app.version}")
    private String version;

    @Value("${app.description}")
    private String description;

    @Value("${app.owner}")
    private String owner;

    @Value("${server.port}")
    private int port;

    @Bean
    public ServerInfo serverInfo() {
        ServerInfo serverInfo = new ServerInfo();
        serverInfo.setAppname(appName);
        serverInfo.setVersion(version);
        serverInfo.setDescription(description);
        serverInfo.setOwner(owner);
        serverInfo.setPort(port);
        return serverInfo;
    }
}


