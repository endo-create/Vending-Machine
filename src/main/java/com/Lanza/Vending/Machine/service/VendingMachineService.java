package com.Lanza.Vending.Machine.service;

import com.Lanza.Vending.Machine.exception.ResourceNotFoundException;
import com.Lanza.Vending.Machine.model.Slot;
import com.Lanza.Vending.Machine.model.VendingMachine;
import com.Lanza.Vending.Machine.repository.VendingMachineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VendingMachineService {

    @Autowired
    private VendingMachineRepository vendingMachineRepository;

    public VendingMachine saveVendingMachine(Integer capacity) {


        VendingMachine savedVM = new VendingMachine();
        savedVM.setMaxCapacity(capacity);
        savedVM.setBalance(0);
        vendingMachineRepository.save(savedVM);



        List<Slot> slots = new ArrayList<>();

        for (int i = 1; i <= savedVM.getMaxCapacity(); i++) {
            Slot slot = new Slot();
            slot.setId("VMID:" + savedVM.getId() + "-" + i);
            slot.setSlotNumber("A" + i);
            slot.setVendingMachine(savedVM);
            slot.setQtyProduct(0);
            slots.add(slot);
        }


        savedVM.setSlots(slots);

        return vendingMachineRepository.save(savedVM);
    }


    public VendingMachine getVM (Long id) {
        return vendingMachineRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Distributore non trovato con ID: " + id));
    }

    public void deleteVM (Long id) {
        VendingMachine vendingMachine = vendingMachineRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Distributore non trovato con ID: " + id));
        vendingMachineRepository.deleteById(vendingMachine.getId());
    }




}
