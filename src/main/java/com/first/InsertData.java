package com.first;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class InsertData implements CommandLineRunner {

    @Autowired
    private AdhaarRepo adhaarRepo;

    @Autowired
    private PersonRepo personRepo;

    @Override
    public void run(String... args) throws Exception {
        // Create Adhaar
        Adhaar adhaar = new Adhaar();
        adhaar.setAnum(123456781512L);
        adhaar.setAddress("Pathanamthitta, Kerala");
        adhaarRepo.save(adhaar);

        // Create Person
        Person person = new Person();
        person.setName("Riya");
        person.setAge(25);
        person.setGender("Female");
        person.setAdhaar(adhaar);
        personRepo.save(person);

        System.out.println("Data saved successfully!");
    }
}
