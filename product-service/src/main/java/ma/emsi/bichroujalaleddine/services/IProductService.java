package ma.emsi.bichroujalaleddine.services;

import ma.emsi.bichroujalaleddine.dtos.ProductDto;
import java.util.List;

public interface IProductService {
    ProductDto addProduct(ProductDto productDto);
    ProductDto getProductById(Long id);
    List<ProductDto> getAllProducts();
    void deleteProduct(Long id);
}
