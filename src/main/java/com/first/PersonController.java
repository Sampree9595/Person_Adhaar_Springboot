package com.first;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    private PersonRepo personRepo;

    @Autowired
    private AdhaarRepo adhaarRepo;

    // CREATE PERSON WITH ADHAAR ID
    @PostMapping("/{adhaarId}")
    public Person savePerson(@RequestBody Person person,
                             @PathVariable int adhaarId) {

        Adhaar a = adhaarRepo.findById(adhaarId).orElse(null);
        person.setAdhaar(a);
        return personRepo.save(person);
    }

    // READ ALL
    @GetMapping
    public List<Person> getAll() {
        return personRepo.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Person getById(@PathVariable int id) {
        return personRepo.findById(2).orElse(null);
    }

    // UPDATE PERSON
    @PutMapping
    public Person update(@RequestBody Person p) {
        return personRepo.save(p);
    }

    // DELETE PERSON
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        personRepo.deleteById(3);
        return "Person deleted";
    }
}
