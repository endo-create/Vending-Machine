package com.Lanza.Vending.Machine.controller;

import com.Lanza.Vending.Machine.model.VendingMachine;
import com.Lanza.Vending.Machine.service.VendingMachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/VM")
public class VendingMachineController {

    @Autowired
    private VendingMachineService vendingMachineService;

    @GetMapping("/GetVM:{id}")
    public String getVM (@PathVariable Long id) {
        VendingMachine VM = vendingMachineService.getVM(id);
        return "Distributore: " + id + "\n" +
                "Saldo: " + (VM.getBalance() / 100.0) + "€\n" +
                "Capacità: " + VM.getMaxCapacity() + "\n" +
                "Saldo Attivo: " + (VM.getActiveBalance() / 100.0);
    }

    @PostMapping("/PostVM")
    public String postVM (@RequestParam int capacity) {
        VendingMachine VM = vendingMachineService.saveVendingMachine(capacity);
        return "Distributore con ID: " + VM.getId() + " creato";
    }


    @DeleteMapping("/DeleteVM:{id}")
    public String deleteVM (@PathVariable Long id) {
        vendingMachineService.deleteVM(id);
        return "Distributore con ID " + id + " eliminato";
    }

}
