<%-- <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ page isELIgnored="false" %>

<c:choose> withought Pagination Code
    <c:when test="${!empty empList}">
        <h1 style="color:red; text-align:center">Employees Report</h1>
        <table border="1" align="center" bgcolor="cyan">
            <tr style="color:red;">
                <th>empno</th>
                <th>empname</th>
                <th>Job</th>
                <th>salary</th>
                <th>deptno</th>
            </tr>
            forEach var="emp" items="${empList}">
                <tr style="color:blue">
                    <td>${emp.empno}</td>
                    <td>${emp.ename}</td>
                    <td>${emp.job}</td>
                    <td>${emp.sal}</td>
                    <td>${emp.deptno}</td>
                    <td><a href="emp_edit?no=${emp.empno}">Edit<img src="images/edit.png" width="30px" height="30px" /></a>
                    <a href="emp_delete?no=${emp.empno}"
                    onclick="return confirm('Do you want to delete the employee')">
                    Delete<img src="images/delete.png" width="30px" height="30px" /></a></td>
                </tr>
            </c:forEach>
        </table>
    </c:when>
    <c:otherwise>
        <h1 style="color:red; text-align:center">Employees Not Found</h1>
        <h2 style="color:green;text-align:center">${resultMsg}</h2>
    </c:otherwise>
</c:choose>

<center>
This  code with pagination staring from below
<link rel="stylesheet"
  href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"/>
  <div clss="container">
  <c:choose>
  <c:when test="${!empty empData.getContent()}">
  <table border="1" class="table">
  <tr class="table-danger">
  <th>EmpNo</th>
  <th>EmpName</th>
  <th>Job</th>
  <th>Salary</th>
  <th>Operations</th>
  </tr>
  <c:forEach var="emp" items="${empData.getContent()}">
  <tr class="table-success">
      <td>${emp.empno}</td>
      <td>${emp.ename}</td>
      <td>${emp.job}</td>
      <td>${emp.sal}</td>
      <td>${emp.deptno}</td>
      <td><a href="emp_edit?no=${emp.empno}">Edit<img src="images/edit.png" width="30px" height="30px" /></a>
                    <a href="emp_delete?no=${emp.empno}"
                    onclick="return confirm('Do you want to delete the employee')">
                    Delete<img src="images/delete.png" width="30px" height="30px" /></a></td>
   </tr>                 
  </c:forEach>
  </table>	
  
  <p style="text-align:center;">
  <c:if test="${!empData.hasPrevious()}">
  <a href="report?page=${empData.getPageable().getPageNumber()-1}">Previous</a> &nbsp;&nbsp;
  </c:if>
  <c:if test="${!empData.isFirst()}">
  <a href ="report?page=0">First</a>&nbsp;&nbsp;
  </c:if>
  
    <c:forEach var="i" begin="1" end="${empData.getTotalPages()}" step="1">
    [<a href="report?page=${i-1}">${i}</a>] &nbsp;&nbsp;
    </c:forEach>
    
    <c:if test="${!empData.isList()}">
    <a herf ="report?page=${empData.getTotalPages()-1}">Last</a> &nbsp;&nbsp;
    </c:if>
    
    <c:if test="${!empData.hasNext()}">
    <a herf ="report?page=${empData.getPageable().getPageNumber()+1}">Next</a> 
    </c:if>
  </p>
</c:when>
<c:otherwise>
<h1 style="color:red; text-align:center">Record not Found</h1>
</c:otherwise>
</c:choose>

    <c:if test="${!empty resultMsg}">
    <h3 style="color:green;text-align:center">${resultMsg}</h3>
    </c:if>
    
    <br><br>
    <hr>
    <h1 style ="text-align:center"><a href="./">
        <img src="images/home.jpg" width="40px" height="50px"> Home</a></h1>
        <hr>
        <h1 style ="text-align:center"><a href="emp_add"><img src="images/add.png" width="40px" height="50px"> Add Employee</a></h1>
        </div>
    

  
  
  

    <a href="emp_add">
        <img src="images/add.png" width="40px" height="50px"> Add Employee</a>&nbsp;&nbsp;&nbsp;
   
    <a href="./">
        <img src="images/home.jpg" width="40px" height="50px"> Home</a>
    
</center>
</div>
 --%>
 <%@ page isELIgnored="false" %>
 
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<link rel="stylesheet"
  href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"/>

<div class="container mt-4">
  <c:choose>
    <c:when test="${!empty empData.content}">
      <h2 class="text-center text-primary">Employees Report</h2>
      <table class="table table-bordered">
        <thead class="table-danger">
          <tr>
          
            <th>EmpMail</th>
            <th>EmpName</th>
            <th>Job</th>
            <th>Salary</th>
            <th>DeptNo</th>
            <th>Operations</th>
          </tr>
        </thead>
        <tbody class="table-success">
          <c:forEach var="emp" items="${empData.content}">
            <tr>
            
              <td>${emp.mail}</td>
              <td>${emp.ename}</td>
              <td>${emp.job}</td>
              <td>${emp.sal}</td>
              <td>${emp.deptno}</td>
              <td>
                <a href="emp_edit?no=${emp.empno}">
                  Edit <img src="images/edit.png" width="30px" height="30px" />
                </a>
                <a href="emp_delete?no=${emp.empno}"
                   onclick="return confirm('Do you want to delete the employee?')">
                  Delete <img src="images/delete.png" width="30px" height="30px" />
                </a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>

      <!-- Pagination Controls -->
      <div class="text-center">
        <c:if test="${empData.hasPrevious()}">
          <a href="emp_report?page=${empData.number - 1}">&laquo; Previous</a>&nbsp;&nbsp;
        </c:if>

        <c:forEach var="i" begin="0" end="${empData.totalPages - 1}">
          <a href="emp_report?page=${i}">[${i + 1}]</a>&nbsp;
        </c:forEach>

        <c:if test="${empData.hasNext()}">
          <a href="emp_report?page=${empData.number + 1}">Next &raquo;</a>
        </c:if>
      </div>
    </c:when>

    <c:otherwise>
      <h3 class="text-danger text-center">No employee records found!</h3>
    </c:otherwise>
  </c:choose>

  <!-- Optional message -->
  <c:if test="${!empty resultMsg}">
    <h4 class="text-success text-center">${resultMsg}</h4>
  </c:if>

  <!-- Navigation -->
  <hr>
  <div class="text-center">
    <a href="./"><img src="images/home.jpg" width="40px" height="50px"> Home</a>&nbsp;&nbsp;
    <a href="emp_add"><img src="images/add.png" width="40px" height="50px"> Add Employee</a>
  </div>
</div>
 