package se.iths.madeleine.grupparbete.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.madeleine.grupparbete.model.Movie;

public interface MovieRepository extends MongoRepository<Movie, String> {
}
