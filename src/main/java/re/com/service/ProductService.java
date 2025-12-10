package re.com.service;

import org.springframework.stereotype.Service;
import re.com.model.Product;
import re.com.model.Product;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>(
            List.of(
                    new Product(1L, "Quần 3 lỗ", 150000, 38, 2L),
                    new Product(2L, "Áo Trắng", 75000, 84, 2L)
            )
    );

    public List<Product> findAll() {
        return products;
    }

    public Product findById(Long id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    public Product save(Product p) {
        p.setId(products.size() + 1L);
        products.add(p);
        return p;
    }

    public Product update(Long id, Product p) {
        Product old = findById(id);
        if (old != null) {
            old.setProductName(p.getProductName());
            old.setPrice(p.getPrice());
            old.setStock(p.getStock());
            old.setCategoryId(p.getCategoryId());
        }
        return old;
    }

    public void delete(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }
}
