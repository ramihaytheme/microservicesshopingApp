package tp.upf.microservices.produitservice.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import tp.upf.microservices.produitservice.model.Product;

public interface ProductRepository extends MongoRepository<Product, String> {


}
