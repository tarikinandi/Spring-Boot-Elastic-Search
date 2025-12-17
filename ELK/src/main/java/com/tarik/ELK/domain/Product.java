package com.tarik.ELK.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.elasticsearch.annotations.Document;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Document( indexName = "product")
public class Product {

    @Id
    String id;
    String name;
    String description;

    @Transient
    String nameUpperCase;

    Long productionDate;

    Boolean isAvailable;
}
