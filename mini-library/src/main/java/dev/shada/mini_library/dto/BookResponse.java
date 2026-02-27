package dev.shada.mini_library.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor //constructor for all arguments
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private Integer publishedYear;
}
