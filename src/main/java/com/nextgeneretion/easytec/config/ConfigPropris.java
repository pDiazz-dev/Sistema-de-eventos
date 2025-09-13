package com.nextgeneretion.easytec.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "sendgrid")
@Data
public class ConfigProprisSendGrid {

    private  String apiKey;

}
