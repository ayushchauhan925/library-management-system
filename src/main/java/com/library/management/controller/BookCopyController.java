package com.library.management.controller;

import com.library.management.dto.response.BookCopyResponse;
import com.library.management.enums.BookStatus;
import com.library.management.service.BookCopyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/book-copies")
public class BookCopyController {

    private final BookCopyService bookCopyService;

    public BookCopyController(BookCopyService bookCopyService) {
        this.bookCopyService = bookCopyService;
    }

    @PostMapping
    public ResponseEntity<BookCopyResponse> addCopy(@RequestParam Long bookId,
                                                      @RequestParam(required = false) String shelfLocation) {
        return ResponseEntity.ok(bookCopyService.addCopy(bookId, shelfLocation));
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<BookCopyResponse>> getCopiesByBook(@PathVariable Long bookId) {
        return ResponseEntity.ok(bookCopyService.getCopiesByBook(bookId));
    }

    @PatchMapping("/{copyId}/status")
    public ResponseEntity<BookCopyResponse> updateStatus(@PathVariable Long copyId,
                                                           @RequestBody Map<String, String> body) {
        BookStatus status = BookStatus.valueOf(body.get("status").toUpperCase());
        return ResponseEntity.ok(bookCopyService.updateStatus(copyId, status));
    }

    @DeleteMapping("/{copyId}")
    public ResponseEntity<Void> deleteCopy(@PathVariable Long copyId) {
        bookCopyService.deleteCopy(copyId);
        return ResponseEntity.noContent().build();
    }
}