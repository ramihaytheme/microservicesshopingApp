package tp.upf.microservices.produitservice.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tp.upf.microservices.produitservice.dto.ProductRequest;
import tp.upf.microservices.produitservice.dto.ProductResponse;
import tp.upf.microservices.produitservice.model.Product;
import tp.upf.microservices.produitservice.repo.ProductRepository;
import lombok.extern.slf4j.Slf4j;



import java.util.List;

@Slf4j

@Service
@RequiredArgsConstructor
public class ProductServices {

    private final ProductRepository productRepository;

    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = Product.builder()
                .name(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price())
                .build();
        productRepository.save(product);
        log.info("Product created successfully");
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice());


    }


    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(product -> new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice()))
                .toList();


    }

    public ProductResponse UpdateProduct(String id, ProductRequest productRequest) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id : " + id));

        product.setName(productRequest.name());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());

        productRepository.save(product);

        log.info("Product updated successfully with id {}", id);

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice()
        );


    }

    public void deleteProduct(String id) {

        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id : " + id);
        }

        productRepository.deleteById(id);
        log.info("Product deleted successfully with id {}", id);
    }


}


