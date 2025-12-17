package com.tarik.ELK.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductSaveRequestDto {
    String name;
    String description;
    Long productionDate;
}
