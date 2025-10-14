package com.solid.s.good;

public class EmployeeRepository {
    public void save(GoodEmployee employee) {
        System.out.println("%s saved " + employee.getName());
    }
}
