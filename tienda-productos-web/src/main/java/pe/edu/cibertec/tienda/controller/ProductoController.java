package pe.edu.cibertec.tienda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import pe.edu.cibertec.tienda.model.Producto;
import pe.edu.cibertec.tienda.repository.ProductoRepository;

@Controller
public class ProductoController {

    @Autowired
    private ProductoRepository repository;

    @GetMapping("/")
    public String inicio() {
        return "redirect:/productos";
    }

    @GetMapping("/productos")
    public String listar(Model model) {
        model.addAttribute("productos", repository.findAll());
        return "productos";
    }

    @GetMapping("/productos/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "registro";
    }

    @PostMapping("/productos/guardar")
    public String guardar(@ModelAttribute Producto producto) {
        repository.save(producto);
        return "redirect:/productos";
    }
}
