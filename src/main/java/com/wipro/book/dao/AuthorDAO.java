package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDAO {
	
	private AuthorBean bean;
	private Connection con;
	private PreparedStatement ps;
	private ResultSet rs;
	
	public AuthorBean getAuthor(int  authorCode) {
	    bean = new AuthorBean();
	    con = DBUtil.getConnection();

	    try {
	        ps = con.prepareStatement("select * from author_tbl where author_code = ?");
	        ps.setInt(1, authorCode);
	        rs = ps.executeQuery();

	        if (rs.next()) {
	            bean.setAuthorCode(rs.getInt(1));
	            bean.setAuthorName(rs.getString(2));
	            bean.setContactNo(rs.getLong(3));
	            return bean;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;
	}
	
	public AuthorBean getAuthor(String authorName) {
	    bean = new AuthorBean();
	    con = DBUtil.getConnection();

	    try {
	        ps = con.prepareStatement("select * from author_tbl where author_name = ?");
	        ps.setString(1, authorName);
	        rs = ps.executeQuery();

	        if (rs.next()) {
	            bean.setAuthorCode(rs.getInt(1));
	            bean.setAuthorName(rs.getString(2));
	            bean.setContactNo(rs.getLong(3));
	            return bean;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;
	}

}
