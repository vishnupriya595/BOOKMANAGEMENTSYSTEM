package com.example.bookmanagementsystem.Mapper;

import com.example.bookmanagementsystem.DTO.MemberRequestDTO;
import com.example.bookmanagementsystem.DTO.MemberResponseDTO;
import com.example.bookmanagementsystem.Model.Member;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class MemberMapperDTO {

    public static Member toEntity(MemberRequestDTO memberRequestDTO) {
        Member member = new Member();
        member.setUsername(memberRequestDTO.getUsername());
        member.setPassword(memberRequestDTO.getPassword());
        member.setEmail(memberRequestDTO.getEmail());
        return member;
    }

   public static MemberResponseDTO toDTO(Member member) {
        MemberResponseDTO memberResponseDTO = new MemberResponseDTO();
        return new MemberResponseDTO(
                member.getMemberId(),
                member.getUsername(),
                member.getPassword(),
                member.getEmail()
        );
   }
}
