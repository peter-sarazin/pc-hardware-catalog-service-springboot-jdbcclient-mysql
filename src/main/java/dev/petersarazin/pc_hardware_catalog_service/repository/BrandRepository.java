package dev.petersarazin.pc_hardware_catalog_service.repository;

import dev.petersarazin.pc_hardware_catalog_service.model.Brand;

import java.util.List;
import java.util.Optional;

public interface BrandRepository {
    List<Brand> selectAll();

    Optional<Brand> findById(int brandId);
}
