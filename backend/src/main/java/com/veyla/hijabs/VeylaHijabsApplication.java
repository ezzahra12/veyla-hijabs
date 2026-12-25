package com.veyla.hijabs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class VeylaHijabsApplication {

    public static void main(String[] args) {
        SpringApplication.run(VeylaHijabsApplication.class, args);
    }
}
