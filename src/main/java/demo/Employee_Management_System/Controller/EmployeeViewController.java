package demo.Employee_Management_System.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import demo.Employee_Management_System.Entity.Employee;
import demo.Employee_Management_System.service.EmployeeService;


@Controller
@RequestMapping("/view")
public class EmployeeViewController {

	@Autowired
	private EmployeeService service;
	
//	Display all employees
//	@GetMapping("/home")
//	public String home() {
//		return "index";
//		
//	}
	
//	
@GetMapping("/employees")
	public String viewEmployees(Model model) {
		model.addAttribute("employees",service.getAllEmployees());
		return "employees";
	}
@GetMapping("/addEmployee")
public String ShowAddEmployee(Model model) {
	model.addAttribute("employee",new Employee());
	return "AddEmployee";
}

@PostMapping("/saveEmployee")
public String saveEmployee(@ModelAttribute Employee employee) {
	service.saveEmployee(employee);
	
	return "redirect:/view/employees";
}

@GetMapping("/editEmployee/{id}")
public String showeditEmployeeForm(@PathVariable int id,Model model) {
	Employee employee=service.getEmployeeById(id);
	model.addAttribute("employee" ,employee);
	return "EditEmployee";
}

@PostMapping("/updateEmployee")
public String UpdateEmployee(@ModelAttribute Employee employee) {
	service.saveEmployee(employee);
	return "redirect:/view/employees";
	
}

@GetMapping("/deleteEmployee/{id}")
public String deleteEmployee(@PathVariable int id) {
	service.deleteEmployee(id);
	return "redirect:/view/employees";
}
}
