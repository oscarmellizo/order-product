package com.litethinking.configser;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConfigserApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfigserApplication.class, args);
	}

}
