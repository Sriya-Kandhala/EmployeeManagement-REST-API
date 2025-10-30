package com.restapi.employee.model;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class SystemDetails {

    @Value("#{${app.max-users} - 2}")
    private int minUsers;

    @Value("#{${app.min-users} + 2}")
    private int maxUsers;

    @Value("#{${app.min-users} > 10 ? true : false}")
    private boolean isGoodDay;

    @Value("#{systemProperties['java.version']}")
    private String javaVersion;

    @Value("#{systemProperties['java.vendor']}")
    private String javaVendor;

    @Value("#{systemProperties['os.name']}")
    private String osName;

    @Value("#{systemProperties['os.arch']}")
    private String osArch;

    @Value("#{systemProperties['user.home']}")
    private String userHome;

    @Value("#{T(java.lang.Runtime).getRuntime().freeMemory()}")
    private long freeMemoryMb;

    @Value("#{T(java.lang.Runtime).getRuntime().availableProcessors()}")
    private int availableProcessors;

    @Value("#{T(java.lang.System).currentTimeMillis()}")
    private long currentTimeMillis;

}

