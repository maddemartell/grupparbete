package se.iths.madeleine.grupparbete;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.madeleine.grupparbete.model.Book;
import se.iths.madeleine.grupparbete.model.Car;
import se.iths.madeleine.grupparbete.model.Movie;
import se.iths.madeleine.grupparbete.repository.Bookrepository;
import se.iths.madeleine.grupparbete.repository.CarRepository;
import se.iths.madeleine.grupparbete.repository.MovieRepository;

@SpringBootApplication
public class GrupparbeteApplication implements CommandLineRunner {

    private final Bookrepository bookrepository;
    private final CarRepository carRepository;
    private final MovieRepository movieRepository;

    public GrupparbeteApplication(Bookrepository bookrepository, CarRepository carRepository, MovieRepository movieRepository) {
        this.bookrepository = bookrepository;
        this.carRepository = carRepository;
        this.movieRepository = movieRepository;
    }

    @Value("${app.run.enabled:true}")
    private Boolean runEnabled;


    public static void main(String[] args) {

        SpringApplication.run(GrupparbeteApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        if (!runEnabled) {
            return;
        }

        Book book = new Book("book1", "author1");
        Car car = new Car("car1", "model1", 1000.0);
        Movie movie = new Movie("movie1", null, null, null, null);
        bookrepository.save(book);
        carRepository.save(car);
        movieRepository.save(movie);
        for (Book b : bookrepository.findAll()) {
            IO.println(b);
        }
        for (Car c : carRepository.findAll()) {
            IO.println(c);
        }
        for (Movie m : movieRepository.findAll()) {
            IO.println(m);
        }
    }
}
