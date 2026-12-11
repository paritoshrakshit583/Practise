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
                //new Employee(6, "Kabir", "HR", 75000, 30),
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
                .ifPresentOrElse(entry-> System.out.println(entry.getKey() + " : " + entry.getValue()), ()->System.out.println("None"));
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

        // Filter out list of Engineer earning more than 85000 and boolean answer true or false?
        // List of Engineer earning more than 85000
        List<Employee> employeeListEarningMoreThan85000 = employees.stream()
                .filter(emp -> emp.getDepartment().equalsIgnoreCase(("Engineering")) && emp.getSalary() > 85000)
                .toList();
        System.out.println(employeeListEarningMoreThan85000);

        // Is there any Engineer earning more than 85000?
        boolean anyEngineerEarningMoreThan85000 = employees.stream()
                .anyMatch(emp -> emp.getDepartment().equalsIgnoreCase(("Engineering")) && emp.getSalary() > 85000);
        System.out.println(anyEngineerEarningMoreThan85000);
        /*====================================================================================*/

        // Does everyone earn more than 70000?
        boolean everyoneEarnsMoreThan70000 = employees.stream()
                .allMatch(emp -> emp.getSalary() > 70000);
        System.out.println(everyoneEarnsMoreThan70000);

        /*====================================================================================*/
        // Is nobody older than 50?
        boolean nobodyOlderThan50 = employees.stream()
                .noneMatch(emp -> emp.getAge() > 50);
        System.out.println(nobodyOlderThan50);
        /*====================================================================================*/
        // Partition employees into age > 30 and age <= 30, then count each group
        Map<Boolean, List<Employee>> partitionedEmployeesByAge = employees.stream()
                .collect(Collectors.partitioningBy(emp -> emp.getAge() > 30));
        System.out.println(partitionedEmployeesByAge);

        Map<Boolean, Long> partitionedEmployeesByAgeCount = employees.stream()
                .collect(Collectors.partitioningBy( emp -> emp.getAge() >30, Collectors.counting()));
        System.out.println(partitionedEmployeesByAgeCount);
        /*====================================================================================*/
        // Sort employees by department and then by salary
        List<Employee> employeeListSortedByDepartmentAndSalary = employees.stream()
                .sorted(Comparator.comparing(Employee :: getDepartment).thenComparing(Employee::getSalary))
                .toList();
        System.out.println(employeeListSortedByDepartmentAndSalary);
        /*====================================================================================*/

        // Create a map of employee name and salary, if duplicate names, keep the first one
        Map<String, Double> employeeListByNameAndSalary = employees.stream()
                .collect(Collectors.toMap(Employee :: getName, Employee :: getSalary, (existing, latest) -> existing));
        System.out.println(employeeListByNameAndSalary);

        // Print all employee names and salaries
        employees.stream()
                .forEach(emp -> System.out.println(emp.getName() + " : " + emp.getSalary()));
        /*====================================================================================*/

        // Count, sum, min, max and average salary in ONE pass
        DoubleSummaryStatistics salaryStatistics = employees.stream()
                .collect(Collectors.summarizingDouble(Employee :: getSalary));
        System.out.println("count : " + salaryStatistics.getCount());
        System.out.println("sum : " + salaryStatistics.getSum());
        System.out.println("min : " + salaryStatistics.getMin());
        System.out.println("max : " + salaryStatistics.getMax());
        System.out.println("average : " + salaryStatistics.getAverage());
        /*====================================================================================*/
        // Find the department with the highest average salary
        String departmentWithHighestAverageSalary = employees.stream()
                .collect(Collectors.groupingBy(Employee :: getDepartment, Collectors.averagingDouble(Employee :: getSalary)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry :: getKey)
                .orElse("None");
        System.out.println(departmentWithHighestAverageSalary);

        /*====================================================================================*/
    }
}
