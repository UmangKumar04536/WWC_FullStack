package com.example.demo;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    private Map<Integer, Student> map = new HashMap<>();

    public boolean exists(int id) {
        return map.containsKey(id);
    }

    public void save(Student student) {
        map.put(student.getId(), student);
    }

    public Collection<Student> findAll() {
        return map.values();
    }

    public Student findById(int id) {
        return map.get(id);
    }

    public boolean delete(int id) {
        return map.remove(id) != null;
    }
}
