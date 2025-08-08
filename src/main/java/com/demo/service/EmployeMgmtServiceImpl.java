package com.demo.service;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.demo.employeeRepo.EmployeeRepository;
import com.demo.model.Employee;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;



@Service("empService")
public class EmployeMgmtServiceImpl implements EmployeeImp {

@Autowired
private EmployeeRepository empRepo;


@Autowired
private MailService mailService;



@Override
public Iterable<Employee> getAllEmployees() {
	
	return empRepo.findAll();
}
@Override
public String registerEmployee(Employee emp) {
return "employee is saved with id value:"+empRepo.save(emp).getEmpno();
}
//@Override
//public String registerEmployee(com.demo.model.Employee emp) {
//// TODO Auto-generated method stub
//	return null;
//}
//


//@Override
//public void showFromForsaveEmployee(Employee emp) {
//	// TODO Auto-generated method stub
//	System.out.println("data inserted");
//	empRepo.save(emp);
//}

@Override
public Employee getEmployeeByNo(int empno) {
	//Employee emp =empRepo.findById(empno).orElseThrow(()->new IllegalArgumentException());
	Optional<Employee> emp =empRepo.findById(empno);
	return emp.get();
}

@Override
public String UpdateEmployee(Employee emp) {
	return "Employee is Update with Having id value::"+empRepo.save(emp).getEmpno();
}
@Override
public String DeleteEmployeeById(int  empno) {
	empRepo.deleteById(empno);
	return empno+"Employee id is deleted";
}
@Override
public Page<Employee> getEmployeesReportDataByPage(Pageable pageable) {
    return empRepo.findAll(pageable);
}
@Override
public String sendWelcomeEmail(String email) {
    Employee emp = null;
	empRepo.save(emp);
    try {
        mailService.sendWelcomeEmail(emp.getMail()); // Send welcome email
    } catch (Exception e) {
        e.printStackTrace();
    }
    return "Employee registered";
}


}

/*
 * @Override public void sendThankYouEmail(Employee employee) { String to
 * =employee.getMail(); String subject="Thanku you for Registering"; String
 * text="Hi" +employee.getEname() + ",\n\nThanks for Registering with us.";
 * SimpleMailMessage message=new SimpleMailMessage();
 * message.setFrom("prachinikita45@gmail.com"); message.setTo(to);
 * message.setSubject(subject); message.setText(text); mailSender.send(message);
 * }
 */





