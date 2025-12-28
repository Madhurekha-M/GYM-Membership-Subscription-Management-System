package com.examly.springapp.model;

import java.sql.Date;
import java.sql.Time;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Attendance {
    @Id
    private Long attendanceId;
    private Long memberId;
    private Date date;
    private Time checkInTime;
    private Time checkOutTime;
    public Attendance() {
    }
    public Attendance(Long attendanceId, Long memberId, Date date, Time checkInTime, Time checkOutTime) {
        this.attendanceId = attendanceId;
        this.memberId = memberId;
        this.date = date;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }
    public Long getAttendanceId() {
        return attendanceId;
    }
    public void setAttendanceId(Long attendanceId) {
        this.attendanceId = attendanceId;
    }
    public Long getMemberId() {
        return memberId;
    }
    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public Time getCheckInTime() {
        return checkInTime;
    }
    public void setCheckInTime(Time checkInTime) {
        this.checkInTime = checkInTime;
    }
    public Time getCheckOutTime() {
        return checkOutTime;
    }
    public void setCheckOutTime(Time checkOutTime) {
        this.checkOutTime = checkOutTime;
    }
    
}
