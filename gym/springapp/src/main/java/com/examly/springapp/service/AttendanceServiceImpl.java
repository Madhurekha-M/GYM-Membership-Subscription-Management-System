package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Attendance;
import com.examly.springapp.repository.AttendanceRepository;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository repository;

    @Override
    public Attendance addAttendance(Attendance attendance) {
        return repository.save(attendance);
    }

    @Override
    public Attendance getAttendanceById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Attendance> getAllAttendance() {
        return repository.findAll();
    }
}
