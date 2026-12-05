package dev.petersarazin.pc_hardware_catalog_service.service;

import dev.petersarazin.pc_hardware_catalog_service.model.Motherboard;

import java.util.List;
import java.util.Optional;

public interface MotherboardService {

    List<Motherboard> findAll();

    Optional<Motherboard> findById(int motherboardId);
}
