package demo.Employee_Management_System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import demo.Employee_Management_System.Entity.Employee;


	public interface EmployeeRepository extends JpaRepository<Employee,Integer>{

	}
	

//	save()
//	findAll()
//	findById()
//	deleteById()