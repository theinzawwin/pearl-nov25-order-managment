package com.pearl.hein.springproj2.services;

import com.pearl.hein.springproj2.dto.input.CustomerCreateInput;
import com.pearl.hein.springproj2.dto.input.CustomerUpdateInput;
import com.pearl.hein.springproj2.dto.response.CustomerResponse;
import com.pearl.hein.springproj2.exceptions.NoRecordFoundException;
import com.pearl.hein.springproj2.models.Customer;
import com.pearl.hein.springproj2.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    public Long saveCustomer(CustomerCreateInput customerInput){
        Customer customer = new Customer();
        customer.setName(customerInput.name());
        customer.setPhone(customerInput.phone());
        customer.setStatus(customerInput.status());
        Customer newCustomer = customerRepository.save(customer);
        return newCustomer.getId();
    }

    public boolean updateCustomer(Long id,CustomerUpdateInput customerUpdate) throws NoRecordFoundException {
        Customer customer = customerRepository.findById(id).orElseThrow(()-> new NoRecordFoundException("No Customer for this Id="+id));
        customer.setName(customerUpdate.name());
        customer.setPhone(customerUpdate.phone());
        customer.setStatus(customerUpdate.status());
        customerRepository.save(customer);
        return true;
    }

    public boolean deleteCustomerById(Long id){
        int count = customerRepository.deleteCustomerById(id);
        return count>0;
    }

    public List<CustomerResponse> getAllCustomer(){
        List<Customer> customerList = customerRepository.findAll();
        return customerList.stream().map(this::toCustomerResponse).toList();
    }

    private CustomerResponse toCustomerResponse(Customer c){
       return new CustomerResponse(c.getId(),c.getName(),c.getPhone(),c.isStatus());
    }
}
