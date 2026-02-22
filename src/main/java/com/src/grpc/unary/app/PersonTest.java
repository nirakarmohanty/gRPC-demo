package com.src.grpc.unary.app;


import com.src.grpc.unary.service.model.Person;

public class PersonTest {
    public static void main(String[] args) {
        Person p =Person.newBuilder()
                .setId(1)
                .setName("John Doe")
                .setEmail("john@gmail.com").build();
        System.out.println(p);
    }
}
