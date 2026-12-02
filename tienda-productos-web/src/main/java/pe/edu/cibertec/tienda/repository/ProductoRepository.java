package pe.edu.cibertec.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.cibertec.tienda.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
