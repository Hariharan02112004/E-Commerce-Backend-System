package com.Project.E_Commerce.Service;

import com.Project.E_Commerce.Model.Products;
import com.Project.E_Commerce.Repository.RepositoryEcommerce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ServiceEcommerce {
    @Autowired
    private RepositoryEcommerce repoEcommerce;

    public List<Products> getAll(){
        return repoEcommerce.findAll();
    }

    public Products getOneById(int id) {
        return repoEcommerce.findById(id).orElse(new Products(-1));
    }


    public Products add(Products product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());
        return repoEcommerce.save(product);
    }

    public boolean deleteMethod(int id) {
        if(repoEcommerce.existsById(id)){
            repoEcommerce.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
    public List<Products> searchByKeyword(String keyword){
        return repoEcommerce.searchByKeyword(keyword);
    }
}
