package com.rest.example.service;

import com.rest.example.dto.BookDto;
import com.rest.example.entity.Book;
import com.rest.example.exception.BookNotFoundException;
import com.rest.example.exception.ExceptionResponse;
import com.rest.example.mapper.BookMapper;
import com.rest.example.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    public Book createBook(BookDto bookDto) {
        Book book = bookMapper.toEntity(bookDto);
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException(
                                ExceptionResponse.BOOK_NOT_FOUND.getMessage()
                        )
                );
    }

    public void deleteBook(Long id) {
        if(!bookRepository.existsById(id)){
            throw new BookNotFoundException(ExceptionResponse.BOOK_NOT_FOUND.getMessage());
        }
        bookRepository.deleteById(id);
    }


    public Book updateBook(BookDto bookDto, Long id){
        Book book = bookRepository
                .findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException(
                                ExceptionResponse.BOOK_NOT_FOUND.getMessage()
                        )
                );
        book.setTitle(bookDto.title());
        book.setPrice(bookDto.price());
        return bookRepository.save(book);
    }
}
