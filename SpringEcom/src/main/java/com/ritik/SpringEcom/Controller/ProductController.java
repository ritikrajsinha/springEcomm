package com.ritik.SpringEcom.Controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.ritik.SpringEcom.model.Product;
import com.ritik.SpringEcom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService productService;


    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts()
    {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/products/{pid}")
    public ResponseEntity<Product> getProductById(@PathVariable int pid)
    {
        return new ResponseEntity<>(productService.getProductById(pid),HttpStatus.OK);
    }

    @PostMapping("/products")
    public ResponseEntity<?> addProduct(
            @RequestPart("product") Product product,
            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) {

        try {
            // Directly pass product and image to service
            Product savedProduct = productService.addProduct(product, imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

//    @PostMapping("/product")
//    public ResponseEntity<?> addProduct(
//            @RequestPart("product") String productString, // Receive as JSON string
//            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) {
//
//        try {
//            // Convert JSON string to Product object
//            ObjectMapper mapper = new ObjectMapper();
//            Product product = mapper.readValue(productString, Product.class);
//
//            // Pass to service
//            Product savedProduct = productService.addProduct(product, imageFile);
//
//            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
//        } catch (Exception e) {
//            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }


    @DeleteMapping("/products/{pid}")
    public ResponseEntity<?> deleteProductById(@PathVariable int pid) {
        productService.deleteProductById(pid);
        return new ResponseEntity<>("Product deleted successfully", HttpStatus.OK);
    }
    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getProductByImage(@PathVariable int id) {
        Product product=productService.getProductById(id);
        return new ResponseEntity<>(product.getImageData(), HttpStatus.OK);
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id,
            @RequestPart("product") Product product,
            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) {

        try {
            // Directly pass product and image to service
            Product products=productService.getProductById(id);
            Product savedProduct = productService.updateProduct(products, imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/product/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        List<Product> products = productService.searchProducts(keyword);
        System.out.println("searching with :" + keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}

















