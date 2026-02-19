package com.rest.example.controller;

import com.rest.example.dto.BookDto;
import com.rest.example.mapper.BookMapper;
import com.rest.example.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;
    private final BookMapper bookMapper;

    public BookController(BookService bookService, BookMapper bookMapper) {
        this.bookService = bookService;
        this.bookMapper = bookMapper;
    }
    
    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBooks(){

        List<BookDto> books =
                bookService
                        .getAllBooks()
                        .stream()
                        .map(bookMapper::toDto)
                        .toList();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getById(@PathVariable Long id){
        return ResponseEntity.ok(bookMapper.toDto(bookService.getBookById(id)));
    }

    @PostMapping
    public ResponseEntity<BookDto> addBook(@RequestBody BookDto bookDto){
        BookDto savedBook = bookMapper.toDto(bookService.createBook(bookDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookById(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDto> updateBookById(
            @RequestBody BookDto bookDto,
            @PathVariable Long id
    ){
        BookDto updatedBook = bookMapper.toDto(bookService.updateBook(bookDto, id));
        return ResponseEntity.ok(updatedBook);
    }

}
