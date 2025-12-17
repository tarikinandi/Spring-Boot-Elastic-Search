package com.tarik.ELK.controller;

import com.tarik.ELK.domain.Product;
import com.tarik.ELK.dto.ProductSaveRequestDto;
import com.tarik.ELK.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.tarik.ELK.config.RestApis.*;

@RestController
@RequestMapping(BASE_URL)
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping(SAVE)
    public ResponseEntity<Product> save(@RequestBody ProductSaveRequestDto productSaveRequestDto){
        return ResponseEntity.ok(productService.save(productSaveRequestDto));
    }


    @GetMapping(GET_ALL)
    public ResponseEntity<Iterable<Product>> getAll(){
        return ResponseEntity.ok(productService.findAll());
    }
}
