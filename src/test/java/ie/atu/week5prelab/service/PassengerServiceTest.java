package ie.atu.week5prelab.service;

import ie.atu.week5prelab.model.Passenger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class PassengerServiceTest {
    private PassengerService service;

    @BeforeEach
    public void setUp()
    {
        service = new PassengerService();
    }

    @Test
    void createThenFindByID(){
        Passenger p = Passenger.builder()
                .passengerID("1")
                .name("Meike")
                .email("meike@gmail.com")
                .build();
        service.create(p);

        Optional<Passenger> found = service.findById("1");
        assertTrue(found.isPresent());
        assertEquals("Meike", found.get().getName());
    }

    @Test
    void duplicateIDThrowsException(){
        service.create(Passenger.builder()
                .passengerID("2")
                .name("notMeike")
                .email("notMeike@gmail.com")
                .build());

        assertThrows(IllegalArgumentException.class, () ->
                service.create(Passenger.builder()
                        .passengerID("2")
                        .name("notMeeeiiike")
                        .email("notMeeeiiike@gmail.com")
                        .build()));
    }
}
