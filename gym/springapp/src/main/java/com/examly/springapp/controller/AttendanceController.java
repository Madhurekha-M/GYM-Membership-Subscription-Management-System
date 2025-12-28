package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Attendance;
import com.examly.springapp.service.AttendanceService;

@RestController
@RequestMapping("/api/attendances")
public class AttendanceController {

    @Autowired
    private AttendanceService service;

    @PostMapping
    public Attendance create(@RequestBody Attendance attendance) {
        return service.addAttendance(attendance);
    }

    @GetMapping("/{id}")
    public Attendance getById(@PathVariable Long id) {
        return service.getAttendanceById(id);
    }

    @GetMapping
    public List<Attendance> getAll() {
        return service.getAllAttendance();
    }

    @PutMapping("/{id}")
    public Attendance update(@PathVariable Long id, @RequestBody Attendance attendance) {
        attendance.setAttendanceId(id);
        return service.addAttendance(attendance);
    }
}
