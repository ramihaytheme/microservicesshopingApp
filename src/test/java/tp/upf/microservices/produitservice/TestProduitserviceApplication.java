package tp.upf.microservices.produitservice;

import org.springframework.boot.SpringApplication;

public class TestProduitserviceApplication {

    public static void main(String[] args) {
        SpringApplication.from(ProduitserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
