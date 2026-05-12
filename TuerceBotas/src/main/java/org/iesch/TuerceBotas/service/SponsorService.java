package org.iesch.TuerceBotas.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.config.AppMapper;
import org.iesch.TuerceBotas.dto.requests.NewSponsorRequestDTO;
import org.iesch.TuerceBotas.dto.responses.SponsorResponseDTO;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.SponsorEntities.Sponsor;
import org.iesch.TuerceBotas.repository.SponsorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SponsorService {

    private final AppMapper mapper;
    private final SponsorRepository sponsorRepository;

    public SponsorResponseDTO createSponsor(@Valid NewSponsorRequestDTO request) {
        Sponsor sponsor = mapper.toEntity(request);

        return new SponsorResponseDTO(sponsorRepository.save(sponsor));
    }

    public List<SponsorResponseDTO> getAllSponsors() {
        List<Sponsor> sponsorList = sponsorRepository.findAll();
        return sponsorList.stream().map(SponsorResponseDTO::new).toList();
    }

    public SponsorResponseDTO getOne(String sponsorUuid) {
        Sponsor sponsor = sponsorRepository.findByUuid(UUID.fromString(sponsorUuid))
                .orElseThrow(()-> new ResourceNotFoundException("No such card in the system"));

        return new SponsorResponseDTO(sponsor);
    }
}
