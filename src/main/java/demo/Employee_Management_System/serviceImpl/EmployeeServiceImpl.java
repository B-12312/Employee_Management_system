package demo.Employee_Management_System.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import demo.Employee_Management_System.Entity.Employee;
import demo.Employee_Management_System.Repository.EmployeeRepository;
import demo.Employee_Management_System.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository repository;

	@Override
	public Employee saveEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return repository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return  repository .findAll();
	}

	@Override
	public Employee getEmployeeById(int id) {
		// TODO Auto-generated method stub
		return  repository.findById(id).get();
	}

	@Override
	public void deleteEmployee(int id) {
		// TODO Auto-generated method stub
		 repository.deleteById(id);
	}
	
	

}
