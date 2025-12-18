package com.seamly71.ASTON_homework_sprint2;

import java.util.HashMap;
import java.util.List;
import java.io.File;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class Book {

    public int id;
    public String title;
    public int year;
    public int pages;

    public Book() {}

    public Book(
            final int id,
            final String title,
            final int year,
            final int pages
    ) throws NullPointerException {
        if (title == null) {
            throw new NullPointerException(
                    "Attempted to construct Book instance with null title"
            );
        }

        this.id = id;
        this.title = title;
        this.year = year;
        this.pages = pages;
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

    public static HashMap<Integer, Book> mapByIds(final List<Book> bookList) {
        if (bookList.equals(null)) {
            throw new NullPointerException(
                    "mapByIds does not accept null bookList."
            );
        }

        HashMap <Integer, Book> books = new HashMap <Integer, Book>();
        for (Book book: bookList)
            books.put(book.id, book);
        return books;
    }

    static public class BookParser {

        static public List<Book> readListJSON(final String JSONPath) {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(
                    new File(JSONPath),
                    new TypeReference<List<Book>>(){}
            );
        }
    }
}

