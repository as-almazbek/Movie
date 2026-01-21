package service;

import models.Movie;

public interface MovieService {

    // CRUD

    String createMovie (Movie movie);

    Movie [] getAllMovies();

    Movie getMovieById(long id);

    String updateMovie(long id, Movie movie);

    void deleteMovieById(long id);
}
