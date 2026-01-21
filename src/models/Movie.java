package models;

import enums.Genre;

import java.time.LocalDate;

public class Movie {
    private long id;
    private String name;
    private String director;
    private String county;
    private LocalDate releaseDate;
    private Genre genre;

    public Movie() {
    }

    public Movie(long id, String name, String director, String county, LocalDate releaseDate, Genre genre) {
        this.id = id;
        this.name = name;
        this.director = director;
        this.county = county;
        this.releaseDate = releaseDate;
        this.genre = genre;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", director='" + director + '\'' +
                ", county='" + county + '\'' +
                ", releaseDate=" + releaseDate +
                ", genre=" + genre +
                '}';
    }
}
