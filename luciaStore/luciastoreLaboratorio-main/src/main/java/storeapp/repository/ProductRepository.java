package storeapp.repository;

import storeapp.domain.Category;
import storeapp.domain.Product;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductRepository {

    private List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(1, "Laptop HP 15\"", 2500000.00, 10, true, new Category(1, "Electrónica", true)),
            new Product(2, "Camiseta Polo", 45000.00, 50, true, new Category(2, "Ropa y Accesorios", true)),
            new Product(3, "Maceta Decorativa", 30000.00, 0, false, new Category(3, "Hogar y Jardín", true))
    ));

    // CREATE
    public Product saveProduct(Product product) {
        products.add(product);
        System.out.println("Producto guardado exitosamente: " + product.getDescription());
        return product;
    }

    // READ ALL
    public List<Product> findAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            products.forEach(p -> System.out.println(
                "ID: " + p.getIdProduct() + " | Descripción: " + p.getDescription()
                + " | Precio: $" + p.getPrice() + " | Stock: " + p.getStock()
                + " | Estado: " + (p.isState() ? "Disponible" : "No disponible")
                + " | Categoría: " + (p.getCategory() != null ? p.getCategory().getDescription() : "Sin categoría")
            ));
        }
        return products;
    }

    // READ BY ID
    public Optional<Product> findProductById(int id) {
        for (Product product : products) {
            if (product.getIdProduct() == id) {
                return Optional.of(product);
            }
        }
        System.out.println("Producto con id " + id + " no encontrado.");
        return Optional.empty();
    }

    // READ BY CATEGORY
    public List<Product> findProductsByCategory(int categoryId) {
        List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getCategory() != null && product.getCategory().getIdCategory() == categoryId) {
                result.add(product);
            }
        }
        if (result.isEmpty()) {
            System.out.println("No se encontraron productos para la categoría con id " + categoryId + ".");
        }
        return result;
    }

    // READ AVAILABLE (state = true)
    public List<Product> findAvailableProducts() {
        List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.isState()) {
                result.add(product);
            }
        }
        return result;
    }

    // UPDATE
    public Optional<Product> updateProduct(Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getIdProduct() == updatedProduct.getIdProduct()) {
                products.set(i, updatedProduct);
                System.out.println("Producto actualizado exitosamente.");
                return Optional.of(updatedProduct);
            }
        }
        System.out.println("No se encontró el producto con id " + updatedProduct.getIdProduct() + " para actualizar.");
        return Optional.empty();
    }

    // DELETE
    public boolean deleteProduct(int id) {
        boolean removed = products.removeIf(p -> p.getIdProduct() == id);
        if (removed) {
            System.out.println("Producto con id " + id + " eliminado exitosamente.");
        } else {
            System.out.println("No se encontró el producto con id " + id + " para eliminar.");
        }
        return removed;
    }
}
