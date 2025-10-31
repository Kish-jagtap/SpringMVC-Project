<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <!--For Second Type(handleMyForm())-->
    <%@ page isELIgnored="false" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <h3>Welcome-User</h3>
  <!-- handleMyForm(HttpServletRequest req)First Type -->
  <!--<h3>Name:${model_user}</h3>
  <h3>Email Id:${model_user}</h3>
  <h3>Phone No:${model_user}</h3>  -->
  
  <!-- handleMyForm(Second Type) -->
  <!-- <h3>Name:${model_name}</h3>
  <h3>Email Id:${model_email}</h3>
  <h3>Phone No:${model_phno}</h3>  -->  
  
  <!-- From User(Third Type) -->
  <!--<h3>Name:${model_name.getName()}</h3>
  <h3>Email Id:${model_email.getEmail()}</h3>
  <h3>Phone No:${model_phno.getPhno()}</h3>--> 
  
  <!-- Fourth Type -->
  <h3>Name:${user.getName()}</h3>
  <h3>Email Id:${user.getEmail()}</h3>
  <h3>Phone No:${user.getPhno()}</h3>
</body>
</html>