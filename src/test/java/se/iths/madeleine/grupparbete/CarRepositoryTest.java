package se.iths.madeleine.grupparbete;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.madeleine.grupparbete.model.Car;
import se.iths.madeleine.grupparbete.repository.CarRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class CarRepositoryTest {

    @Autowired
    private CarRepository carRepository;

    @BeforeEach
    void setup() {
        carRepository.deleteAll();
    }

    @Test
    void saveAndGetTest() {
        Car car = new Car("Ferrari", "360", 100000);
        carRepository.save(car);

        Optional<Car> optionalCar = carRepository.findById(car.getId());

        assertTrue(optionalCar.isPresent());

        Car carFound = optionalCar.get();
        assertEquals(car.getId(), carFound.getId());
    }

    @Test
    void checkValidationTest() {
        Car car = new Car(null, null, 100000);
        assertThrows(DataIntegrityViolationException.class, () -> carRepository.save(car));
    }

}
