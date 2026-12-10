package com.sti.library.controller;

import com.sti.library.model.Book;
import com.sti.library.model.BorrowRecord;
import com.sti.library.model.Student;
import com.sti.library.service.LibraryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LibraryController {
    private final LibraryService library;

    public LibraryController(LibraryService library) {
        this.library = library;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalBooks", library.getTotalCopies());
        model.addAttribute("availableBooks", library.getAvailableCopies());
        model.addAttribute("borrowedBooks", library.getBorrowedCount());
        model.addAttribute("totalStudents", library.getStudents().size());
        model.addAttribute("recentRecords", library.getRecords().stream().limit(5).toList());
        addLookups(model);
        return "dashboard";
    }

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", library.getBooks());
        model.addAttribute("newBook", new Book());
        return "books";
    }

    @PostMapping("/books/add")
    public String addBook(@RequestParam String title, @RequestParam String author,
                          @RequestParam(required = false) String isbn, @RequestParam int copies,
                          RedirectAttributes redirect) {
        return runAction(redirect, () -> library.addBook(title, author, isbn, copies), "/books");
    }

    @GetMapping("/books/{id}/edit")
    public String editBook(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        try {
            model.addAttribute("book", library.findBook(id));
            return "edit-book";
        } catch (IllegalArgumentException ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
            return "redirect:/books";
        }
    }

    @PostMapping("/books/{id}/edit")
    public String updateBook(@PathVariable Long id, @RequestParam String title,
                             @RequestParam String author, @RequestParam(required = false) String isbn,
                             @RequestParam int totalCopies, RedirectAttributes redirect) {
        return runAction(redirect, () -> library.updateBook(id, title, author, isbn, totalCopies), "/books");
    }

    @PostMapping("/books/{id}/delete")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirect) {
        return runAction(redirect, () -> library.deleteBook(id), "/books");
    }

    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("students", library.getStudents());
        return "students";
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestParam String studentNumber, @RequestParam String fullName,
                             @RequestParam String course, RedirectAttributes redirect) {
        return runAction(redirect, () -> library.addStudent(studentNumber, fullName, course), "/students");
    }

    @GetMapping("/borrow")
    public String borrow(Model model) {
        addLookups(model);
        return "borrow";
    }

    @PostMapping("/borrow")
    public String processBorrow(@RequestParam Long studentId, @RequestParam Long bookId,
                                RedirectAttributes redirect) {
        return runAction(redirect, () -> library.borrowBook(studentId, bookId), "/records");
    }

    @GetMapping("/records")
    public String records(Model model) {
        model.addAttribute("records", library.getRecords());
        addLookups(model);
        return "records";
    }

    @PostMapping("/records/{id}/return")
    public String returnBook(@PathVariable Long id, RedirectAttributes redirect) {
        return runAction(redirect, () -> library.returnBook(id), "/records");
    }

    @ModelAttribute("pageTitle")
    public String pageTitle() {
        return "STI College Baliuag Library";
    }

    private void addLookups(Model model) {
        model.addAttribute("books", library.getBooks());
        model.addAttribute("students", library.getStudents());
        model.addAttribute("allBooks", library.getBooks());
        model.addAttribute("allStudents", library.getStudents());
        model.addAttribute("allRecords", library.getRecords());
    }

    private String runAction(RedirectAttributes redirect, Runnable action, String destination) {
        try {
            action.run();
            redirect.addFlashAttribute("success", "Transaction completed successfully.");
        } catch (IllegalArgumentException ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:" + destination;
    }
}
