package com.tarik.ELK.service;

import com.tarik.ELK.domain.Product;
import com.tarik.ELK.dto.ProductSaveRequestDto;
import com.tarik.ELK.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;


    public Product save(ProductSaveRequestDto productSaveRequestDto) {
        return productRepository.save(Product.builder()
                .name(productSaveRequestDto.getName())
                .description(productSaveRequestDto.getDescription())
                .productionDate(productSaveRequestDto.getProductionDate())
                .nameUpperCase(productSaveRequestDto.getName().toUpperCase())
                .isAvailable(true)
                .build());
    }

    public Iterable<Product> findAll() {
        return productRepository.findAll();
    }
}
