package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Attendance;

public interface AttendanceService {
    Attendance addAttendance(Attendance attendance);
    Attendance getAttendanceById(Long id);
    List<Attendance> getAllAttendance();
}
