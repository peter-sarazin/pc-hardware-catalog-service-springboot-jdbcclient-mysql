package dev.petersarazin.pc_hardware_catalog_service.restcontroller;

import dev.petersarazin.pc_hardware_catalog_service.model.Brand;
import dev.petersarazin.pc_hardware_catalog_service.model.Motherboard;
import dev.petersarazin.pc_hardware_catalog_service.service.MotherboardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class MotherboardRestController {

    private MotherboardService motherboardService;

    public MotherboardRestController( MotherboardService motherboardService ) { this.motherboardService = motherboardService;}

    @GetMapping
    ResponseEntity<List<Motherboard>> findAll() {
        List<Motherboard> motherboardList = motherboardService.findAll();
        return new ResponseEntity<>( motherboardList, HttpStatus.OK );
    }
}
