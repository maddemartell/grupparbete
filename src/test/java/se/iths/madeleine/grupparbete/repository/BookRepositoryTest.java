package se.iths.madeleine.grupparbete.repository;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.madeleine.grupparbete.model.Book;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class BookRepositoryTest {

    @Autowired
    private Bookrepository bookrepository;

    @BeforeEach
    void setUp() {
        bookrepository.deleteAll();
    }

    @Test
    void saveAndGetTest() {
        Book book = new Book("book1", "author1");
        Book savedBook = bookrepository.save(book);
        Optional<Book> optionalBook = bookrepository.findById(savedBook.getId());
        assertTrue(optionalBook.isPresent());
        Book actualBook = optionalBook.get();
        assertEquals(book.getTitle(), actualBook.getTitle());
    }


    @Test
    void checkValidationIsWorking() {
        Book book = new Book(null, null);
        assertThrows(DataIntegrityViolationException.class, () -> bookrepository.save(book));
    }
}
