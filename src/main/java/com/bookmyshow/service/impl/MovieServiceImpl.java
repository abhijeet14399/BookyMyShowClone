package com.bookmyshow.service.impl;
import com.bookmyshow.entity.Movie;
import com.bookmyshow.repository.MovieRepository;
import com.bookmyshow.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class MovieServiceImpl implements MovieService {
    @Autowired
    private MovieRepository movieRepository;
    @Override
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }
    @Override
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }
    @Override
    public Movie createMovie(Movie movie) {
        Movie m = new Movie();
        m.setGenre(movie.getGenre());
        m.setDuration(movie.getDuration());
        m.setTitle(movie.getTitle());
        m.setShows(movie.getShows());
        m.setLanguage(movie.getLanguage());
        Movie m1 = movieRepository.save(m);
        return m1;
    }
    @Override
    public Movie updateMovie(Long id, Movie movie) {
        movie.setId(id);
        return movieRepository.save(movie);
    }
    @Override
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
}
