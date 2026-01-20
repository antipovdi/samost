package com.example.samost;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BorrowRecordRep extends JpaRepository<BorrowRecord, Integer> {
}
