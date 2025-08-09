package com.example.bookmanagementsystem.Service;

import com.example.bookmanagementsystem.DTO.*;
import com.example.bookmanagementsystem.Mapper.BookMapperDTO;
import com.example.bookmanagementsystem.Mapper.BrRnMapperDTO;
import com.example.bookmanagementsystem.Mapper.MemberMapperDTO;
import com.example.bookmanagementsystem.Model.Book;
import com.example.bookmanagementsystem.Model.EntryInfo;
import com.example.bookmanagementsystem.Model.Member;
import com.example.bookmanagementsystem.Repository.BookRepository;
import com.example.bookmanagementsystem.Repository.EntryInfoRepository;
import com.example.bookmanagementsystem.Repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private EntryInfoRepository entryInfoRepository;
    @Autowired
    private MemberMapperDTO memberMapperDTO;
    @Autowired
    private BookMapperDTO bookMapperDTO;
    @Autowired
    private BrRnMapperDTO brRnMapperDTO;

    public BookResponseDTO addBook(BookRequestDTO bookRequestDTO) {
        Book book= BookMapperDTO.toEntity(bookRequestDTO);
        bookRepository.save(book);
        return BookMapperDTO.toDTO(book);
    }

    public MemberResponseDTO addMember(MemberRequestDTO memberRequestDTO) {
        Member member = MemberMapperDTO.toEntity(memberRequestDTO);
        memberRepository.save(member);
        return MemberMapperDTO.toDTO(member);
    }

    public BookResponseDTO getBookById(long bookId) {
        Book book = bookRepository.findById(bookId).orElse(null);
        return new BookResponseDTO(
                book.getBookId(),
                book.getBookname(),
                book.getAuthor(),
                book.getTotalCopies(),
                book.getAvailableCopies()
        );
    }

    public MemberResponseDTO getMemberById(long memberId) {
        Member member = memberRepository.findById(memberId).orElse(null);
        return new MemberResponseDTO(
                member.getMemberId(),
                member.getUsername(),
                member.getPassword(),
                member.getEmail()
        );
    }

    public BwRnResponseDTO borrowBook(long bookId, long memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Member member = memberRepository.findById(memberId).orElse(null);
        if(book.getAvailableCopies()<=0)
            throw new RuntimeException("Not enough copies");

        book.setAvailableCopies(book.getAvailableCopies()-1);
        bookRepository.save(book);

        EntryInfo entryInfo = brRnMapperDTO.toEntity(member,book);
        EntryInfo entryInfo1=entryInfoRepository.save(entryInfo);
        return brRnMapperDTO.toDTO(entryInfo1);


    }

    public BwRnResponseDTO returnBook(long bookId, long memberId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Member member = memberRepository.findById(memberId).orElse(null);
        EntryInfo existingEntryInfo = entryInfoRepository
                .findByBook_BookIdAndMember_MemberIdAndReturnDateIsNull(bookId, memberId)
                .orElseThrow(() -> new RuntimeException("No active borrow record found"));
        existingEntryInfo.setReturnDate(LocalDate.now());
        if(book.getAvailableCopies()<book.getTotalCopies()){
            book.setAvailableCopies(book.getAvailableCopies()+1);
            bookRepository.save(book);
        }
        EntryInfo savedInfo=entryInfoRepository.save(existingEntryInfo);
        return brRnMapperDTO.toDTO(savedInfo);
    }

}
