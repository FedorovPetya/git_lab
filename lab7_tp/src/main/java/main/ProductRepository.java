package main;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//Репозиторий продуктов.
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryId(Long categoryId);
}
