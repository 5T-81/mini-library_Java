package dev.shada.mini_library.entity;

import jakarta.persistence.*;
import lombok.Setter;
import lombok.Getter;

@Setter
@Getter
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String author;

    @Column(name = "published_year")
    private Integer publishedYear; //Integer default = null , int def = 0

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;

}
