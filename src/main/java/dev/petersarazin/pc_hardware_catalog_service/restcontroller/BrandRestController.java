package dev.petersarazin.pc_hardware_catalog_service.restcontroller;

import dev.petersarazin.pc_hardware_catalog_service.model.Brand;
import dev.petersarazin.pc_hardware_catalog_service.service.BrandService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping( "/brand")
public class BrandRestController {
    Logger logger = LoggerFactory.getLogger( BrandRestController.class);

    private BrandService brandService;

    @Autowired
    public BrandRestController( BrandService brandService ) {
        this.brandService = brandService;
    }

    @GetMapping
    ResponseEntity<List<Brand>> findAll() {
        List<Brand> brandList = brandService.findAll();
        return new ResponseEntity<>( brandList, HttpStatus.OK );
    }

    @GetMapping("{brandId}")
    ResponseEntity<Brand> findById( @PathVariable Integer brandId) {
        Optional<Brand> optional = brandService.findById(brandId);

        if( optional.isEmpty() ) {
            return new ResponseEntity<>( HttpStatus.NOT_FOUND);
        }
        else {
            return new ResponseEntity<>(optional.get(),HttpStatus.OK);
        }
    }

}
