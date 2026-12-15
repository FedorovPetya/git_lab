package main;

import org.springframework.data.jpa.repository.JpaRepository;
//Реализует SQL запросы
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
