package com.seamly71.aston_homework;

import java.util.List;
import java.util.Objects;
import java.io.File;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class Book {

    private int id;
    private String title;
    private int year;
    private int pages;

    public Book() {}

    public Book(
            final int id,
            final String title,
            final int year,
            final int pages
    ) throws NullPointerException {
        this.id = id;
        this.title = Objects.requireNonNull(
                title,
                "Attempted to construct Book instance with null title"
        );
        this.year = year;
        this.pages = pages;
    }

    public void setId(final int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setTitle(final String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setYear(final int year) {
        this.year = year;
    }

    public int getYear() {
        return year;
    }

    public void setPages(final int pages) {
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }

    public String toString() {
        return String.format("%s %d", title, year);
    }

    public int hashCode() {
        return Integer.hashCode(id);
    }

    public boolean equals(final Book book) {
        return this.id == book.id;
    }

    public static class BookParser {

        public static List<Book> readListJSON(final String JSONPath) {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(
                    new File(JSONPath),
                    new TypeReference<List<Book>>(){}
            );
        }
    }
}

