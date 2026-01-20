package com.example.samost;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRep extends JpaRepository<Book, Long> {
    List<Book> findByAvail(boolean avail);
    List<Book> findByTitleContaining(String title);
}
