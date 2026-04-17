package com.Project.E_Commerce.Controller;

import com.Project.E_Commerce.Model.Products;
import com.Project.E_Commerce.Service.ServiceEcommerce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class controllerEcommerce {
    @Autowired
    private ServiceEcommerce serviceEcommerce;

    @GetMapping("/products")
    public ResponseEntity<List<Products>> products(){
        return new ResponseEntity<>(serviceEcommerce.getAll(),HttpStatus.OK);
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Products> product(@PathVariable int id){
        Products product1=serviceEcommerce.getOneById(id);
        if(product1.getId()!=-1){
            return new ResponseEntity<>(product1,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable int id){
        Products product1=serviceEcommerce.getOneById(id);
        if(product1.getId()!=-1){
            return new ResponseEntity<>(product1.getImageData(),HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/add_product")
    public ResponseEntity<?> addProduct(@RequestPart Products product,@RequestPart MultipartFile image){
        Products SaveProduct = null;
        try {
            SaveProduct = serviceEcommerce.add(product,image);
            return  new ResponseEntity<>(SaveProduct,HttpStatus.CREATED);
        } catch (IOException e) {
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Products product, @RequestPart MultipartFile image){
        Products UpdateProduct = null;
        try{
           UpdateProduct= serviceEcommerce.add(product,image);
            return  new ResponseEntity<>("Updated Product details",HttpStatus.ACCEPTED);
        } catch (IOException e) {
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        if(serviceEcommerce.deleteMethod(id)){
            return  new ResponseEntity<>("Deleted Product details",HttpStatus.ACCEPTED);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Products>> searchProducts(@RequestParam String keyword){
            List<Products> ls = serviceEcommerce.searchByKeyword(keyword);
            System.out.println("You searched "+keyword);
            return new ResponseEntity<>(ls,HttpStatus.OK);
    }
}
