package com.pearl.hein.springproj2.repositories;

import com.pearl.hein.springproj2.models.Customer;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {

    @Modifying
    @Transactional
    @Query("delete from Customer c where c.id=:id")
    int deleteCustomerById(@Param("id")Long id);
}
