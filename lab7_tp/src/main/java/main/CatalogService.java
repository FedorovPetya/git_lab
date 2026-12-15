package main;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
@Service
public class CatalogService {

    private final CategoryRepository categories;
    private final ProductRepository products;
    public CatalogService(CategoryRepository categories, ProductRepository products) {
        this.categories = categories;
        this.products = products;
    }

    @Transactional
    public Category createCategory(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название категории не может быть пустое");
        }
        return categories.save(new Category(name));
    }

    @Transactional
    public Product createProduct(String name, BigDecimal price, Long categoryId) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустое");
        }
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательная");
        }
        Category category = getCategory(categoryId);
        return products.save(new Product(name, price, category));
    }

    @Transactional(readOnly = true)
    public List<Product> getProductsByCategory(Long categoryId) {
        getCategory(categoryId);
        return products.findByCategoryId(categoryId);
    }
    @Transactional
    public Product moveProduct(Long productId, Long newCategoryId) {
        Product product = products.findById(productId)
                .orElseThrow(() -> new NoSuchElementException("Продукт не найден: " + productId));
        Category newCategory = getCategory(newCategoryId);
        product.setCategory(newCategory);
        return products.save(product);
    }

    @Transactional
    public void deleteCategory(Long categoryId) {
        categories.delete(getCategory(categoryId));
    }

    private Category getCategory(Long id) {
        return categories.findById(id).orElseThrow(() -> new NoSuchElementException("Категория не найдена - " + id));
    }
}
