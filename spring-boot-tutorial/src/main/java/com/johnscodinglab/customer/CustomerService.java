package com.johnscodinglab.customer;

import com.johnscodinglab.exception.DuplicateResourceException;
import com.johnscodinglab.exception.ResourceNotFound;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerDao customerDao;

    public CustomerService(@Qualifier("jpa") CustomerDao customerDao) {
        this.customerDao = customerDao;
    }

    public List<Customer> getAllCustomers() {
        return customerDao.selectAllCustomers();
    }

    public Customer getCustomer(Integer id) {
        return customerDao.selectCustomerById(id)
                .orElseThrow(() -> new ResourceNotFound(
                        "customer with id [%s] not found".formatted(id)
                ));
    }

    public void addCustomer(CustomerRegistrationRequest customerRegistrationRequest) {
//        check if email exist
        String email = customerRegistrationRequest.email();
        if (customerDao.existsCustomerWithEmail(customerRegistrationRequest.email())) {
            throw new DuplicateResourceException("Customer with email [%s] already exists".formatted(email));
        }
//        Add
        Customer customer = new Customer(
                customerRegistrationRequest.name(),
                customerRegistrationRequest.age(),
                customerRegistrationRequest.email()
        );
        customerDao.insertCustomer(
                customer
        );
    }

    public void deleteCustomer(Integer id) {
//        Check if customer exist
        if (customerDao.selectCustomerById(id).isEmpty()) {
            throw new ResourceNotFound("customer with id [%s] not found".formatted(id));
        }
        customerDao.deleteCustomerById(id);
    }
}
