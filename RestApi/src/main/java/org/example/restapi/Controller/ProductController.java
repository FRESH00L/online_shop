package org.example.restapi.Controller;

import org.example.restapi.Model.Product;
import org.example.restapi.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductRepository repository;

    @GetMapping
    public List<Product> getAll(){
        return repository.findAll();
    }

    @PostMapping
    public Product craete(@RequestBody Product product){
        return repository.save(product);
    }

    @GetMapping("/{id}")
    public Product getOne(@PathVariable Long id){
        return repository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return repository.save(product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        repository.deleteById(id);
        }

}
