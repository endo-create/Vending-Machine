package com.Lanza.Vending.Machine.service;

import com.Lanza.Vending.Machine.exception.InsufficentFundsException;
import com.Lanza.Vending.Machine.exception.ResourceNotFoundException;
import com.Lanza.Vending.Machine.exception.WrongQuantityException;
import com.Lanza.Vending.Machine.exception.WrongStatusException;
import com.Lanza.Vending.Machine.model.Product;
import com.Lanza.Vending.Machine.model.Slot;
import com.Lanza.Vending.Machine.model.VendingMachine;
import com.Lanza.Vending.Machine.repository.ProductRepository;
import com.Lanza.Vending.Machine.repository.SlotRepository;
import com.Lanza.Vending.Machine.repository.VendingMachineRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class SlotService {

    @Autowired
    private SlotRepository slotRepository;
    @Autowired
    private VendingMachineRepository vendingMachineRepository;
    @Autowired
    private ProductRepository productRepository;

    public Slot getSlot (String id) {
        return slotRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Slot id: " + id + " non trovato \nCerca con VMID:(ID Distributore)-(ID Slot)"));
    }

    public Slot setMaxCapacity (String id, int capacity) {
        if (capacity > 15 || capacity < 0) {
            throw new WrongQuantityException("Quantità inserita non valida \nLa quantità dev'essere maggiore di 0 e minore di 15");
        } else {
            Slot slot = slotRepository.getReferenceById(id);
            slot.setMaxCapacity(capacity);
            return slotRepository.save(slot);
        }
    }

    public List<Slot> setVMSlotsMaxCapacity (Long id, int capacity) {
        if (capacity > 15 || capacity < 0) {
            throw new WrongQuantityException("Quantità inserita non valida \nLa quantità dev'essere maggiore di 0 e minore di 15");
        } else {

            VendingMachine VM = vendingMachineRepository.getReferenceById(id);
            List<Slot> slots = VM.getSlots();

            for (int i = 0; i < VM.getMaxCapacity(); i++) {
                slots.get(i).setMaxCapacity(capacity);
            }

            VM.setSlots(slots);
            vendingMachineRepository.save(VM);
            return slots;
        }
    }

    public Product setSlotProduct (String slotId, Long productId) {
        Slot slot = slotRepository.findById(slotId).orElseThrow(() -> new ResourceNotFoundException("Slot id: " + slotId + " non trovato..."));
        Product product = productRepository.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Prodotto con ID: " + productId + " non trovato"));

        if (!product.isStatus()) {
            throw new WrongStatusException("Il prodotto " + product.getName() + " non è attivo e non può essere inserito.");
        }

        slot.setProduct(product);
        slot.setQtyProduct(0);
        slotRepository.save(slot);
        return product;
    }

    public Slot refillSlotProduct (String id) {
        Slot slot = slotRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Slot id: " + id + " non trovato \nCerca con VMID:(ID Distributore)-(ID Slot)"));
        slot.setQtyProduct(slot.getMaxCapacity());
        return slotRepository.save(slot);
    }

    public List<Slot> getAllSlotsByVMID (Long id) {
        vendingMachineRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Distributore con ID: " + id + " non trovato"));
        return slotRepository.findByVendingMachineId(id);
    }

    public int insertCoin(Long id, int coinValue) {
        VendingMachine vm = vendingMachineRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Distributore con ID: " + id + " non trovato"));
        List<Integer> validCoins = Arrays.asList(5, 10, 20, 50, 100, 200);
        if (!validCoins.contains(coinValue)) {
            throw new IllegalArgumentException("Valore moneta non valido");
        }

        vm.setActiveBalance(vm.getActiveBalance() + coinValue);
        vendingMachineRepository.save(vm);

        return vm.getActiveBalance();
    }

    @Transactional
    public String buyProduct (Long id, String slotNumber) {
            VendingMachine vendingMachine = vendingMachineRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Distributore con ID: " + id + " non trovato"));
            Slot slot = slotRepository.findByVendingMachineIdAndSlotNumber(id, slotNumber).orElseThrow(() -> new ResourceNotFoundException("Slot " + slotNumber + " non trovato nel Distributore: " + id));
            if (vendingMachine.getActiveBalance() >= slot.getProduct().getPrice() && slot.getQtyProduct()> 0) {
                slot.setQtyProduct(slot.getQtyProduct() - 1);
                slotRepository.save(slot);
                vendingMachine.setBalance(vendingMachine.getBalance() + slot.getProduct().getPrice());
                vendingMachine.setActiveBalance(vendingMachine.getActiveBalance()-slot.getProduct().getPrice());
                vendingMachineRepository.save(vendingMachine);
                return "Prodotto " + slot.getProduct().getName() + " erogato.\nSaldo: " + vendingMachine.getActiveBalance();
            } else if (vendingMachine.getActiveBalance() < slot.getProduct().getPrice()){
                throw new InsufficentFundsException("Il saldo attivo non può essere minore o uguale a 0");
            } else {
                throw new WrongQuantityException("La quantità del prodotto è 0");
            }
    }

    public int withdrawActiveBalance (Long id) {
        VendingMachine vendingMachine = vendingMachineRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Distributore con ID: " + id + " non trovato"));
        if (vendingMachine.getActiveBalance() <= 0) {
            throw new InsufficentFundsException("Non è presente saldo all'interno del Distributore");
        } else {
            int rest = vendingMachine.getActiveBalance();
            vendingMachine.setActiveBalance(0);
            vendingMachineRepository.save(vendingMachine);
            return rest;
        }
    }


}
