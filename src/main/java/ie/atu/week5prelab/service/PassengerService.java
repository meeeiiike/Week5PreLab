package ie.atu.week5prelab.service;

import ie.atu.week5prelab.model.Passenger;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PassengerService {
    private final List<Passenger> store = new ArrayList<>();

    public List<Passenger> findAll(){
        return new ArrayList<>(store); //defensive copy (research)
    }

    public Optional<Passenger> findById(String id){
        for (Passenger p : store){
            if(p.getPassengerID().equals(id)){
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

    public Passenger create(Passenger p){
        if(findById(p.getPassengerID()).isPresent()){
            throw new IllegalArgumentException("Passenger ID already exists");
        }
        store.add(p);
        return p;
    }

    public Passenger delete(Passenger p){
        if(findById(p.getPassengerID()).isPresent()){
            store.remove(p);
            return p;
        }

        throw new IllegalArgumentException("Passenger ID already exists");
    }

    public Passenger update(Passenger p){
        Optional<Passenger> found = findById(p.getPassengerID());
        if(found.isEmpty()){
            throw new IllegalArgumentException("ID Doesnt Exist");
        }
        Passenger updated = found.get();
        updated.setName(p.getName());
        updated.setEmail(p.getEmail());
        return updated;
        // OpenAI ChatGPT used to debug this method. i was setting the values and
        // overwriting the Passenger p object and not actually updating anything
        // now instead we create an Optional instance of a passenger based on the
        // id. eg finds passenger by id and assigns to new object -> found.
        // Then another instance of Passenger is created, assigned the found object
        // and is used to pass the updated values!
    }
}
