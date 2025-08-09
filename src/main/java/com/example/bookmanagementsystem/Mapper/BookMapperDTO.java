package com.example.bookmanagementsystem.Mapper;

import com.example.bookmanagementsystem.DTO.BookRequestDTO;
import com.example.bookmanagementsystem.DTO.BookResponseDTO;
import com.example.bookmanagementsystem.Model.Book;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class BookMapperDTO {

    public static Book toEntity(BookRequestDTO bookRequestDTO) {
        Book book = new Book();
        book.setBookname(bookRequestDTO.getBookName());
        book.setAuthor(bookRequestDTO.getAuthor());
        book.setTotalCopies(bookRequestDTO.getTotalCopies());
        book.setAvailableCopies(bookRequestDTO.getAvailableCopies());
        return book;

    }

    public static BookResponseDTO toDTO(Book book) {
        return new BookResponseDTO(
                book.getBookId(),
                book.getBookname(),
                book.getAuthor(),
                book.getTotalCopies(),
                book.getAvailableCopies()
        );

    }
}
