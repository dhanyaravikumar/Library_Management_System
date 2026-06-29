package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {
	private BookBean bean;
	private Connection con;
	private PreparedStatement ps;
	private ResultSet rs;
	private AuthorDAO dao;
	
	public BookBean fetchBook(String isbn) {

	    con = DBUtil.getConnection();
	    dao = new AuthorDAO();

	    try {
	        ps = con.prepareStatement("SELECT * FROM book_tbl WHERE isbn = ?");
	        ps.setString(1, isbn);
	        rs = ps.executeQuery();

	        if (rs.next()) {

	            BookBean bean = new BookBean();

	            bean.setIsbn(rs.getString("ISBN"));
	            bean.setBookName(rs.getString("BOOK_TITLE"));
	            bean.setBookType(rs.getString("BOOK_TYPE").charAt(0));
	            bean.setCost(rs.getFloat("BOOK_COST"));

	            int authorCode = rs.getInt("AUTHOR_CODE");

	            AuthorBean author = dao.getAuthor(authorCode);

	            System.out.println("Author Code = " + authorCode);
	            System.out.println("Author = " + author);

	            bean.setAuthor(author);

	            return bean;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;
	}
	
	public int createBook (BookBean bookBean) {
		con = DBUtil.getConnection();
		try {
			ps = con.prepareStatement(
				    "INSERT INTO book_tbl (ISBN, BOOK_TITLE, BOOK_TYPE, AUTHOR_CODE, BOOK_COST) VALUES (?,?,?,?,?)");
			ps.setString(1, bookBean.getIsbn());
			ps.setString(2, bookBean.getBookName());
			ps.setString(3, String.valueOf(bookBean.getBookType()));
			ps.setInt(4, bookBean.getAuthor().getAuthorCode());
			ps.setFloat(5, bookBean.getCost());
			
			System.out.println(bookBean.getIsbn().getClass());
			System.out.println(bookBean.getBookName().getClass());
			System.out.println(((Object)bookBean.getBookType()).getClass());
			System.out.println(((Object)bookBean.getAuthor().getAuthorCode()).getClass());
			System.out.println(((Object)bookBean.getCost()).getClass());
			
			int rows = ps.executeUpdate();
			
			if (rows == 1) {
				return rows;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return -1;
	}
}
