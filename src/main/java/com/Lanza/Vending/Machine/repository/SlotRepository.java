package com.Lanza.Vending.Machine.repository;

import com.Lanza.Vending.Machine.model.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SlotRepository extends JpaRepository<Slot, String> {

    @Query("SELECT s FROM Slot s WHERE s.vendingMachine.id = :id")
    List<Slot> findByVendingMachineId (@Param("id") Long id);

    Optional<Slot> findByVendingMachineIdAndSlotNumber(Long id, String slotNumber);
}
