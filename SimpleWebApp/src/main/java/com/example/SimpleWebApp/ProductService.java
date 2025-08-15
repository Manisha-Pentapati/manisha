package com.example.SimpleWebApp;

import com.example.SimpleWebApp.Model.Product;
import com.example.SimpleWebApp.repository.ProductRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    //@Autowired
    ProductRepo repo;

    public ProductService(ProductRepo repo)
    {
        this.repo=repo;
    }

   // List<Product> products= new ArrayList<>(Arrays.asList(new Product(101,"Samsung",50000),new Product(102,"Iqoo",60000),new Product(103,"Vivo",30000)));
   public List<Product> getproducts()
   {
       return repo.findAll();
               //products;
   }

    public Product getProductById(int ProdId) {
        return repo.findById(ProdId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + ProdId));

        //products.stream().filter(p->p.getProdId()==ProdId).findFirst().get();
    }

    public void addProduct(Product prod)
    {
        repo.save(prod);
        //products.add(prod);
    }

    public void updateProduct(Product prod) {
       repo.save(prod);
//       int index=0;
//       for(int i=0;i<products.size();i++)
//           if(products.get(i).getProdId()==prod.getProdId())
//               index=i;
//       products.set(index,prod);
    }

    public void deleteProduct(int ProdId) {
       repo.deleteById(ProdId);
//        int index=0;
//        for(int i=0;i<products.size();i++)
//            if(products.get(i).getProdId()==ProdId)
//                index=i;
//       products.remove(index);
    }
}


