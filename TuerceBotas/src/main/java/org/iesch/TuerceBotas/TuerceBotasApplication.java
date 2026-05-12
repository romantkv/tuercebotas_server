package org.iesch.TuerceBotas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TuerceBotasApplication {

	public static void main(String[] args) {
		SpringApplication.run(TuerceBotasApplication.class, args);
	}

}
