package pro.bakoai.apipvittransaction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ApiPvitTransactionApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiPvitTransactionApplication.class, args);
	}

}
