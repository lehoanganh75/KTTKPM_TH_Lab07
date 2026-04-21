package iuh.fit.movieservice.service;

import iuh.fit.movieservice.model.Movie;

import java.util.List;
import java.util.Optional;

public interface MovieService {
    List<Movie> getAllMovies();
    Movie createMovie(Movie movie);
    Optional<Movie> getMovieById(Long id);
    Movie updateMovie(Long id, Movie movie);
    void deleteMovie(Long id);
}