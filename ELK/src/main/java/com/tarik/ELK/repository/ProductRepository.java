package com.tarik.ELK.repository;

import com.tarik.ELK.domain.Product;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface ProductRepository extends ElasticsearchRepository<Product,String> {

    Iterable<Product> findByName(String name);

}
