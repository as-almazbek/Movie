package service.serviceImpl;

import models.Movie;
import service.MovieService;

public class MovieServiceImpl implements MovieService {

    Movie [] movies = new Movie[4];
    int count =0;


    @Override
    public String createMovie(Movie movie) {
        movies [count++] = movie;
        return "";

    }

    @Override
    public Movie[] getAllMovies() {
        return movies;
    }

    @Override
    public Movie getMovieById(long id) {
        try {
            if (id <= 0){
                throw new RuntimeException("Ters san bolboit");

            }
        for (Movie movie: movies){
            if (movie.getId() == id){
                return movie;

            }else {
                throw new NullPointerException("Myndai id jok");
            }
        }
        }catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String updateMovie(long id, Movie movie) {
        return "";
    }

    @Override
    public void deleteMovieById(long id) {

    }
}
