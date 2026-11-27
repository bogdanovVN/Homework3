package org.example;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@EnableAutoConfiguration
@PropertySource("classpath:application-credentials.properties")
@ComponentScan(basePackages = {"org.example","stepDefinition","hooks","Drivers"})
public class TestConfig {
}
