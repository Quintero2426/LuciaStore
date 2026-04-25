package storeapp.repository;

import storeapp.domain.Admin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class AdminRepository {

    private List<Admin> admins = new ArrayList<>(Arrays.asList(
            new Admin(1, "Carlos", "Perez", "cperez@store.com", "admin123", true, "SUPERADMIN", "ALL"),
            new Admin(2, "Maria", "Lopez", "mlopez@store.com", "admin456", true, "ADMIN", "READ,WRITE")
    ));

    // CREATE
    public Admin saveAdmin(Admin admin) {
        admins.add(admin);
        System.out.println("Administrador guardado exitosamente: " + admin.getName());
        return admin;
    }

    // READ ALL
    public List<Admin> findAllAdmins() {
        if (admins.isEmpty()) {
            System.out.println("No hay administradores registrados.");
        } else {
            admins.forEach(a -> System.out.println(
                "ID: " + a.getId() + " | Nombre: " + a.getName() + " " + a.getLastName()
                + " | Email: " + a.getEmail() + " | Rol: " + a.getRol()
                + " | Permisos: " + a.getPermissions() + " | Estado: " + (a.isStatus() ? "Activo" : "Inactivo")
            ));
        }
        return admins;
    }

    // READ BY ID
    public Optional<Admin> findAdminById(int id) {
        for (Admin admin : admins) {
            if (admin.getId() == id) {
                return Optional.of(admin);
            }
        }
        System.out.println("Administrador con id " + id + " no encontrado.");
        return Optional.empty();
    }

    // READ BY EMAIL
    public Optional<Admin> findAdminByEmail(String email) {
        for (Admin admin : admins) {
            if (admin.getEmail() != null && admin.getEmail().equalsIgnoreCase(email)) {
                return Optional.of(admin);
            }
        }
        System.out.println("Administrador con email " + email + " no encontrado.");
        return Optional.empty();
    }

    // UPDATE
    public Optional<Admin> updateAdmin(Admin updatedAdmin) {
        for (int i = 0; i < admins.size(); i++) {
            if (admins.get(i).getId() == updatedAdmin.getId()) {
                admins.set(i, updatedAdmin);
                System.out.println("Administrador actualizado exitosamente.");
                return Optional.of(updatedAdmin);
            }
        }
        System.out.println("No se encontró el administrador con id " + updatedAdmin.getId() + " para actualizar.");
        return Optional.empty();
    }

    // DELETE
    public boolean deleteAdmin(int id) {
        boolean removed = admins.removeIf(a -> a.getId() == id);
        if (removed) {
            System.out.println("Administrador con id " + id + " eliminado exitosamente.");
        } else {
            System.out.println("No se encontró el administrador con id " + id + " para eliminar.");
        }
        return removed;
    }
}
