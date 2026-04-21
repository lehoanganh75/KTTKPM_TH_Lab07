package iuh.fit.movieservice.controller;

import iuh.fit.movieservice.kafka.MovieKafkaProducer;
import iuh.fit.movieservice.model.Movie;
import iuh.fit.movieservice.service.MovieService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @Autowired
    private MovieKafkaProducer kafkaProducer;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping
    public List<Movie> listMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovie(@PathVariable Long id) {
        Optional<Movie> movie = movieService.getMovieById(id);
        if (movie.isPresent()) {
            return ResponseEntity.ok(movie.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Movie> createMovie(@RequestBody Movie movie) {
        Movie savedMovie = movieService.createMovie(movie);
        // Send Kafka event for movie creation
        try {
            String movieEvent = objectMapper.writeValueAsString(savedMovie);
            kafkaProducer.sendMovieEvent(savedMovie.getId().toString(), 
                    "{\"action\": \"CREATE\", \"movie\": " + movieEvent + "}");
            kafkaProducer.sendAuditLog("Movie created with ID: " + savedMovie.getId() + ", Title: " + savedMovie.getTitle());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.ok(savedMovie);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable Long id, @RequestBody Movie movie) {
        Movie updatedMovie = movieService.updateMovie(id, movie);
        // Send Kafka event for movie update
        try {
            String movieEvent = objectMapper.writeValueAsString(updatedMovie);
            kafkaProducer.sendMovieEvent(updatedMovie.getId().toString(),
                    "{\"action\": \"UPDATE\", \"movie\": " + movieEvent + "}");
            kafkaProducer.sendAuditLog("Movie updated with ID: " + updatedMovie.getId() + ", Title: " + updatedMovie.getTitle());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.ok(updatedMovie);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        // Send Kafka event for movie deletion
        kafkaProducer.sendMovieEvent(id.toString(), "{\"action\": \"DELETE\", \"movieId\": " + id + "}");
        kafkaProducer.sendAuditLog("Movie deleted with ID: " + id);
        return ResponseEntity.noContent().build();
    }
}