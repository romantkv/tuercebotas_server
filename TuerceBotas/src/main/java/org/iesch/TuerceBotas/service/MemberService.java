package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.config.JwtUtils;
import org.iesch.TuerceBotas.config.MemberMapper;
import org.iesch.TuerceBotas.dto.responses.AuthResponseDTO;
import org.iesch.TuerceBotas.dto.MemberRegistrationDTO;
import org.iesch.TuerceBotas.dto.responses.MemberResponseDTO;
import org.iesch.TuerceBotas.exceptions.BusinessException;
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
    private final JwtUtils jwtUtils;

    public AuthResponseDTO memberLogin(String dni, String passwd){
        Member member = memberRepository.findByDNI(dni).orElseThrow(() ->
                    new LoginFailedException("Login failed, user or password incorrect"));

        if (!verifyPassword(member.getPasswd(), passwd)){
            throw new LoginFailedException("Login failed, user or password incorrect");
        }

        String token = jwtUtils.generateToken(member.getUuid());

        return new AuthResponseDTO(new MemberResponseDTO(member),token);

    }

    private boolean verifyPassword(@NotBlank String savedPasswd, String inputedPasswd) {
        return encoder.matches(inputedPasswd,savedPasswd);
    }

    @Transactional
    public AuthResponseDTO memberRegistration(MemberRegistrationDTO request){
        if (!request.getPasswd().equals(request.getRepeatPasswd())){
            throw new BusinessException("Registration failed, the passwords dont match");
        }

        Member newMember = memberMapper.toEntity(request);

        newMember.setPasswd(encoder.encode(request.getPasswd()));

        Card card = Card.builder().member(newMember).build();

        newMember.setCard(card);

        memberRepository.save(newMember);

        String token = jwtUtils.generateToken(newMember.getUuid());

        return new AuthResponseDTO(new MemberResponseDTO(newMember),token);
    }
}
