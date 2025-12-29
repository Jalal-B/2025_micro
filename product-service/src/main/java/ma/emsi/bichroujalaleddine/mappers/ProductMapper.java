package ma.emsi.bichroujalaleddine.mappers;

import ma.emsi.bichroujalaleddine.dtos.ProductDto;
import ma.emsi.bichroujalaleddine.entities.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "user", ignore = true)
    ProductDto toDto(ProductEntity entity);

    ProductEntity toEntity(ProductDto dto);
}
