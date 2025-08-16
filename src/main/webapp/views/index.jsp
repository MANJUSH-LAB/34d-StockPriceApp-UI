<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>
<body>

${msg}
<form action="getTotalCost">
<table>
<tr>
  <td>Company Name:</td>
    <td><input type="text" name="companyName"/></td>
</tr>

<tr>
  <td>Quantity:</td>
    <td><input type="text" name="quantity"/></td>
</tr>

<tr>
    <td><input type="submit" value="Get Cost"/></td>
</tr>

</table>

</form>


</body>
</html>