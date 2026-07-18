package com.hasan.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"com.hasan.entity","com.hasan.sbeans"})
public class AppConfig {

}
