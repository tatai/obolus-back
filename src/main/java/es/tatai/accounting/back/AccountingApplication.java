package es.tatai.accounting.back;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
	scanBasePackages = {
		"es.tatai.accounting.back.application.bean",
		"es.tatai.accounting.back.application.configuration",
		"es.tatai.accounting.back.application.controller",
	}
)
public class AccountingApplication {
	public static void main(String[] args) {
		new SpringApplication(AccountingApplication.class).run(args);
	}

}
