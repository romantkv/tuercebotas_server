package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.config.MemberMapper;
import org.iesch.TuerceBotas.dto.MemberRegistrationDTO;
import org.iesch.TuerceBotas.dto.MemberResponseDTO;
import org.iesch.TuerceBotas.exceptions.LoginFailedException;
import org.iesch.TuerceBotas.model.MemberEntities.Card;
import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.iesch.TuerceBotas.repository.MemberRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder encoder;
    private final MemberMapper memberMapper;

    public MemberResponseDTO memberLogin(String dni, String passwd){
        Member member = memberRepository.findByDNI(dni).orElseThrow(() ->
                    new LoginFailedException("Login failed, user or password incorrect"));

        if (!verifyPassword(member.getPasswd(), passwd)){
            throw new LoginFailedException("Login failed, user or password incorrect");
        }

        return new MemberResponseDTO(member);

    }

    private boolean verifyPassword(@NotBlank String savedPasswd, String inputedPasswd) {
        return encoder.matches(inputedPasswd,savedPasswd);
    }

    @Transactional
    public MemberResponseDTO memberRegistration(MemberRegistrationDTO request){
        Member newMember = memberMapper.toEntity(request);

        newMember.setPasswd(encoder.encode(request.getPasswd()));

        Card card = Card.builder().member(newMember).build();

        newMember.setCard(card);

        memberRepository.save(newMember);

        return new MemberResponseDTO(newMember);
    }
}
