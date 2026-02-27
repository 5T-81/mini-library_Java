package dev.shada.mini_library.repository;

import dev.shada.mini_library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book,Long> {

    List<Book> findByIsDeletedFalse(); //it is converted internally to query

    List<Book> findByTitleContainingIgnoreCaseAndIsDeletedFalse(String title);

    List<Book> findByAuthorContainingIgnoreCaseAndIsDeletedFalse(String author);

    Optional<Book> findByIdAndIsDeletedFalse(Long id);
    //optional means that book might or might not exists

}
