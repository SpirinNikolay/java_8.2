package com.example.publications;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Publication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must be at most 255 characters")
    private String title;

    @NotBlank(message = "Journal is required")
    @Size(max = 150, message = "Journal must be at most 150 characters")
    private String journal;

    @NotNull(message = "Year is required")
    @Min(value = 1900, message = "Year must be >= 1900")
    @Column(name = "pub_year")
    @Max(value = 2100, message = "Year must be <= 2100")
    private Integer year;

    public Publication() {}

    public Publication(String title, String journal, Integer year) {
        this.title = title;
        this.journal = journal;
        this.year = year;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getJournal() { return journal; }
    public void setJournal(String journal) { this.journal = journal; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
}
