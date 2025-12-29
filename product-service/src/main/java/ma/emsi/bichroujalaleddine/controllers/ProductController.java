package ma.emsi.bichroujalaleddine.controllers;

import lombok.extern.slf4j.Slf4j;
import ma.emsi.bichroujalaleddine.dtos.ProductDto;
import ma.emsi.bichroujalaleddine.events.ProductEvent;
import ma.emsi.bichroujalaleddine.services.IProductService;
import ma.emsi.bichroujalaleddine.services.ProductProducer;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@Slf4j
public class ProductController {

    private final ProductProducer producer;

    public ProductController(ProductProducer producer) {
        this.producer = producer;
    }
    @PostMapping
    public String createProduct(@RequestBody ProductEvent product)
    {
        producer.send(product);
        return "Product created and event sent!";
    }
    @GetMapping
    public String getProduct(@RequestBody ProductEvent product) {
        return "test get Product";
    }


    /*private final IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductDto> getAllProducts() {
        log.info("=== GET /products appelé ===");
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id) {
        log.info("=== GET /products/{} appelé ===", id);
        return productService.getProductById(id);
    }

    @PostMapping
    public ProductDto addProduct(@RequestBody ProductDto productDto) {
        log.info("=== POST /products appelé ===");
        return productService.addProduct(productDto);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        log.info("=== DELETE /products/{} appelé ===", id);
        productService.deleteProduct(id);
    }

    @PostMapping
    public String createProduct(@RequestBody ProductEvent product)
    {
        producer.send(product);
        return "Product created and event sent!";
    }*/
}
