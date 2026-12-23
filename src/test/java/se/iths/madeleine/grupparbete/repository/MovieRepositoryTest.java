package se.iths.madeleine.grupparbete.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.madeleine.grupparbete.model.Movie;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class MovieRepositoryTest {

    @Autowired
    private MovieRepository movieRepository;

    @BeforeEach
    void setUp() {
        movieRepository.deleteAll();
    }

    @Test
    void checkSaveAndRetrieveIsWorking() {
        Movie movie = new Movie("movie1", null, null, null, null);
        Movie savedMovie = movieRepository.save(movie);
        Optional<Movie> optionalMovie = movieRepository.findById(savedMovie.getId());
        assertTrue(optionalMovie.isPresent());
        Movie actualMovie = optionalMovie.get();
        assertEquals(movie.getTitle(), actualMovie.getTitle());
    }

    @Test
    void checkValidationIsWorking() {
        Movie movie = new Movie(null, null, null, null, null);
        assertThrows(DataIntegrityViolationException.class, () -> movieRepository.save(movie));
    }
}
