package demo.Employee_Management_System.service;

import java.util.List;

import demo.Employee_Management_System.Entity.Employee;

public interface EmployeeService {
Employee saveEmployee (Employee employee);
List<Employee>getAllEmployees();
Employee getEmployeeById(int id);
void deleteEmployee(int id);
	
}

