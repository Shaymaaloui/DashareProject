package com.example.darshare.Services;

import com.example.darshare.Entities.Contract;
import com.example.darshare.Repositories.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContractService {
    @Autowired
    private ContractRepository contractRepository;

    public Contract createContract(Contract contract) {
        return contractRepository.save(contract);
    }

    public void terminateContract(Long id) {
        contractRepository.deleteById(id);
    }

    // Additional methods for updating contracts, etc.
}