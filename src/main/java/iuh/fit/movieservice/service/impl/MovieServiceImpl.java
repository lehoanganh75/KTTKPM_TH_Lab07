package iuh.fit.movieservice.service.impl;

import iuh.fit.movieservice.model.Movie;
import iuh.fit.movieservice.repository.MovieRepository;
import iuh.fit.movieservice.service.MovieKafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private MovieKafkaProducer movieKafkaProducer;

    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Movie createMovie(Movie movie) {
        Movie savedMovie = movieRepository.save(movie);
        movieKafkaProducer.sendMovieEvent("MOVIE_CREATED", savedMovie);
        return savedMovie;
    }

    @Override
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }

    @Override
    public Movie updateMovie(Long id, Movie movie) {
        movie.setId(id);
        Movie updatedMovie = movieRepository.save(movie);
        movieKafkaProducer.sendMovieEvent("MOVIE_UPDATED", updatedMovie);
        return updatedMovie;
    }

    @Override
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
        Movie deletedMovie = new Movie();
        deletedMovie.setId(id);
        movieKafkaProducer.sendMovieEvent("MOVIE_DELETED", deletedMovie);
    }
}