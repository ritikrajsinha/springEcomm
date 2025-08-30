package com.ritik.SpringEcom.service;

import com.ritik.SpringEcom.Repository.ProductRepo;
import com.ritik.SpringEcom.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;


@Service
public class ProductService {


  @Autowired
    private ProductRepo productRepo;

    public  Product getProductById(int pid) {
        return productRepo.findById(pid).orElse(new Product());
    }

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public Product addProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());

        return productRepo.save(product);
    }

    public void deleteProductById(int pid) {
        productRepo.deleteById(pid);
    }

    public Product updateProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());

        return productRepo.save(product);
    }

    public List<Product> searchProducts(String keyword) {

            return productRepo.searchProducts(keyword);
        }
    }

