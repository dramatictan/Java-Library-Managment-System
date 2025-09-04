/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CA2;


import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.util.ArrayList;


/**
 *
 * @author Tan Guan Ying
 * P2331308
 * DIT/FT/2A/04
 */
public class TableUtils {
    public static JScrollPane createBookTable(ArrayList<Book> books) {
        // Define the table columns 
        String[] columnNames = {"Title", "Author", "ISBN", "Price", "Category", "Available"};

        // Based on our book array. tableBookData is the name and it matches with the columnNames
        String[][] tableBookData = new String[books.size()][columnNames.length];

        // Create table based on the books ArrayList
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i); // b is a temporary name 
            tableBookData[i][0] = b.getTitle(); // [i] is the the title name which is planted on first row of the table and matches with 'Title' from columnNames
            tableBookData[i][1] = b.getAuthor();
            tableBookData[i][2] = String.valueOf(b.getISBN()); // Table does not accept int, so we convert ISBN to string.
            tableBookData[i][3] = "$" + b.getPrice();
            tableBookData[i][4] = b.getCategory();
            tableBookData[i][5] = b.getAvailable() ? "True" : "False";
        }

        // Create JTable and wrap it in a scroll pane (template)
        JTable bookTable = new JTable(tableBookData, columnNames); // Jtable is the creation of the table consisting of the book data and column names
        bookTable.setFillsViewportHeight(true);
        
        bookTable.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS); // Stop auto resizing of tables 
        bookTable.getColumnModel().getColumn(0).setPreferredWidth(200); // Adjust column length to stop cropping of book title
        bookTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Adjust column length to stop cropping of book author
        bookTable.getColumnModel().getColumn(4).setPreferredWidth(120); // Adjust column length to stop cropping of book category

        return new JScrollPane(bookTable); // table name is bookTable
    }
    
    
    public static JScrollPane createStudentTable(ArrayList<student> students) {
        String[] columnNames = {"Name", "Adm No"};
        String[][] tableStudentData = new String[students.size()][columnNames.length];
        for (int i = 0; i < students.size(); i++) {
            student s = students.get(i);
            tableStudentData[i][0] = s.getName();
            tableStudentData[i][1] = s.getAdmNo();
        }
        JTable studentTable = new JTable (tableStudentData, columnNames);
        studentTable.setFillsViewportHeight(true);
        studentTable.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS); // Stop auto resizing of tables 
        studentTable.getColumnModel().getColumn(0).setPreferredWidth(200); // Adjust column length to stop cropping of student name
        studentTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Adjust column length to stop cropping of student adm no
        return new JScrollPane(studentTable);
    }
}

