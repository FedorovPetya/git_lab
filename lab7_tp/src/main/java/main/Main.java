package main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;

@SpringBootApplication
public class Main implements CommandLineRunner {

    private final CatalogService service;

    public Main(CatalogService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
    @Override
    public void run(String... args) {
        System.out.println(" Создание - категории и продукты ");
        Category electronics = service.createCategory("Электроника");
        Category books = service.createCategory("Книги");
        System.out.println(electronics);
        System.out.println(books);

        Product phone = service.createProduct("Телефон", new BigDecimal("99999.99"), electronics.getId());
        service.createProduct("Наушники", new BigDecimal("9999.99"), electronics.getId());
        service.createProduct("Роман", new BigDecimal("999.99"), books.getId());
        System.out.println();
        System.out.println(" Чтение - продукты по категориям ");
        printProductsByCategory(electronics);
        printProductsByCategory(books);

        System.out.println();
        System.out.println(" Перенос продукта в другую категорию ");
        Product moved = service.moveProduct(phone.getId(), books.getId());
        System.out.println("После переноса: " + moved);
        System.out.println();
        System.out.println(" Удаление категории вместе с продуктами ");
        service.deleteCategory(books.getId());
    }

    private void printProductsByCategory(Category category) {
        System.out.println("Продукты категории «" + category.getName() + "»:");
        for (Product product : service.getProductsByCategory(category.getId())) {
            System.out.println("  " + product);
        }
    }
}
