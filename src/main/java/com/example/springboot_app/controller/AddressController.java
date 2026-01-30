package com.example.springboot_app.controller;


import com.example.springboot_app.model.Address;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/address")
public class AddressController {

    @GetMapping("/{employeeId}")

    public Address getAddress(@PathVariable Long employeeId){
        Address address=new Address();
        address.setEmployeeId(employeeId);
        address.setCity("Varanasi");
        address.setState("UttarPradesh");
        return address;
    }

}
