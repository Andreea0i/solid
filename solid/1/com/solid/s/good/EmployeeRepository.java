package com.solid.s.good;

public class EmployeeRepository {
    public void save(GoodEmployee employee) {
        System.out.println(employee.getName() + "saved to the database");
    }
}
