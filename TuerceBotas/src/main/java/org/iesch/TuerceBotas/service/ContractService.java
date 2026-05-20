package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.contractDTOs.ContractUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.contractDTOs.NewContractRequestDTO;
import org.iesch.TuerceBotas.dto.responses.ContractResponseDTO;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.Enums.ContractState;
import org.iesch.TuerceBotas.model.SponsorEntities.Contract;
import org.iesch.TuerceBotas.model.SponsorEntities.Sponsor;
import org.iesch.TuerceBotas.repository.ContractRepository;
import org.iesch.TuerceBotas.repository.SponsorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ContractService {

    private final SponsorRepository sponsorRepository;
    private final ContractRepository contractRepository;

    @Transactional
    public ContractResponseDTO createNewContract(String sponsorUuid, @Valid NewContractRequestDTO request) {
        Sponsor sponsor = sponsorRepository.findByUuid(UUID.fromString(sponsorUuid))
                .orElseThrow(()-> new ResourceNotFoundException("No such sponsor in the system"));

        Contract contract = Contract.builder()
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .paymentAmount(request.getPaymentAmount())
                .sponsorshipType(request.getSponsorshipType())
                .benefit(request.getBenefit())
                .sponsor(sponsor)
                .contractState(ContractState.ACTIVE).build();

        sponsor.getContracts().add(contract);

        return new ContractResponseDTO(contract);
    }

    public List<ContractResponseDTO> getContracts(String sponsorUuid) {
        List<Contract> contracts = contractRepository.findAllBySponsor_Uuid(UUID.fromString(sponsorUuid));

        return contracts.stream().map(ContractResponseDTO::new).toList();
    }

    public ContractResponseDTO getOneContract(String uuid) {
        Contract contract = contractRepository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(()-> new ResourceNotFoundException("No such contract in the system"));

        return new ContractResponseDTO(contract);
    }

    @Transactional
    public ContractResponseDTO updateContract(String uuid, ContractUpdateDTO request) {
        Contract contract = contractRepository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(()-> new ResourceNotFoundException("No such contract in the system"));

        contract.setContractState(request.getContractState() != null ? request.getContractState() : contract.getContractState());
        contract.setBenefit(request.getBenefit() != null ? request.getBenefit() : contract.getBenefit());
        contract.setEndDate(request.getEndDate() != null ? request.getEndDate() : contract.getEndDate());

        return new ContractResponseDTO(contract);
    }

    @Transactional
    public ContractResponseDTO deactivateContract(String uuid) {
        Contract contract = contractRepository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(()-> new ResourceNotFoundException("No such contract in the system"));

        contract.setContractState(ContractState.INACTIVE);

        return new ContractResponseDTO(contract);
    }

    public Double getTotalEarnings() {
        return contractRepository.sumAllAmounts();
    }

    public Double getSponsorEarnings(String uuid) {
        return contractRepository.sumSponsorAmount(UUID.fromString(uuid));
    }
}
