package se.iths.madeleine.grupparbete.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "movies")
public class Movie {

    @Id
    private String id;
    private String title;
    private List<Director> directors;
    private List<Actor> actors;
    private List<String> genres;
    private Double hours;

    public Movie(String title, List<Director> directors, List<Actor> actors, List<String> genres, Double hours) {
        this.title = title;
        this.directors = directors;
        this.actors = actors;
        this.genres = genres;
        this.hours = hours;
    }

    public Movie() {
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public List<Director> getDirectors() {
        return directors;
    }

    public List<Actor> getActors() {
        return actors;
    }

    public List<String> getGenres() {
        return genres;
    }

    public Double getHours() {
        return hours;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", directors=" + directors +
                ", actors=" + actors +
                ", genres=" + genres +
                ", hours=" + hours +
                '}';
    }
}
