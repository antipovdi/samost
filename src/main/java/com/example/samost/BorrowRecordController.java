package com.example.samost;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/borrecs")
public class BorrowRecordController {
    private final BorrowRecordRep borrowRecordRep;
    private final AttendanceRep attendanceRep;

    public BorrowRecordController(BorrowRecordRep borrowRecordRep, AttendanceRep attendanceRep) {
        this.borrowRecordRep = borrowRecordRep;
        this.attendanceRep = attendanceRep;
    }


}
