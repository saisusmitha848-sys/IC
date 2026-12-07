
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.BookEntity;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Integer> {

    List<BookEntity> findByAuthorName(String authorName);

    List<BookEntity> findByCategory(String category);

    List<BookEntity> findByAvailableCopiesGreaterThan(int copies);

    List<BookEntity> findByAvailableCopiesEquals(int copies);
}