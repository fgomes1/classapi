package br.edu.utfpr.classapi.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.utfpr.classapi.models.Person;
import br.edu.utfpr.classapi.repositories.PersonRepository;

@RestController
@RequestMapping("/api/person")
public class PersonController {
    @Autowired
    private PersonRepository personRepository;
    @GetMapping(value = {"", "/"})
    public String getPerson() {
        return "Person!!!!!!#####$$$$$$$$$$$$$!!!!!!!!!!!!!!!!!!!!!$$$$$$$$$$$$\naaaaaaaaaaa";
    }

    @PostMapping
    public Person create(@RequestBody Person entity) {
        System.out.println(entity);
        personRepository.save(entity);
        return entity;
    }
    
}
