package com.hibernate.modelTask3;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
 

@Entity
public class Book_1 {
	@Id
	private Integer bookId;
	
	private String bookTitle;
	
	private Integer price;
	
	private String category;

	@ManyToOne
	private Author_1 author;
	
	
	public Integer getBookId() {
		return bookId;
	}

	public void setBookId(Integer bookId) {
		this.bookId = bookId;
	}

	public String getBookTitle() {
		return bookTitle;
	}

	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}
	
	
}
