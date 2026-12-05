package dev.petersarazin.pc_hardware_catalog_service.service;

import dev.petersarazin.pc_hardware_catalog_service.model.Motherboard;
import dev.petersarazin.pc_hardware_catalog_service.repository.MotherboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MotherboardServiceImpl implements MotherboardService {

    private MotherboardRepository motherboardRepository;

    @Autowired
    MotherboardServiceImpl( MotherboardRepository motherboardRepository ) { this.motherboardRepository = motherboardRepository; }


    @Override
    public List<Motherboard> findAll() { return motherboardRepository.selectAll(); }

    @Override
    public Optional<Motherboard> findById(int motherboardId) {
        return Optional.empty();
    }
}
