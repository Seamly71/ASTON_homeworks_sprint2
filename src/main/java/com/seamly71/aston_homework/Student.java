package com.seamly71.aston_homework;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class Student {

    private int id;
    private String name;
    private List<Book> books;

    public Student(
            final int id,
            final String name,
            final List<Book> books
    ) throws NullPointerException {
        this.id = id;
        this.name = Objects.requireNonNull(
                name,
                "Attempted to construct Student instance with null name"
        );
        this.books = new ArrayList<Book>(
                Objects.requireNonNull(
                        books,
                        "Attempted to construct Student instance with null book list"
                )
        );
    }

    public void setId(final int id) {
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setBooks(final List<Book> books) {
        this.books = new ArrayList<Book>(books);
    }

    public List<Book> getBooks() {
        return books;
    }

    public int hashCode(){
        return Integer.hashCode(id);
    }

    public boolean equals(final Student student) {
        return this.id == student.id;
    }

    public String toString() {
        return String.format("%s: %d books", name, books.size());
    }

    public static class StudentParser {

        public static List<Student> readListJSONAndJoinBooks(
                final String JSONPath,
                final Map<Integer, Book> booksById
        ) {
            List<UnjoinedStudent> unjoinedStudents = UnjoinedStudent.readListJSON(JSONPath);
            List<Student> students = new ArrayList<Student>();
            for (UnjoinedStudent unjoinedStudent: unjoinedStudents) {
                List<Book> books = new ArrayList<Book>();
                for (int id: unjoinedStudent.book_ids)
                    books.add(booksById.get(id));
                students.add(
                        new Student(
                                unjoinedStudent.id,
                                unjoinedStudent.name,
                                books
                        )
                );
            }
            return students;
        }

        private static class UnjoinedStudent {
            public int id;
            public String name;
            public List<Integer> book_ids;

            public static List<UnjoinedStudent> readListJSON(final String JSONPath) {
                ObjectMapper mapper = new ObjectMapper();
                return mapper.readValue(
                        new File(JSONPath),
                        new TypeReference<List<UnjoinedStudent>>(){}
                );
            }
        }
    }
}
