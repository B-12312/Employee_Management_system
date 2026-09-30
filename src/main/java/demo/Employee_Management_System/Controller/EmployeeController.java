//package demo.Employee_Management_System.Controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import demo.Employee_Management_System.Entity.Employee;
//import demo.Employee_Management_System.service.EmployeeService;
//
//@RestController
//@RequestMapping("/employee")
//public class EmployeeController {
//
////	@GetMapping
////	public String test() {
////		return "Employee API is Working";
////		
////	}
//	
//	@Autowired
//	private EmployeeService service;
//	
//	@PostMapping
//	public Employee addEmployee(
//			
//			@RequestBody Employee employee) {
//		return service.saveEmployee(employee);
//		
//	}
//
//	@GetMapping
//	public List<Employee>getEmployees(){
//		return service.getAllEmployees();
//	}
//	
//	@GetMapping("/{id}")
//	
//	public Employee getEmployee(
//			@PathVariable int id) {
//		return service.getEmployeeById(id);
//	}
//	
//	@PutMapping("/{id}")
//	public Employee updateEmployee(
//			@PathVariable int id, //read value from url path
//			@RequestBody Employee employee){ //Request body is used to read data send in HTTP request and convert it into java objects
//		employee.setId(id);
//		return service.saveEmployee(employee);
//	}
//	
//	@DeleteMapping("/{id}")
//	public String deleteEmployee(
//			@PathVariable int id) {
//		service.deleteEmployee(id);
//		return "Deleted Successfully";
//	}
//	
//}
