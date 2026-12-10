package com.sti.library.service;

import com.sti.library.model.Book;
import com.sti.library.model.BorrowRecord;
import com.sti.library.model.Student;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class LibraryService {
    private final List<Book> books = new ArrayList<>();
    private final List<Student> students = new ArrayList<>();
    private final List<BorrowRecord> records = new ArrayList<>();
    private final AtomicLong bookIds = new AtomicLong(6);
    private final AtomicLong studentIds = new AtomicLong(4);
    private final AtomicLong recordIds = new AtomicLong(1);

    public LibraryService() {
        books.add(new Book(1L, "Noli Me Tangere", "Jose Rizal", "978-971-", 5, 5));
        books.add(new Book(2L, "El Filibusterismo", "Jose Rizal", "978-972-", 4, 4));
        books.add(new Book(3L, "Introduction to Programming", "IT Department", "STI-IT-001", 6, 6));
        books.add(new Book(4L, "Java: A Beginner's Guide", "Herbert Schildt", "978-126-", 3, 3));
        books.add(new Book(5L, "Database System Concepts", "Silberschatz", "978-007-", 2, 2));

        students.add(new Student(1L, "STI-2026-001", "Juan Dela Cruz", "BS Information Technology"));
        students.add(new Student(2L, "STI-2026-002", "Maria Santos", "BS Computer Science"));
        students.add(new Student(3L, "STI-2026-003", "Pedro Reyes", "BS Information Technology"));
    }

    public List<Book> getBooks() {
        return books.stream().sorted(Comparator.comparing(Book::getId)).toList();
    }

    public List<Student> getStudents() {
        return students.stream().sorted(Comparator.comparing(Student::getId)).toList();
    }

    public List<BorrowRecord> getRecords() {
        return records.stream().sorted(Comparator.comparing(BorrowRecord::getId).reversed()).toList();
    }

    public Book findBook(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Book was not found."));
    }

    public Student findStudent(Long id) {
        return students.stream().filter(s -> s.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Student was not found."));
    }

    public BorrowRecord findRecord(Long id) {
        return records.stream().filter(r -> r.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Borrowing record was not found."));
    }

    public void addBook(String title, String author, String isbn, int copies) {
        validateText(title, "Book title");
        validateText(author, "Author");
        if (copies < 1) throw new IllegalArgumentException("Copies must be at least 1.");
        books.add(new Book(bookIds.getAndIncrement(), title.trim(), author.trim(),
                clean(isbn), copies, copies));
    }

    public void updateBook(Long id, String title, String author, String isbn, int totalCopies) {
        Book book = findBook(id);
        validateText(title, "Book title");
        validateText(author, "Author");
        if (totalCopies < 1) throw new IllegalArgumentException("Copies must be at least 1.");
        int currentlyBorrowed = book.getTotalCopies() - book.getAvailableCopies();
        if (totalCopies < currentlyBorrowed) {
            throw new IllegalArgumentException("Total copies cannot be less than the number currently borrowed.");
        }
        book.setTitle(title.trim());
        book.setAuthor(author.trim());
        book.setIsbn(clean(isbn));
        book.setTotalCopies(totalCopies);
        book.setAvailableCopies(totalCopies - currentlyBorrowed);
    }

    public void deleteBook(Long id) {
        Book book = findBook(id);
        boolean hasActiveLoan = records.stream().anyMatch(r -> r.getBookId().equals(id) && !r.isReturned());
        if (hasActiveLoan) throw new IllegalArgumentException("This book has an active borrowing record and cannot be deleted.");
        books.remove(book);
    }

    public void addStudent(String studentNumber, String fullName, String course) {
        validateText(studentNumber, "Student number");
        validateText(fullName, "Student name");
        validateText(course, "Course");
        boolean duplicate = students.stream().anyMatch(s -> s.getStudentNumber().equalsIgnoreCase(studentNumber.trim()));
        if (duplicate) throw new IllegalArgumentException("That student number is already registered.");
        students.add(new Student(studentIds.getAndIncrement(), studentNumber.trim(), fullName.trim(), course.trim()));
    }

    public void borrowBook(Long studentId, Long bookId) {
        Student student = findStudent(studentId);
        Book book = findBook(bookId);
        if (book.getAvailableCopies() < 1) throw new IllegalArgumentException("This book is currently unavailable.");
        long activeLoans = records.stream()
                .filter(r -> r.getStudentId().equals(student.getId()) && !r.isReturned()).count();
        if (activeLoans >= 3) throw new IllegalArgumentException("A student may borrow up to 3 books at a time.");
        LocalDate today = LocalDate.now();
        records.add(new BorrowRecord(recordIds.getAndIncrement(), bookId, studentId,
                today, today.plusDays(7), null));
        book.setAvailableCopies(book.getAvailableCopies() - 1);
    }

    public void returnBook(Long recordId) {
        BorrowRecord record = findRecord(recordId);
        if (record.isReturned()) throw new IllegalArgumentException("This book has already been returned.");
        record.setReturnDate(LocalDate.now());
        Book book = findBook(record.getBookId());
        book.setAvailableCopies(book.getAvailableCopies() + 1);
    }

    public long getTotalCopies() {
        return books.stream().mapToLong(Book::getTotalCopies).sum();
    }

    public long getAvailableCopies() {
        return books.stream().mapToLong(Book::getAvailableCopies).sum();
    }

    public long getBorrowedCount() {
        return records.stream().filter(r -> !r.isReturned()).count();
    }

    private void validateText(String value, String label) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(label + " is required.");
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
