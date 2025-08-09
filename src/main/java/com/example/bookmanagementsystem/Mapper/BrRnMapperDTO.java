package com.example.bookmanagementsystem.Mapper;

import com.example.bookmanagementsystem.DTO.BwRnResponseDTO;
import com.example.bookmanagementsystem.Model.Book;
import com.example.bookmanagementsystem.Model.EntryInfo;
import com.example.bookmanagementsystem.Model.Member;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
@Component
@Data

public class BrRnMapperDTO {

    public EntryInfo toEntity(Member member, Book book){
        EntryInfo entryInfo = new EntryInfo();
        entryInfo.setBook(book);
        entryInfo.setMember(member);
        entryInfo.setBorrowDate(LocalDate.now());
        return entryInfo;
    }

    public BwRnResponseDTO toDTO(EntryInfo entryInfo) {
        BwRnResponseDTO bwRnDTO = new BwRnResponseDTO();

        return new BwRnResponseDTO(
                entryInfo.getMember().getMemberId(),
                entryInfo.getMember().getUsername(),
                entryInfo.getBook().getBookname(),
                entryInfo.getBook().getAuthor(),
                entryInfo.getBorrowDate(),
                entryInfo.getReturnDate()
        );
    }
}
