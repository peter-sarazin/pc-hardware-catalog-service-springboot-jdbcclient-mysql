package dev.petersarazin.pc_hardware_catalog_service.repository;

import dev.petersarazin.pc_hardware_catalog_service.model.Motherboard;

import java.util.List;
import java.util.Optional;

public interface MotherboardRepository {

    List<Motherboard> selectAll();

    Optional<Motherboard> findById(int motherboardId);

}
