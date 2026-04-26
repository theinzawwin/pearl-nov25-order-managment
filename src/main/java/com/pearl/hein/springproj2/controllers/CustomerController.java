package com.pearl.hein.springproj2.controllers;

import com.pearl.hein.springproj2.dto.input.CustomerCreateInput;
import com.pearl.hein.springproj2.dto.input.CustomerUpdateInput;
import com.pearl.hein.springproj2.dto.response.CustomerResponse;
import com.pearl.hein.springproj2.exceptions.NoRecordFoundException;
import com.pearl.hein.springproj2.services.CustomerService;
import org.hibernate.sql.model.internal.TableUpdateCustomSql;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    @PostMapping("/save")
    public ResponseEntity<Long> saveCustomer(@RequestBody CustomerCreateInput customerInput){
        return ResponseEntity.ok(customerService.saveCustomer(customerInput));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Boolean> updateCustomer(@PathVariable Long id,@RequestBody CustomerUpdateInput customerUpdateInput) throws NoRecordFoundException {
        return ResponseEntity.ok(customerService.updateCustomer(id,customerUpdateInput));
    }
    @GetMapping("/list")
    public ResponseEntity<List<CustomerResponse>> getAllCustomerList(){
        return ResponseEntity.ok(customerService.getAllCustomer());
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deleteCustomerById(@PathVariable  Long id){
        return ResponseEntity.ok(customerService.deleteCustomerById(id));
    }


}
