package ma.emsi.bichroujalaleddine.services;

import lombok.extern.slf4j.Slf4j;
import ma.emsi.bichroujalaleddine.dtos.ProductDto;
import ma.emsi.bichroujalaleddine.dtos.UserDto;
import ma.emsi.bichroujalaleddine.entities.ProductEntity;
import ma.emsi.bichroujalaleddine.mappers.ProductMapper;
import ma.emsi.bichroujalaleddine.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final UserServiceClient userServiceClient;

    public ProductServiceImpl(ProductRepository productRepository,
                              ProductMapper productMapper,
                              UserServiceClient userServiceClient) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.userServiceClient = userServiceClient;
    }

    @Override
    public ProductDto addProduct(ProductDto productDto) {
        log.info("Ajout d'un produit: {}", productDto.getName());
        ProductEntity entity = productMapper.toEntity(productDto);
        ProductEntity saved = productRepository.save(entity);
        return productMapper.toDto(saved);
    }

    @Override
    public ProductDto getProductById(Long id) {
        log.info("Récupération du produit avec id: {}", id);

        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        ProductDto productDto = productMapper.toDto(entity);

        if (entity.getUserId() != null) {
            try {
                log.info("Appel Feign au user-service pour userId: {}", entity.getUserId());
                UserDto userDto = userServiceClient.getUserById(entity.getUserId());
                productDto.setUser(userDto);
                log.info("Informations utilisateur récupérées: {}", userDto);
            } catch (Exception e) {
                log.error("Erreur lors de l'appel au user-service: {}", e.getMessage());
            }
        }

        return productDto;
    }

    @Override
    public List<ProductDto> getAllProducts() {
        log.info("Récupération de tous les produits");
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProduct(Long id) {
        log.info("Suppression du produit avec id: {}", id);
        productRepository.deleteById(id);
    }
}
