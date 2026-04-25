package storeapp.repository;

import storeapp.domain.Customer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class CustomerRepository {

    private List<Customer> customers = new ArrayList<>(Arrays.asList(
            new Customer(1, "John", "Doe", "jd@mail.com", "1234567890", true, 1000000.00, "NUEVO"),
            new Customer(2, "Jane", "Smith", "js@mail.com", "1234567890", true, 2000000.00, "ANTIGUO")
    ));


    public Customer saveCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Cliente guardado exitosamente: " + customer.getName());
        return customer;
    }


    public List<Customer> findAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            customers.forEach(c -> System.out.println(
                "ID: " + c.getId() + " | Nombre: " + c.getName() + " " + c.getLastName()
                + " | Email: " + c.getEmail() + " | Estado: " + (c.isStatus() ? "Activo" : "Inactivo")
                + " | Cupo: " + c.getQuote() + " | Tipo: " + c.getCustomerType()
            ));
        }
        return customers;
    }


    public Optional<Customer> findCustomerById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return Optional.of(customer);
            }
        }
        System.out.println("Cliente con id " + id + " no encontrado.");
        return Optional.empty();
    }


    public Optional<Customer> findCustomerByEmail(String email) {
        for (Customer customer : customers) {
            if (customer.getEmail() != null && customer.getEmail().equalsIgnoreCase(email)) {
                return Optional.of(customer);
            }
        }
        System.out.println("Cliente con email " + email + " no encontrado.");
        return Optional.empty();
    }


    public Optional<Customer> updateCustomer(Customer updatedCustomer) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == updatedCustomer.getId()) {
                customers.set(i, updatedCustomer);
                System.out.println("Cliente actualizado exitosamente.");
                return Optional.of(updatedCustomer);
            }
        }
        System.out.println("No se encontró el cliente con id " + updatedCustomer.getId() + " para actualizar.");
        return Optional.empty();
    }


    public boolean deleteCustomer(int id) {
        boolean removed = customers.removeIf(c -> c.getId() == id);
        if (removed) {
            System.out.println("Cliente con id " + id + " eliminado exitosamente.");
        } else {
            System.out.println("No se encontró el cliente con id " + id + " para eliminar.");
        }
        return removed;
    }
}
