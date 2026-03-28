package com.first;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/adhaar")
public class AdhaarController {

    @Autowired
    private AdhaarRepo repo;

    // CREATE
    @PostMapping
    public Adhaar saveAdhaar(@RequestBody Adhaar a) {
        return repo.save(a);
    }

    // READ ALL
    @GetMapping
    public List<Adhaar> getAll() {
        return repo.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Adhaar getById(@PathVariable int id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Adhaar not found with id: " + id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public Adhaar update(@PathVariable int id, @RequestBody Adhaar a) {
        Adhaar existing = repo.findById(id)
                              .orElseThrow(() -> new RuntimeException("Adhaar not found with id: " + id));
        existing.setAnum(a.getAnum());
        existing.setAddress(a.getAddress());
        return repo.save(existing);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        if(!repo.existsById(id)) {
            throw new RuntimeException("Adhaar not found with id: " + id);
        }
        repo.deleteById(id);
        return "Adhaar deleted with id: " + id;
    }
}
