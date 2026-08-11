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
        /*====================================================================================*/

        // Find the employee with second highest salary in Engineering department
        Employee employee1 = employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase("Engineering"))
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(employee1.toString());

        /*====================================================================================*/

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

        /*====================================================================================*/

        //Count of employee in each department
        Map<String, Long> employeeCountPerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println(employeeCountPerDepartment);

        /*====================================================================================*/

        //Just employee NAMES grouped by department (not full objects)
        Map<String, List<String>> employeeNamesWithDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.toList())));
        System.out.println(employeeNamesWithDepartment);
        //or
        Map<String, String> employeeNamesWithDepartmentAlternative = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.joining(", "))));
        System.out.println(employeeNamesWithDepartmentAlternative);

        /*====================================================================================*/

        //Average salary of employees in each department
        Map<String, Double> avgSalaryPerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(avgSalaryPerDepartment);

        /*====================================================================================*/

        //Total salary expense per department
        Map<String, Double> totalSalaryPerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.summingDouble(Employee::getSalary)));
        System.out.println(totalSalaryPerDepartment);

        /*====================================================================================*/

        //Department with the MOST employees (Shows only the department)
        String departmentWithMostEmployeesOnlyDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
        System.out.println(departmentWithMostEmployeesOnlyDepartment);
        //or
        //Department with the MOST employees (Shows department with count)
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .ifPresentOrElse(entry-> System.out.println(entry.getKey() + ";" + entry.getValue()), ()->System.out.println("None"));
        /*====================================================================================*/

        //Sort employees by salary descending, get top 3 (whole company)
        List<Employee> employeeListTopThreeSalary = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3)
                .collect(Collectors.toUnmodifiableList());
        System.out.println(employeeListTopThreeSalary);
        /*====================================================================================*/

        //Get Employee who's age is more than 30, salary is more than 65000
        List<Employee> employeeListAgeAndSalary = employees.stream()
                .filter(emp-> emp.getAge() > 30 && emp.getSalary() > 65000)
                .collect(Collectors.toList());
        System.out.println(employeeListAgeAndSalary);
        /*====================================================================================*/
    }
}
