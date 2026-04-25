package storeapp.services;

import storeapp.domain.Customer;

import java.util.List;

public interface CustumerAdminService {

    List<Customer> getAllCustomers();
    boolean deleteCustomer(int id);
}
