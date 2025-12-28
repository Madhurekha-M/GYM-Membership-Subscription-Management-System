package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    @Autowired
    private MembershipTypeService service;

    @PostMapping
    public ResponseEntity<MembershipType> create(@RequestBody MembershipType type) {
        return new ResponseEntity<>(service.add(type), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public MembershipType update(@PathVariable Long id, @RequestBody MembershipType type) {
        return service.update(id, type);
    }

    @GetMapping
    public List<MembershipType> getAll() {
        return service.getAll();
    }
    @GetMapping("/{id}")
    public MembershipType getById(@PathVariable Long id) {
        return service.getById(id);
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name) {
        List<MembershipType> list = service.getByName(name);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }
    @GetMapping("/price")
    public ResponseEntity<?> getByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        List<MembershipType> list = service.getByPriceRange(min, max);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getByPriceLess(@PathVariable Double price) {
        List<MembershipType> list = service.getByPriceLessThan(price);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }
    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getByDuration(@PathVariable int duration) {
        List<MembershipType> list = service.getByDurationGreaterThan(duration);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(list);
     }
}
   