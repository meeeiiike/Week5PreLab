package ie.atu.week5prelab.controller;

import ie.atu.week5prelab.model.Passenger;
import ie.atu.week5prelab.service.PassengerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

    private final PassengerService service;

    public PassengerController(PassengerService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Passenger>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Passenger> getOne(@PathVariable String id) {
        Optional<Passenger> maybe = service.findById(id);
        if(maybe.isPresent()) {
            return ResponseEntity.ok(maybe.get());
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Passenger> update(@Valid @RequestBody Passenger p, @PathVariable String id) {
        Optional<Passenger> maybe = service.findById(id);
        if(maybe.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        else{
            Passenger updated = service.update(p);
            return ResponseEntity.ok(updated);
        }
    }

    @PostMapping
    public ResponseEntity<Passenger> create(@Valid @RequestBody Passenger p) {
        Passenger created = service.create(p);
        return ResponseEntity
                .created(URI.create("/api/passengers/" + created.getPassengerID()))
                .body(created);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Passenger> delete(@Valid @PathVariable String id) {
        Optional<Passenger> maybe = service.findById(id);
        if(maybe.isPresent()) {
            Passenger deleted  = service.delete(maybe.get());
            return ResponseEntity.ok(deleted);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }
}
