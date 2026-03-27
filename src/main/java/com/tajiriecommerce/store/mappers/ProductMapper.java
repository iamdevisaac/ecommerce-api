package com.tajiriecommerce.store.mappers;

import com.tajiriecommerce.store.dtos.ProductDto;
import com.tajiriecommerce.store.entities.Product;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDto toDto(Product product);
}
