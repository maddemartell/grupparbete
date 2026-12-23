package se.iths.madeleine.grupparbete.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import se.iths.madeleine.grupparbete.model.Book;

@Repository
public interface Bookrepository extends MongoRepository<Book, String> {
}
