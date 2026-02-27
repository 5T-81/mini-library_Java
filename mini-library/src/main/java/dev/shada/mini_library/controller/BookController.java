package dev.shada.mini_library.controller;


import dev.shada.mini_library.dto.BookResponse;
import dev.shada.mini_library.entity.Book;
import dev.shada.mini_library.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class BookController {
    private final BookRepository repo;

    public BookController(BookRepository repo){
        this.repo = repo;
    }

    //create
    @PostMapping("/books")
    public Book createBook(@RequestBody Book book) //requestBody = Take JSON from request body and convert it to Java object.
    { return repo.save(book);}

    //get all books
    @GetMapping("/")
    public List<BookResponse> getAllBooks() {
        return repo.findByIsDeletedFalse()
                .stream()
                .map(book -> new BookResponse( //map transform each elem into something else
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getPublishedYear()
                ))
                .toList();
    }

    //get books by title
    @GetMapping("/books/by-title/{title}")  //pathVariable = Take value from URL path and assign it to this parameter.
    public List<BookResponse> getByTitle(@PathVariable String title) {
        List<Book> books = repo.findByTitleContainingIgnoreCaseAndIsDeletedFalse(title);

        if(books.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return books.stream()
                .map(book -> new BookResponse(
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getPublishedYear()
                ))
                .toList();
    }

    //get books by author
    @GetMapping("/books/by-author/{author}")
    public List<BookResponse> getByAuthor(@PathVariable String author) {
        List<Book> books = repo.findByAuthorContainingIgnoreCaseAndIsDeletedFalse(author);

        if(books.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return  books.stream()
                .map(book -> new BookResponse(
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getPublishedYear()
                ))
                .toList();
    }

    //delete book
    @DeleteMapping("/books/{id}")
    public String deleteBook(@PathVariable Long id) {
        Book book = repo.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        book.setIsDeleted(true);
        repo.save(book);

        return "Book deleted successfully";
    }

    //update book
    @PatchMapping("/books/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book update) {
        Book book = repo.findByIdAndIsDeletedFalse(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (update.getTitle() != null) {
            book.setTitle(update.getTitle());
        }

        if (update.getAuthor() != null) {
            book.setAuthor(update.getAuthor());
        }

        if (update.getPublishedYear() != null) {
            book.setPublishedYear(update.getPublishedYear());
        }

        return repo.save(book);
    }
}
