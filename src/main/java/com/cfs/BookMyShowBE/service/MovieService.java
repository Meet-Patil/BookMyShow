package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.entity.Movie;
import com.cfs.BookMyShowBE.repository.MovieRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }
    // 1. add movie
    public Movie addMovie(Movie movie){
        return movieRepository.save(movie);
    }
    //2.Get movie by ID
    public Optional<Movie> getMovieById(Long id){
        return movieRepository.findById(id);
    }
    //3.Get All movies
    public List<Movie> getAllMovies(){
        return movieRepository.findAll();
    }
    //4.Search Movie BY Title
    public List<Movie> searchMovieByTitle(String title){
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }
    //5.Get Movies By Genre
    public  List<Movie> getMoviesByGenre(String genre){
        return movieRepository.findByGenreIgnoreCase(genre);
    }

    // 6.Get Movies By Language
    public List<Movie> getMoviesByLanguage(String language){
        return movieRepository.findByLanguageIgnoreCase(language);
    }

    //7.update movie
    public Movie updateMovie(Long id , Movie updatedMovie){
        Movie existingMovie = movieRepository.findById(id).orElseThrow(()->new RuntimeException("Movie not found"));

        existingMovie.setTitle(updatedMovie.getTitle());
        existingMovie.setDescription(updatedMovie.getDescription());
        existingMovie.setLanguage(updatedMovie.getLanguage());
        existingMovie.setGenre(updatedMovie.getGenre());
        existingMovie.setDuration(updatedMovie.getDuration());
        existingMovie.setReleaseDate(updatedMovie.getReleaseDate());
        existingMovie.setPosterUrl(updatedMovie.getPosterUrl());

        return movieRepository.save(existingMovie);
    }
    //8.Delete movie
    public void deleteMovie(Long id){
        Movie movie= movieRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Movie not found"));
        movieRepository.delete(movie);
    }
}

