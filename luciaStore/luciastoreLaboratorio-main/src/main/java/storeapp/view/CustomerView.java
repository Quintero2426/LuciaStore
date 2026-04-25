package storeapp.view;

import storeapp.domain.Customer;
import storeapp.services.CustumerService;

import java.util.Scanner;

public class CustomerView {

    private final CustumerService customerService;
    private final Customer customer;
    private final Scanner sc = new Scanner(System.in);

    public CustomerView(CustumerService customerService, Customer customer) {
        this.customerService = customerService;
        this.customer = customer;
    }

    // CREATE
    public void createCustomer() {
        Customer created = customerService.createCustomer(customer);
        System.out.println("\nCliente registrado exitosamente:");
        System.out.println(created);
    }

    // READ BY ID
    public void getCustumerById(int id) {
        System.out.println("\nBuscando cliente con id: " + id);
        customerService.getCustomerById(id)
                .ifPresentOrElse(
                        c -> System.out.println(c),
                        () -> System.out.println("No se encontró ningún cliente con id: " + id)
                );
    }

    // READ BY EMAIL
    public void getCustomerByEmail() {
        System.out.println("Ingrese el email del cliente a buscar:");
        String email = sc.nextLine();
        customerService.getCustomerByEmail(email)
                .ifPresentOrElse(
                        c -> System.out.println(c),
                        () -> System.out.println("No se encontró ningún cliente con email: " + email)
                );
    }

    // UPDATE
    public void updateCustomer() {
        System.out.println("Ingrese el id del cliente a actualizar:");
        int id = sc.nextInt();
        sc.nextLine();

        customerService.getCustomerById(id).ifPresentOrElse(existing -> {
            System.out.println("Cliente encontrado. Ingrese los nuevos datos (Enter para mantener el valor actual):");

            System.out.println("Nombre actual [" + existing.getName() + "] - Nuevo nombre:");
            String name = sc.nextLine();
            if (!name.isBlank()) existing.setName(name);

            System.out.println("Apellido actual [" + existing.getLastName() + "] - Nuevo apellido:");
            String lastName = sc.nextLine();
            if (!lastName.isBlank()) existing.setLastName(lastName);

            System.out.println("Email actual [" + existing.getEmail() + "] - Nuevo email:");
            String email = sc.nextLine();
            if (!email.isBlank()) existing.setEmail(email);

            System.out.println("Estado actual [" + existing.isStatus() + "] - Nuevo estado (true/false):");
            String statusStr = sc.nextLine();
            if (!statusStr.isBlank()) existing.setStatus(Boolean.parseBoolean(statusStr));

            System.out.println("Cupo actual [" + existing.getQuote() + "] - Nuevo cupo:");
            String quoteStr = sc.nextLine();
            if (!quoteStr.isBlank()) {
                try { existing.setQuote(Double.parseDouble(quoteStr)); }
                catch (NumberFormatException e) { System.out.println("Cupo inválido, se mantiene el valor actual."); }
            }

            System.out.println("Tipo actual [" + existing.getCustomerType() + "] - Nuevo tipo:");
            String type = sc.nextLine();
            if (!type.isBlank()) existing.setCustomerType(type);

            Customer updated = customerService.updateCustomer(existing);
            System.out.println("\nCliente actualizado:");
            System.out.println(updated);

        }, () -> System.out.println("No se encontró ningún cliente con id: " + id));
    }

    // DELETE
    public void deleteCustomer() {
        System.out.println("Ingrese el id del cliente a eliminar:");
        int id = sc.nextInt();
        sc.nextLine();
        customerService.deleteCustomer(id);
    }
}
