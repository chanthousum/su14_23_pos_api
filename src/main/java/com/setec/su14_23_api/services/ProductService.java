package com.setec.su14_23_api.services;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.setec.su14_23_api.configurations.FileUploadUtil;
import com.setec.su14_23_api.models.Category;
import com.setec.su14_23_api.models.Product;
import com.setec.su14_23_api.repositorys.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductService {
    @Value("${file.upload-dir}")
    private String folderUploads;
    @Autowired
    final private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        super();
        this.productRepository = productRepository;
    }

    @Async
    public List<Product> getAllProducts() {
        var products = this.productRepository.findAll();
        return products;
    }

    @Transactional
    @Async
    public void createProduct(String name, long barcode, double sellPrice, int unitInStock, int categoryId,
            MultipartFile file) throws IOException {
        Product product = new Product();
        product.setProductName(name);
        product.setBarcode(barcode);
        product.setSellPrice(sellPrice);
        product.setUnitInStock(unitInStock);
        Category category = new Category();
        category.setId(categoryId);
        product.setCategory(category);
        if (file != null && !file.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            FileUploadUtil.saveFile(folderUploads, fileName, file);
            product.setPhoto(fileName);
        } else {
            product.setPhoto("");
        }
        this.productRepository.save(product);

    }

}
