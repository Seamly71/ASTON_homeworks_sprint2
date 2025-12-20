package com.seamly71.aston_homework;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.stream.Collectors;

public class Demo {

    private static final String booksPath = "src/main/java/com/seamly71/aston_homework/data/books.json";
    private static final String studentsPath = "src/main/java/com/seamly71/aston_homework/data/students.json";
    private static final int yearLimit = 1900;
    private static final int limit = 3;
    private static final int targetYear = 1987;

    public static void main(String[] args) {
        List<Student> students = getStudents(booksPath, studentsPath);

        students.stream().peek(System.out::println) // Пункт 1: Stream<Student>
                .collect(Collectors.toMap(
                        student -> student,
                        Student::getBooks
                )) // Пункт 2: Map<Student, Book>
                .values().stream().flatMap(
                        Collection::stream
                ).toList() // Пункт 3: List<Book>
                .stream().sorted(
                        Comparator.comparingInt(Book::getPages)
                ).toList() // Пункт 4: List<Book>
                .stream().collect(Collectors.toSet()) // Пункт 5: Set<Book>
                .stream().filter(
                        book -> book.getYear() > yearLimit
                ).collect(Collectors.toSet()) // Пункт 6: Set<Book>
                .stream().limit(limit) // Пункт 7: Stream<Book>
                .collect(Collectors.toMap(
                        book -> book,
                        Book::getYear
                )) // Пункт 8: Map<Book, Integer>
                .values().stream().filter(
                        year -> year==targetYear
                ).findAny() // Пункт 9: Optional<Integer>
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Книги с таким годом нет")
                ); // Пункт 10: void
    }

    private static List<Student> getStudents (
            final String booksPath,
            final String studentsPath
    ) {
        List<Book> books = Book.BookParser.readListJSON(booksPath);
        Map<Integer, Book> booksById = books.stream().collect(Collectors.toMap(
                Book::getId,
                book -> book
        ));
        return Student.StudentParser.readListJSONAndJoinBooks(
                studentsPath,
                booksById
        );
    }
}
