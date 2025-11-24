package com.example.darshare.Controllers;

import com.example.darshare.Entities.Contract;
import com.example.darshare.Services.ContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contracts")
@CrossOrigin(origins = "*")
public class ContractController {
    @Autowired
    private ContractService contractService;

    @PostMapping
    public ResponseEntity<Contract> createContract(@RequestBody Contract contract) {
        Contract createdContract = contractService.createContract(contract);
        return ResponseEntity.ok(createdContract);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> terminateContract(@PathVariable Long id) {
        contractService.terminateContract(id);
        return ResponseEntity.noContent().build();
    }

    // Additional endpoints for updating contracts, etc.
}
