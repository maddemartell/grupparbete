package se.iths.madeleine.grupparbete.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.madeleine.grupparbete.model.Book;

public interface Bookrepository extends MongoRepository<Book, String> {
}
