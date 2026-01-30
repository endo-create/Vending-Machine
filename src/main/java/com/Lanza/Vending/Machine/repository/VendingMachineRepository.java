package com.Lanza.Vending.Machine.repository;

import com.Lanza.Vending.Machine.model.VendingMachine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendingMachineRepository extends JpaRepository<VendingMachine, Long> {

}
