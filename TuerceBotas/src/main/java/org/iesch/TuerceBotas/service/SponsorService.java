package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.sponsorDTOs.NewSponsorRequestDTO;
import org.iesch.TuerceBotas.dto.requests.sponsorDTOs.SponsorUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.SponsorResponseDTO;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.Enums.ContractState;
import org.iesch.TuerceBotas.model.SponsorEntities.Contract;
import org.iesch.TuerceBotas.model.SponsorEntities.Sponsor;
import org.iesch.TuerceBotas.repository.SponsorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SponsorService {

    private final SponsorRepository sponsorRepository;

    @Transactional
    public SponsorResponseDTO createSponsor(@Valid NewSponsorRequestDTO request) {
        Sponsor sponsor = Sponsor.builder()
                .nif(request.getNif())
                .name(request.getName())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .email(request.getEmail())
                .sector(request.getSector())
                .contact(request.getContact()).build();

        if (request.getContractRequest() != null) {
            Contract contract = Contract.builder()
                    .startDate(request.getContractRequest().getStartDate())
                    .endDate(request.getContractRequest().getEndDate())
                    .paymentAmount(request.getContractRequest().getPaymentAmount())
                    .contractState(ContractState.ACTIVE)
                    .sponsorshipType(request.getContractRequest().getSponsorshipType())
                    .benefit(request.getContractRequest().getBenefit())
                    .sponsor(sponsor).build();

            sponsor.getContracts().add(contract);
        }

        return new SponsorResponseDTO(sponsorRepository.save(sponsor));
    }

    public List<SponsorResponseDTO> getAllSponsors() {
        List<Sponsor> sponsorList = sponsorRepository.findAll();
        return sponsorList.stream().map(SponsorResponseDTO::new).toList();
    }

    public SponsorResponseDTO getOne(String uuid) {
        Sponsor sponsor = sponsorRepository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(()-> new ResourceNotFoundException("No such sponsor in the system"));

        return new SponsorResponseDTO(sponsor);
    }

    @Transactional
    public SponsorResponseDTO updateSponsor(String uuid, SponsorUpdateDTO request) {
        Sponsor sponsor = sponsorRepository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(()-> new ResourceNotFoundException("No such sponsor in the system"));

        sponsor.setName(request.getName() != null && !request.getName().isBlank() ? request.getName() : sponsor.getName());
        sponsor.setPhoneNumber(request.getPhoneNumber() != null && !request.getPhoneNumber().isBlank() ? request.getPhoneNumber() : sponsor.getPhoneNumber());
        sponsor.setAddress(request.getAddress() != null && !request.getAddress().isBlank() ? request.getAddress() : sponsor.getAddress());
        sponsor.setEmail(request.getEmail() != null && !request.getEmail().isBlank() ? request.getEmail() : sponsor.getEmail());
        sponsor.setSector(request.getSector() != null && !request.getSector().isBlank() ? request.getSector() : sponsor.getSector());
        sponsor.setContact(request.getContact() != null && !request.getContact().isBlank() ? request.getContact() : sponsor.getContact());

        return new SponsorResponseDTO(sponsor);
    }

    public Integer getActiveSponsors() {
        return sponsorRepository.findSumActiveSponsors();
    }
}
