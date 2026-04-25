package storeapp.services;

import storeapp.domain.Customer;
import storeapp.repository.CustomerRepository;
import storeapp.utils.CustomerFormValidation;

import java.util.Optional;
import java.util.Scanner;

public class CustumerServiceImpl implements CustumerService {

    Scanner sc = new Scanner(System.in);

    private final CustomerRepository customerRepository;

    public CustumerServiceImpl(Customer customer, CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer createCustomer(Customer customer) {

        customer.setId(CustomerFormValidation.validateInt("Ingrese el id del cliente:"));

        System.out.println("Ingrese el nombre del cliente:");
        customer.setName(sc.nextLine());

        System.out.println("Ingrese el apellido:");
        customer.setLastName(sc.nextLine());

        System.out.println("Ingrese el email:");
        customer.setEmail(sc.nextLine());

        System.out.println("Ingrese el password:");
        customer.setPassword(sc.nextLine());

        customer.setStatus(CustomerFormValidation.validateBoolean("Estado del cliente (true=Activo / false=Inactivo):"));

        customer.setQuote(CustomerFormValidation.validateDouble("Cupo del cliente:"));

        System.out.println("Tipo de cliente:");
        customer.setCustomerType(sc.nextLine());

        return customerRepository.saveCustomer(customer);
    }

    @Override
    public Optional<Customer> getCustomerById(int id) {
        return customerRepository.findCustomerById(id);
    }

    @Override
    public Optional<Customer> getCustomerByEmail(String email) {
        return customerRepository.findCustomerByEmail(email);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        return customerRepository.updateCustomer(customer).orElse(null);
    }

    @Override
    public boolean deleteCustomer(int id) {
        return customerRepository.deleteCustomer(id);
    }
}
