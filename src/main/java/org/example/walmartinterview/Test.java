package org.example.walmartinterview;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {

     List<Employee> employees  =    List.of(new Employee("Ravi",74), new Employee("Tarkesh ", 75),
                new Employee("Ajay",67), new Employee("John",80));
       /* Employee employee = new Employee();
        employee.empName = "Ravi";
        System.out.println(  employee.empName);*/
        List<String> collect = employees.stream().filter(e -> e.getWeight() < 75).collect(Collectors.mapping(Employee::getEmpName, Collectors.toList()));
        System.out.println(collect);

    }
}
