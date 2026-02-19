package com.rest.example.mapper;

import com.rest.example.dto.BookDto;
import com.rest.example.entity.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {

    Book toEntity(BookDto bookDto);
    BookDto toDto(Book book);
}
