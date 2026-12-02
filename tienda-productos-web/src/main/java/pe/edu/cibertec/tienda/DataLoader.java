package pe.edu.cibertec.tienda;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pe.edu.cibertec.tienda.model.Producto;
import pe.edu.cibertec.tienda.repository.ProductoRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductoRepository repository;

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Producto("Teclado mecanico", 150.0, 20));
            repository.save(new Producto("Mouse inalambrico", 60.0, 35));
            repository.save(new Producto("Monitor 24 pulgadas", 520.0, 10));
        }
    }
}
