package com.demo.controller;

import java.util.Date;

import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
//import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.demo.model.Employee;
import com.demo.service.EmployeeImp;



//@Controller
//public class EmployeeOperationController {
//	@Autowired
//	private  EmployeeImp empService;
//	
//	@GetMapping("/")//to show the home page
//	public String showHome() {
//		return "Home";
//	}
////	@GetMapping("/emp_report")
////	public String showEmployeeReport (Map<String,Object>map){
////	Iterable<Employee> itEmps=empService.getAllEmployees();
////	map.put("empsList", itEmps);
////	//return LVN
////	return "show_employee_report";
//
////	}
//	@GetMapping("/emp_add")
//	public String showFromForsaveEmployee(@ModelAttribute("employee1")Employee emp) {
//		return "register_employee";
//	}
//	
//	
//	
//	
//	@PostMapping("/emp_add")
//	public String saveEmployee(@ModelAttribute("employee1") Employee emp,RedirectAttributes attrs) {
//		//use service
//		System.out.println("EmployeeOperationController.saveEmployee()");
//
//		String msg=empService.registerEmployee(emp);
//		//keep the result as flashAttribute
////		ses.setAttribute("resultMsg", msg);
//		attrs.addFlashAttribute("resultMsg",msg);
////	 Iterable<Employee>itEmps=emp.getAllEmployees();
////		map.put("resultMsg", msg);
////		map.put("empsList", itEmps);
//
//		return "redirect:emp_report";
//
//	}
//	@GetMapping("/emp_report")
//	public String showshowEmployeeReport(@PageableDefault(page = 0,size = 3,sort = "job",direction=Sort.Direction.ASC)Pageable pageable,
//	Map<String,Object>map) {
//		System.out.println("EmployeeOperationController.showshowEmployeeReport()");
////		System.out.println("EmployeeOperationController.showshowEmployeeReport()");
//		//use service
//		Page<Employee> page=empService.getEmployeesReportDataByPage(pageable);
//		map.put("empData",page);
////		Iterable<Employee>itEmps=empService.getAllEmployees();
////		map.put("empList", itEmps);
//		return "show_employee_report";
//
//	}
//	
//	@GetMapping("/emp_edit")
//	public String showEditEmployeeFormPage(@RequestParam("no") int no,
//			@ModelAttribute("employee1")Employee emp) {
//		//use service
//		System.out.println("updatee");
//		Employee emp1=empService.getEmployeeByNo(no);
//		//copy Data
//		BeanUtils.copyProperties(emp1, emp);
//		//return LVN
//		return "update_employee";
//		
//	}
//	@PostMapping("emp_edit")
//	public String editEmployee(RedirectAttributes attrs,
//			@ModelAttribute("emp")Employee emp) {
//		String msg = empService.UpdateEmployee(emp);
//		attrs.addFlashAttribute("resultMsg",msg);
//		
//		return "redirect:emp_report";
//	
//
//	}
//	@GetMapping("/emp_delete")
//	public String deleteEmployee(RedirectAttributes attrs, @RequestParam int no) {
//		// use service
//		String msg = empService.DeleteEmployeeById(no);
//		System.out.println(msg+"msg-------------");
//		attrs.addFlashAttribute("resultMsg",msg);
//		return "redirect:emp_report";
//		
//	}


import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.demo.model.Employee;
import com.demo.service.EmployeeImp;
import com.demo.service.MailService; // Assuming you have a MailService to send emails

@Controller
public class EmployeeOperationController {
    
    @Autowired
    private EmployeeImp empService;
    
    @Autowired
    private MailService mailService;
    // Show home page
    @GetMapping("/")
    public String showHome() {
        return "Home";
    }

    // Show employee registration form
    @GetMapping("/emp_add")
    public String showFormForSaveEmployee(@ModelAttribute("employee1") Employee emp) {
        return "register_employee";
    }

    // Handle employee registration and save to DB
    @PostMapping("/emp_add")
    public String saveEmployee(@ModelAttribute("employee1") Employee emp, RedirectAttributes attrs) throws Exception {
        // Save employee to DB
    	   mailService.sendWelcomeEmail(emp.getMail());
        String msg = empService.registerEmployee(emp);
        
        
        // Add success message to redirect
        attrs.addFlashAttribute("resultMsg", msg);
        return "redirect:emp_report";  // Redirect to employee report page
    }

    // Show employee report (paged)
    @GetMapping("/emp_report")
    public String showEmployeeReport(@PageableDefault(page = 0, size = 3, sort = "job", direction = Sort.Direction.ASC) Pageable pageable,
                                     Map<String, Object> map) {
        Page<Employee> page = empService.getEmployeesReportDataByPage(pageable);
        map.put("empData", page);
        return "show_employee_report";
    }

    // Edit employee details
    @GetMapping("/emp_edit")
    public String showEditEmployeeFormPage(@RequestParam("no") int no, @ModelAttribute("employee1") Employee emp) {
        Employee emp1 = empService.getEmployeeByNo(no);
        BeanUtils.copyProperties(emp1, emp);
        return "update_employee";
    }

    @PostMapping("emp_edit")
    public String editEmployee(RedirectAttributes attrs, @ModelAttribute("emp") Employee emp) {
        String msg = empService.UpdateEmployee(emp);
        attrs.addFlashAttribute("resultMsg", msg);
        return "redirect:emp_report";
    }

    // Delete employee
    @GetMapping("/emp_delete")
    public String deleteEmployee(RedirectAttributes attrs, @RequestParam int no) {
        String msg = empService.DeleteEmployeeById(no);
        attrs.addFlashAttribute("resultMsg", msg);
        return "redirect:emp_report";
    }
	/*
	 * @PostMapping("/register") public String registerEmployee(@ModelAttribute
	 * Employee emp) { try { mailService.sendWelcomeEmail(emp.getMail()); // Send
	 * welcome email } catch (Exception e) { e.printStackTrace(); // Handle error if
	 * email sending fails } return "success"; // Redirect or show a success page }
	 */
}

