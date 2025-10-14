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

    public Passenger update(Passenger p){
        if(findById(p.getPassengerID()).isEmpty()){
            throw new IllegalArgumentException("ID Doesnt Exist");
        }
        p.setName(p.getName());
        p.setEmail(p.getEmail());
        return p;
    }
}
