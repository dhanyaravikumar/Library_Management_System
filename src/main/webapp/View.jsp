<%@ page language="java" contentType="text/html; charset=UTF-8" import="com.wipro.book.bean.BookBean"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
BookBean book = (BookBean)request.getAttribute("book");
 
if(book == null){
%>
<h1>book information not found</h1>
<%
}
else{
	
%>
<h1>Book Details : </h1>
<p>isbn number : <%= book.getIsbn() %></p>
<p>book name : <%= book.getBookName() %></p>
<p>book type : <%= book.getBookType() %></p>
<p>author name : <%= book.getAuthor().getAuthorName() %></p>
<p>book cost : <%= book.getCost() %></p>
<%
}
%>



</body>
</html>