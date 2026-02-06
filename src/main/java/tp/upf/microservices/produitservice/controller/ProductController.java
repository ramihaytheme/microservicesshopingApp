package tp.upf.microservices.produitservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tp.upf.microservices.produitservice.Service.ProductServices;
import tp.upf.microservices.produitservice.dto.ProductRequest;
import tp.upf.microservices.produitservice.dto.ProductResponse;
import tp.upf.microservices.produitservice.model.Product;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor

public class ProductController {
    private final ProductServices productService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@RequestBody ProductRequest productRequest ){
        return productService.createProduct(productRequest);

    }
    @GetMapping
    @ResponseStatus(HttpStatus.CREATED)
    public List<ProductResponse> getAllProduct(){
        return productService.getAllProducts();

    }
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse updateProduct(
            @PathVariable String id,
            @RequestBody ProductRequest productRequest){
        return productService.UpdateProduct(id, productRequest);

    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable String id){
        productService.deleteProduct(id);

    }



}
