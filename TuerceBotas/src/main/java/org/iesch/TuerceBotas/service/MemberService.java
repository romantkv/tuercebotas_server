package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.config.JwtUtils;
import org.iesch.TuerceBotas.dto.requests.AdminMemberUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.ChangePasswdRequestDTO;
import org.iesch.TuerceBotas.dto.requests.MemberUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.AuthResponseDTO;
import org.iesch.TuerceBotas.dto.requests.MemberRegistrationDTO;
import org.iesch.TuerceBotas.dto.responses.MemberResponseDTO;
import org.iesch.TuerceBotas.exceptions.BusinessException;
import org.iesch.TuerceBotas.exceptions.LoginFailedException;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.Enums.MemberState;
import org.iesch.TuerceBotas.model.Enums.MemberType;
import org.iesch.TuerceBotas.model.MemberEntities.Card;
import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.iesch.TuerceBotas.repository.MemberRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    public AuthResponseDTO memberLogin(String dni, String passwd){
        Member member = memberRepository.findByDNI(dni).orElseThrow(() ->
                    new LoginFailedException("Login failed, user or password incorrect"));

        if (!verifyPassword(member.getPasswd(), passwd)){
            throw new LoginFailedException("Login failed, user or password incorrect");
        }

        String token = jwtUtils.generateToken(member.getUuid(),member.getRole().toString());

        return new AuthResponseDTO(token,new MemberResponseDTO(member));

    }

    private boolean verifyPassword(@NotBlank String savedPasswd, String inputtedPasswd) {
        return encoder.matches(inputtedPasswd,savedPasswd);
    }

    @Transactional
    public AuthResponseDTO memberRegistration(MemberRegistrationDTO request){
        if (!request.getPasswd().equals(request.getRepeatPasswd())){
            throw new BusinessException("Registration failed, the passwords dont match");
        }

        Optional<Member> dbMember = memberRepository.findByDNI(request.getDni());

        if (dbMember.isPresent()){
            throw new BusinessException("User with this Dni already exists");
        }

        Member newMember = Member.builder()
                .DNI(request.getDni())
                .name(request.getName())
                .lastName(request.getLastName())
                .birthDate(request.getBirthDate())
                .address(request.getAddress())
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .memberType(request.getMemberType()).build();

        newMember.setPasswd(encoder.encode(request.getPasswd()));

        Card card = Card.builder().member(newMember).build();
        newMember.setCard(card);

        memberRepository.save(newMember);

        String token = jwtUtils.generateToken(newMember.getUuid(),newMember.getRole().toString());

        return new AuthResponseDTO(token,new MemberResponseDTO(newMember));
    }

    @Transactional
    public MemberResponseDTO updateMyData(String uuid, MemberUpdateDTO request) {
        Member member = memberRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("Member not found"));

        member.setName(request.getName() != null && !request.getName().isBlank() ? request.getName() : member.getName());
        member.setLastName(request.getLastname() != null && !request.getLastname().isBlank() ? request.getLastname() : member.getLastName());
        member.setAddress(request.getAddress() != null && !request.getAddress().isBlank() ? request.getAddress() : member.getAddress());
        member.setEmail(request.getEmail() != null && !request.getEmail().isBlank() ? request.getEmail() : member.getEmail());
        member.setPhoneNumber(request.getPhoneNumber() != null && !request.getPhoneNumber().isBlank() ? request.getPhoneNumber() : member.getPhoneNumber());

        return new MemberResponseDTO(member);
    }

    @Transactional
    public MemberResponseDTO updateMemberData(String uuid, AdminMemberUpdateDTO request) {
        Member member = memberRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("Member not found"));

        member.setDNI(request.getDNI() != null && !request.getDNI().isBlank() ? request.getDNI() : member.getDNI());
        member.setBirthDate(request.getBirthDate() != null ?  request.getBirthDate() : member.getBirthDate());
        member.setMemberType(request.getMemberType() != null ? request.getMemberType() : member.getMemberType());
        member.setMemberState(request.getMemberState() != null  ? request.getMemberState() : member.getMemberState());

        return new MemberResponseDTO(member);
    }

    @Transactional
    public MemberResponseDTO deactivateMember(String uuid) {
        Member member = memberRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("Member not found"));
        member.setMemberState(MemberState.DEACTIVATED);
        return new MemberResponseDTO(member);
    }

    @Transactional
    public MemberResponseDTO updateMyPasswd(String uuid, @Valid ChangePasswdRequestDTO request) {
        Member member = memberRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("Didnt find the member with the uuid: "+uuid));

        if (!verifyPassword(member.getPasswd(), request.getCurrentPasswd())){
            throw new BusinessException("The current password isn't correct");
        }

        if (!request.getNewPasswd().equals(request.getRepeatNewPasswd())){
            throw new BusinessException("The new passwords dont match");
        }

        member.setPasswd(encoder.encode(request.getNewPasswd()));

        return new MemberResponseDTO(member);
    }


    public List<MemberResponseDTO> getAllMembers(){
        return memberRepository.findAll().stream().map(MemberResponseDTO::new).toList();
    }

    public MemberResponseDTO getMyProfile(String uuid) {
        Member member = memberRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("Member not found"));
        return new MemberResponseDTO(member);
    }

    public MemberResponseDTO getMember(String cardNumber) {
        Member member = memberRepository.findByCard_CardNumber(cardNumber).orElseThrow(()->
                new ResourceNotFoundException("Member not found"));
        return new MemberResponseDTO(member);
    }

    public Integer countMembers() {
        return memberRepository.countMembers();
    }
}
