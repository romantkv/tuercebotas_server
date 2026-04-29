package org.iesch.TuerceBotas.service;

import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.exceptions.LoginFailedException;
import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.iesch.TuerceBotas.repository.MemberRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder encoder;

    public Member memberLogin(String dni, String passwd){
        Member member = memberRepository.findByDNI(dni).orElseThrow(() ->
                    new LoginFailedException("Login failed, user or password incorrect"));

        if (!verifyPassword(member.getPasswd(), passwd)){
            throw new LoginFailedException("Login failed, user or password incorrect");
        }

        return member;

    }

    private boolean verifyPassword(@NotBlank String savedPasswd, String inputedPasswd) {
        return encoder.matches(inputedPasswd,savedPasswd);
    }
}
