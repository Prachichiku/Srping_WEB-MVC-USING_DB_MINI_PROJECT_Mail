
package com.demo.service;
//import org.springframework.data.domain.Page; 

//import org.hibernate.query.Page;
//import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//import org.springframework.data.domain.Pageable;
import com.demo.model.Employee;



public interface EmployeeImp {
	public Iterable<Employee> getAllEmployees();
	public String registerEmployee(Employee emp);
	public Employee getEmployeeByNo(int empno);
	public String UpdateEmployee(Employee emp);
	public String DeleteEmployeeById(int  empno);
	public Page<Employee>getEmployeesReportDataByPage(Pageable pageable);
	public String sendWelcomeEmail(String email) throws Exception;
	

}
	