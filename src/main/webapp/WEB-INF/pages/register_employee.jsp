
<%@ page isELIgnored="false" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>

<h1 style="color:red; text-align:center">Register Employee</h1>

<frm:form modelAttribute="employee1">
    <table align="center" bgcolor="cyan">
     <tr>
            <td>Employee MailID</td>
            <td><frm:input path="mail" /></td>
        </tr>
    
        <tr>
            <td>Employee Name</td>
            <td><frm:input path="ename" /></td>
        </tr>

        <tr>
            <td>Employee Desg</td>
            <td><frm:input path="job" /></td>
        </tr>

        <tr>
            <td>Employee Salary</td>
            <td><frm:input path="sal" /></td>
        </tr>

        <tr>
            <td>Dept No</td>
            <td><frm:input path="deptno" /></td>
        </tr>

        <tr>
            <td><input type="submit" value="Submit" /></td>
            <td><input type="reset" value="Cancel" /></td>
        </tr>
    </table>
</frm:form>
