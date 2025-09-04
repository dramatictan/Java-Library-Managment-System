/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CA2;

/**
 *
 * @author Tan Guan Ying
 * P2331308
 * DIT/FT/2A/04
 */

// Represent book object
public class Book {
    // Instance variable
    private String title;
    private String author;
    private int ISBN;
    private double price;
    private String category;
    private boolean available;
    
    // Constructor
    public Book(String title, String author, int ISBN, double price, String category, boolean available) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.price = price;
        this.category = category;
        this.available = available;
    }
    
    // Getter methods
    public String getTitle() {
        return title;
    }
        public String getAuthor() {
        return author;
    }
    public int getISBN() {
        return ISBN;
    }
    public double getPrice() {
        return price;
    }
    public String getCategory() {
        return category;
    }
    public boolean getAvailable() {
        return available;
    }
    
    
    // Setter Methods
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    
    
}
