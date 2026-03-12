package es.tatai.obolus.back;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
	scanBasePackages = {
		"es.tatai.obolus.back.application.bean",
		"es.tatai.obolus.back.application.configuration",
		"es.tatai.obolus.back.application.controller",
	}
)
public class AccountingApplication {
	public static void main(String[] args) {
		new SpringApplication(AccountingApplication.class).run(args);
	}

}
