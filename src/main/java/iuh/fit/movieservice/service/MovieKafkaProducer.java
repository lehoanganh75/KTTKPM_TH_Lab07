package iuh.fit.movieservice.service;

import iuh.fit.movieservice.model.Movie;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MovieKafkaProducer {

    private final KafkaTemplate<String, Movie> kafkaTemplate;

    public MovieKafkaProducer(KafkaTemplate<String, Movie> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMovieEvent(String eventType, Movie movie) {
        kafkaTemplate.send("movie-events", eventType, movie);
    }
}