package com.seamly71.ASTON_homework_sprint2;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo {

    private static final String booksPath = "src/main/java/com/seamly71/ASTON_homework_sprint2/data/books.json";
    private static final String studentsPath = "src/main/java/com/seamly71/ASTON_homework_sprint2/data/students.json";

    public static void main(String[] args) {
        List<Student> students = getStudents(booksPath, studentsPath);

        System.out.println("\nВывести в консоль каждого студента\n");
        printStudents(students.stream());

        System.out.println("\nПолучить для каждого студента список книг\n");
        System.out.println(mapStudentsToBooks(students.stream()));

        System.out.println("\nПолучить книги\n");
        System.out.println(getBooks(students.stream()));

        System.out.println("\nОтсортировать книги по количеству страниц\n");
        System.out.println(getPageOrderedBooks(students.stream()));

        System.out.println("\nОставить только уникальные книги\n");
        System.out.println(getUniqueBooks(students.stream()));

        System.out.println("\nОтфильтровать книги, оставив только те, которые были выпущены после 2000 года\n");
        // Меняю лимит на 1900, т.к. книг старше 2000 года в выборке нет.
        System.out.println(filterOldBooks(students.stream(), 1900));

        System.out.println("\nОграничить стрим на 3 элементах\n");
        System.out.println(limitStudents(students.stream(), 3));

        System.out.println("\nПолучить из книг годы выпуска\n");
        System.out.println(mapBooksToYear(students.stream()));

        System.out.println("\nПри помощи методов короткого замыкания вернуть Optional от года\n");
        System.out.println(findByYear(students.stream(), 1886));
        System.out.println(findByYear(students.stream(), 2077));

        System.out.println("\nПри помощи методов получения значения из Optional вывести в консоль год выпуска найденной книги, либо запись о том, что такая книга отсутствует\n");
        printYearByTitle(students.stream(), "War and Peace");
        printYearByTitle(students.stream(), "Imaginary title");
    }

    private static List<Student> getStudents (
            final String booksPath,
            final String studentsPath
    ) {
        List<Book> books = Book.BookParser.readListJSON(booksPath);
        HashMap<Integer, Book> booksById = Book.mapByIds(books);
        return Student.StudentParser.readListJSONAndJoinBooks(
                studentsPath,
                booksById
        );
    }

    private static void printStudents(Stream<Student> studentStream) {
        studentStream.forEach(System.out::println);
    }

    private static Map<Student, List<Book>> mapStudentsToBooks(Stream<Student> studentStream) {
        return studentStream.collect(Collectors.toMap(
                student -> student,
                student -> student.books
        ));
    }

    private static List<Book> getBooks(Stream<Student> studentStream) {
        return studentStream.flatMap(
                student -> student.books.stream()
        ).toList();
    }

    private static List<Book> getPageOrderedBooks(Stream<Student> studentStream) {
        return studentStream.flatMap(
                student -> student.books.stream()
        ).sorted(
                Comparator.comparingInt(a -> a.pages)
        ).toList();
    }

    private static Set<Book> getUniqueBooks(Stream<Student> studentStream) {
        return studentStream.flatMap(
                student -> student.books.stream()
        ).collect(Collectors.toSet());
    }

    private static List<Book> filterOldBooks(
            Stream<Student> studentStream,
            int yearLimit
    ) {
        return studentStream.flatMap(
                student -> student.books.stream()
        ).filter(
                book -> book.year > yearLimit
        ).toList();
    }

    private static List<Student> limitStudents(
            Stream<Student> studentStream,
            int limit
    ) {
        return studentStream.limit(limit).toList();
    }

    private static Map<Book, Integer> mapBooksToYear(Stream<Student> studentStream) {
        return studentStream.flatMap(
                student -> student.books.stream()
        ).collect(Collectors.toMap(
                book -> book,
                book -> book.year
        ));
    }

    private static Optional<Book> findByYear(
            Stream<Student> studentStream,
            int year
    ) {
        return studentStream.flatMap(
                student -> student.books.stream()
        ).filter(
                book -> book.year == year
        ).findAny();
    }

    private static void printYearByTitle(
            Stream<Student> studentStream,
            final String title
    ) {
        System.out.println(studentStream.flatMap(
                student -> student.books.stream()
        ).filter(
                book -> book.title.equals(title)
        ).findAny().map(
                book -> String.valueOf(book.year)
        ).orElse("Книги с таким названием нет."));
    }
}
