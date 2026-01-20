package com.example.samost;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class BorrowRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;
    @Column
    private Long bookld;
    @Column
    private Long studentld;
    @Column
    private LocalDateTime borrowDate;
    @Column
    private LocalDateTime returnDate;
    @Column
    private boolean returned;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBookld() {
        return bookld;
    }

    public void setBookld(Long bookld) {
        this.bookld = bookld;
    }

    public Long getStudentld() {
        return studentld;
    }

    public void setStudentld(Long studentld) {
        this.studentld = studentld;
    }

    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDateTime borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }
}
