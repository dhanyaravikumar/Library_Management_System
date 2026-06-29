package com.wipro.book.service;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.BookDAO;

public class Administrator {

    private BookDAO bdao = new BookDAO();

    public String addBook(BookBean bookBean) {

        if (bookBean != null
                && !bookBean.getBookName().isEmpty()
                && !bookBean.getIsbn().isEmpty()
                && bookBean.getBookType() != ' '
                && (bookBean.getBookType() == 'G' || bookBean.getBookType() == 'T')
                && bookBean.getCost() != 0
                && bookBean.getAuthor() != null
                && !bookBean.getAuthor().getAuthorName().isEmpty()) {

            int insert = bdao.createBook(bookBean);

            if (insert == 1) {
                return "SUCCESS";
            } else {
                return "FAILURE";
            }
        }

        return "INVALID";
    }

    public BookBean viewBook(String isbn) {
        return bdao.fetchBook(isbn);
    }
}