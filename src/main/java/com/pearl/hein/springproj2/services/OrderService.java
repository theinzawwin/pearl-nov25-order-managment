package com.pearl.hein.springproj2.services;

import com.pearl.hein.springproj2.dto.input.OrderCreateInput;
import com.pearl.hein.springproj2.exceptions.NoRecordFoundException;
import com.pearl.hein.springproj2.models.Customer;
import com.pearl.hein.springproj2.models.Order;
import com.pearl.hein.springproj2.repositories.CustomerRepository;
import com.pearl.hein.springproj2.repositories.OrderRepository;
import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private OrderRepository orderRepository;

    public Long createOrder(OrderCreateInput orderInput) throws NoRecordFoundException {
        Customer customer = customerRepository.findById(orderInput.customerId()).orElseThrow(()-> new NoRecordFoundException("No Customer for this customerId="+orderInput.customerId()));
        Order order = new Order();
        order.setOrderDate(orderInput.orderDate());
        order.setAmount(orderInput.amount());
        order.setOrderStatus(orderInput.orderStatus());
        order.setCustomer(customer);
        Order newOrder = orderRepository.save(order);

        return newOrder.getId();
    }
}
