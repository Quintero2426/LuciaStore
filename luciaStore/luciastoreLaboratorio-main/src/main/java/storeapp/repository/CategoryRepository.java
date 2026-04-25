package storeapp.repository;

import storeapp.domain.Category;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class CategoryRepository {

    private List<Category> categories = new ArrayList<>(Arrays.asList(
            new Category(1, "Electrónica", true),
            new Category(2, "Ropa y Accesorios", true),
            new Category(3, "Hogar y Jardín", true)
    ));

    // CREATE
    public Category saveCategory(Category category) {
        categories.add(category);
        System.out.println("Categoría guardada exitosamente: " + category.getDescription());
        return category;
    }

    // READ ALL
    public List<Category> findAllCategories() {
        if (categories.isEmpty()) {
            System.out.println("No hay categorías registradas.");
        } else {
            categories.forEach(c -> System.out.println(
                "ID: " + c.getIdCategory() + " | Descripción: " + c.getDescription()
                + " | Estado: " + (c.isState() ? "Activa" : "Inactiva")
            ));
        }
        return categories;
    }

    // READ BY ID
    public Optional<Category> findCategoryById(int id) {
        for (Category category : categories) {
            if (category.getIdCategory() == id) {
                return Optional.of(category);
            }
        }
        System.out.println("Categoría con id " + id + " no encontrada.");
        return Optional.empty();
    }

    // READ BY DESCRIPTION
    public Optional<Category> findCategoryByDescription(String description) {
        for (Category category : categories) {
            if (category.getDescription() != null && category.getDescription().equalsIgnoreCase(description)) {
                return Optional.of(category);
            }
        }
        System.out.println("Categoría con descripción '" + description + "' no encontrada.");
        return Optional.empty();
    }

    // UPDATE
    public Optional<Category> updateCategory(Category updatedCategory) {
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).getIdCategory() == updatedCategory.getIdCategory()) {
                categories.set(i, updatedCategory);
                System.out.println("Categoría actualizada exitosamente.");
                return Optional.of(updatedCategory);
            }
        }
        System.out.println("No se encontró la categoría con id " + updatedCategory.getIdCategory() + " para actualizar.");
        return Optional.empty();
    }

    // DELETE
    public boolean deleteCategory(int id) {
        boolean removed = categories.removeIf(c -> c.getIdCategory() == id);
        if (removed) {
            System.out.println("Categoría con id " + id + " eliminada exitosamente.");
        } else {
            System.out.println("No se encontró la categoría con id " + id + " para eliminar.");
        }
        return removed;
    }
}
