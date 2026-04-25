package storeapp.services;

import storeapp.domain.Customer;

import java.util.List;
import java.util.Optional;

public interface CustumerService {

    Customer createCustomer(Customer customer);
    Optional<Customer> getCustomerById(int id);
    Optional<Customer> getCustomerByEmail(String email);
    Customer updateCustomer(Customer customer);
    boolean deleteCustomer(int id);
}
