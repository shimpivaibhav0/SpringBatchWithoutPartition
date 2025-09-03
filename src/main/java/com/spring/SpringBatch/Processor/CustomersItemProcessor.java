package com.spring.SpringBatch.Processor;

import com.spring.SpringBatch.Entity.Customer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component("customersItemProcessorObj")
@Slf4j
public class CustomersItemProcessor implements ItemProcessor<Customer, Customer> {

    @Override
    public Customer process(Customer customer) throws Exception {
        log.info("Inside Item processor");
        Customer cus = new Customer();
        cus.setId(customer.getId());
        cus.setSalary(customer.getSalary().toUpperCase());
        cus.setContact(customer.getContact().toUpperCase());
        cus.setGender(customer.getGender().toUpperCase());
        cus.setFirstName(customer.getFirstName().toUpperCase());
        cus.setLastName(customer.getLastName().toUpperCase());
        return cus;
    }
}
