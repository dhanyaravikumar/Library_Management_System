package com.wipro.book.servlets;

import java.io.IOException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
    public MainServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    
    public String addBook(HttpServletRequest request) {
    	String isbn = request.getParameter("isbn");
    	String bookName = request.getParameter("bookName");
    	String authorCode = request.getParameter("authorName");
    	String bookType = request.getParameter("bookType");
    	Float cost = Float.parseFloat(request.getParameter("cost"));
    	
    	AuthorDAO dao = new AuthorDAO();
    	AuthorBean abean = dao.getAuthor(authorCode);
    	
    	System.out.println("Author Name = " + authorCode);
    	System.out.println("Author Bean = " + abean);
    	
    	
    	BookBean book = new BookBean();
    	book.setIsbn(isbn);
    	book.setBookName(bookName);
    	book.setAuthor(abean);
    	book.setBookType(bookType.charAt(0));
    	book.setCost(cost);
    	
    	Administrator ad = new Administrator();
    	String result = ad.addBook(book);
    	return result;
    }
    
    public BookBean viewBook(String isbn) {
    	Administrator ad = new Administrator();
    	BookBean book = new BookBean();
    	book = ad.viewBook(isbn);
    	return book;
    }
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation = request.getParameter("operation");
		
		if(operation.equals("AddBooks")) {
			String result = addBook(request);
			if(result.equals("SUCCESS")) {
				response.sendRedirect("menu.html");
			}
			else if(result.equals("FAILURE")){
				response.sendRedirect("failure.html");
			}
			else {
				response.sendRedirect("invalid.html");
			}
		}
		
		else if(operation.equals("Search")) {
			String isbn = request.getParameter("isbn");
			BookBean book = viewBook(isbn);
			
			if(book == null) {
				response.sendRedirect("invalid.html");
			}
			else {
				request.setAttribute("book", book);
				RequestDispatcher rd = request.getRequestDispatcher("View.jsp");
				rd.forward(request, response);
			}
		}
	}

}
