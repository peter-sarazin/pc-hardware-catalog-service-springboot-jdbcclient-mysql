package dev.petersarazin.pc_hardware_catalog_service.service;

import dev.petersarazin.pc_hardware_catalog_service.model.Brand;
import dev.petersarazin.pc_hardware_catalog_service.repository.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BrandServiceImpl implements BrandService {

    private BrandRepository brandRepository;

    @Autowired
    BrandServiceImpl( BrandRepository brandRepository ) { this.brandRepository = brandRepository; }

    @Override
    public List<Brand> findAll() {
        return brandRepository.selectAll();
    }

    @Override
    public Optional<Brand> findById(int brandId) {
        return brandRepository.findById(brandId);
    }
}
