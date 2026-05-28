package com.qlsp.service;

import com.qlsp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();
    private Long nextId = 6L;

    public ProductService() {
        products.add(new Product(1L, "Laptop Dell", 12, 15000000));
        products.add(new Product(2L, "Chuot Logitech", 30, 350000));
        products.add(new Product(3L, "Ban phim co", 20, 850000));
        products.add(new Product(4L, "Man hinh Samsung", 8, 4200000));
        products.add(new Product(5L, "Tai nghe Sony", 15, 1200000));
    }

    public List<Product> findAll() {
        return new ArrayList<>(products);
    }
    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    public void add(Product product) {
        product.setId(nextId++);
        products.add(product);
    }

    public boolean update(Product updatedProduct) {
        Optional<Product> optionalProduct = findById(updatedProduct.getId());
        if (optionalProduct.isEmpty()) {
            return false;
        }
        Product product = optionalProduct.get();
        product.setName(updatedProduct.getName());
        product.setQuantity(updatedProduct.getQuantity());
        product.setPrice(updatedProduct.getPrice());
        return true;
    }
    public boolean delete(Long id) {
        return products.removeIf(product -> product.getId().equals(id));
    }
    public List<Product> sortByQuantity(String direction) {
        List<Product> result = findAll();
        result.sort(Comparator.comparingInt(Product::getQuantity));

        if ("desc".equalsIgnoreCase(direction)) {
            result.sort(Comparator.comparingInt(Product::getQuantity).reversed());
        }

        return result;
    }

    public List<Product> searchByNameAndSortByPrice(String keyword, String direction) {
        String searchKeyword = keyword == null ? "" : keyword.toLowerCase();

        List<Product> result = products.stream()
                .filter(product -> product.getName().toLowerCase().contains(searchKeyword))
                .toList();

        result = new ArrayList<>(result);

        if ("asc".equalsIgnoreCase(direction)) {
            result.sort(Comparator.comparingDouble(Product::getPrice));
        } else if ("desc".equalsIgnoreCase(direction)) {
            result.sort(Comparator.comparingDouble(Product::getPrice).reversed());
        }

        return result;
    }
}