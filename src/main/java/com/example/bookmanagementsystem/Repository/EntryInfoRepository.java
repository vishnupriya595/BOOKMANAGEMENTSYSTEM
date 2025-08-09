package com.example.bookmanagementsystem.Repository;

import com.example.bookmanagementsystem.Model.Book;
import com.example.bookmanagementsystem.Model.EntryInfo;
import com.example.bookmanagementsystem.Model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EntryInfoRepository extends JpaRepository<EntryInfo,Long> {
    Optional<EntryInfo> findByBook_BookIdAndMember_MemberIdAndReturnDateIsNull(Long bookId, Long memberId);
}
