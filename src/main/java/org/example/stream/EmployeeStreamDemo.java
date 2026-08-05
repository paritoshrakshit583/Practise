package org.example.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.*;
import java.util.stream.Collectors;

public class EmployeeStreamDemo {
    void main() {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Paritosh", "Engineering", 95000, 30),
                new Employee(2, "Rahul", "Engineering", 85000, 28),
                new Employee(3, "Anita", "HR", 60000, 35),
                new Employee(4, "John", "Sales", 70000, 40),
                new Employee(5, "Meera", "Engineering", 105000, 32),
                new Employee(6, "Kabir", "HR", 65000, 29),
                new Employee(7, "Sara", "Sales", 72000, 26)
        );

        // Find the employee with third highest salary
        Employee employee = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(2)
                .findFirst()
                .orElse(null);
        System.out.println(employee.toString());

        // Find the employee with second highest salary in Engineering department
        Employee employee1 = employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase("Engineering"))
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(employee1.toString());

        //Find the employees with highest salary from each department
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary))))
                .forEach((department, emp) -> System.out.println(department + ": " + emp.get().toString()));
            //or
        Map<String, Optional<Employee>> highestPaidEmployee = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment
                , Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        System.out.println(highestPaidEmployee.toString());
    }

}
