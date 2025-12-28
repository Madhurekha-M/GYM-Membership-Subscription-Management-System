package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Membership {
    @Id
    private Long membershipId;
    private Long memberId;
    private Long typeId;
    private Date startDate;
    private Date endDate;
    public Membership() {
    }
    public Membership(Long membershipId, Long memberId, Long typeId, Date startDate, Date endDate) {
        this.membershipId = membershipId;
        this.memberId = memberId;
        this.typeId = typeId;
        this.startDate = startDate;
        this.endDate = endDate;
    }
    public Long getMembershipId() {
        return membershipId;
    }
    public void setMembershipId(Long membershipId) {
        this.membershipId = membershipId;
    }
    public Long getMemberId() {
        return memberId;
    }
    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }
    public Long getTypeId() {
        return typeId;
    }
    public void setTypeId(Long typeId) {
        this.typeId = typeId;
    }
    public Date getStartDate() {
        return startDate;
    }
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }
    public Date getEndDate() {
        return endDate;
    }
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
    

}
