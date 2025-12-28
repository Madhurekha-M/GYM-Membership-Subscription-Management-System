package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Payment {
    @Id
    private Long paymentId;
    private Double amount;
    private Date date;
    private Long memberId;
    
    public Payment() {
    }

    public Payment(Long paymentId, Double amount, Date date, Long memberId) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.date = date;
        this.memberId = memberId;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }
    


}
