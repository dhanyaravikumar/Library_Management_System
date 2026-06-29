<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method = "post">
<p>isbn Number : <input type="text" name = "isbn"/></p>

<p>Book Name : <input type="text" name = "bookName"/></p>

<p>Book Type : 
<select name = "bookType">
<option value = "G">General</option>
<option value = "T">Technical</option>
</select>
</p>

<p>Author Name : 
<select name = "authorName">
<option value="RobinSharma">Robin Sharma</option>
<option value="R.K.Narayana">R.K.Narayana</option>
<option value="PauloSharma">PauloSharma</option>
</select>
</p>

<p>Book Cost : <input type="text" name = "cost"/></p>

<button type = "submit" name = "operation" value="AddBooks">Add Book</button>
</form>
</body>
</html>