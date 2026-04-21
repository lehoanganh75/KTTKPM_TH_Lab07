package iuh.fit.movieservice;

import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class MovieServiceApplication {

public static void main(String[] args) {
SpringApplication.run(MovieServiceApplication.class, args);
}

}