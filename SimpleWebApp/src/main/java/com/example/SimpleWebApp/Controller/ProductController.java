package com.example.SimpleWebApp.Controller;

import com.example.SimpleWebApp.Model.Product;
import com.example.SimpleWebApp.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    //@Autowired
    ProductService service;

    public ProductController(ProductService service)
    {
        this.service=service;
    }


    //@RequestMapping("/products")
    @GetMapping("/products")
    public List<Product> getProducts()
    {
        return service.getproducts();
    }
    //@RequestMapping("/products/{ProdId}")
    @GetMapping("/products/{ProdId}")
    public Product getProductById(@PathVariable int ProdId)
    {
        return service.getProductById(ProdId);
    }
    @PostMapping("/products")
    public void addProduct(@RequestBody Product prod)
    {
         service.addProduct(prod);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product prod)
    {
        service.updateProduct(prod);
    }
    @DeleteMapping("/products/{ProdId}")
    public void deleteProduct(@PathVariable int ProdId) {
        service.deleteProduct(ProdId);
    }
}
