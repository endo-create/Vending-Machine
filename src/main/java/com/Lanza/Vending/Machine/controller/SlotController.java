package com.Lanza.Vending.Machine.controller;

import com.Lanza.Vending.Machine.model.Product;
import com.Lanza.Vending.Machine.model.Slot;
import com.Lanza.Vending.Machine.service.SlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/VM/Slots")
public class SlotController {

    @Autowired
    private SlotService slotService;

    @GetMapping("/GetSlot:{id}")
    public Slot getSlot(String id) {
        return slotService.getSlot(id);
    }

    @PostMapping("/SetSlotCapacity:{id}")
    public String setSlotCapacity(@PathVariable String id, Integer capacity) {
        slotService.setMaxCapacity(id, capacity);
        return "Slot con ID: " + id + " impostato correttamente con capacità: " + capacity;
    }

    @PostMapping("/SetSlotsCapacityByVMID:{id}")
    public String setMaxVMSlotCapacity(@PathVariable Long id, Integer capacity) {
        slotService.setVMSlotsMaxCapacity(id, capacity);
        return "Distributore con ID: " + id + " ha ora tutti gli slot con capacità: " + capacity;
    }

    @PostMapping("/SetSlotProduct")
    public String setSlotProduct(@RequestParam String slotID, Long productID) {
        Product product = slotService.setSlotProduct(slotID, productID);
        return "Slot con ID: " + slotID + " contiene ora il prodotto: " + product.getName();
    }

    @GetMapping("/GetAllSlotsByVMID:{id}")
    public List<Slot> getSlotsByVMID (@PathVariable Long id) {
        return slotService.getAllSlotsByVMID(id);
    }

    @PutMapping("/RefillSlot:{id}")
    public String refillProduct (@PathVariable String id) {
        Slot slot = slotService.refillSlotProduct(id);
        return "Slot con ID: " + id + " contiene ora: " + slot.getQtyProduct() + " pz " + slot.getProduct().getName();
    }

    @PutMapping("/InsertCoinVMID:{id}")
    public String insertCoin (@PathVariable Long id, int coinvalue) {
        int activeBalance = slotService.insertCoin(id, coinvalue);
        return "Saldo attivo: " + activeBalance;
    }

    @PostMapping("/BuyProduct")
    public String buyProduct(@RequestParam Long id, String slotNumber) {
        String string = slotService.buyProduct(id, slotNumber);
        return string;
    }

    @PostMapping("/WithdrawVMID:{id}")
    public String withdraw(@PathVariable Long id) {
        int rest = slotService.withdrawActiveBalance(id);
        return "Resto erogato: " + rest;
    }

}
