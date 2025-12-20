//  get data take it check it , and the save to the collections and then revert with
package com.example.demo;

import java.util.Collection;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Student s) {

        if (s.getName() == null || s.getCourse() == null) {
            return new ResponseEntity<>("Invalid data", HttpStatus.BAD_REQUEST);
        }
        if (repo.exists(  s.getId())) {
            return new ResponseEntity<>("Already exists", HttpStatus.CONFLICT);
        }

        repo.save(s);
        return new ResponseEntity<>(s, HttpStatus.CREATED);
    }


    @GetMapping
    public Collection<Student> getAll() {
        return repo.findAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable int id) {
        Student s = repo.findById(id);

        if (s == null) {
            return new ResponseEntity<>("Not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(s, HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {

        if (!repo.delete(id)) {
            return new ResponseEntity<>("Not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }
}
