/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package CA2;
import javax.swing.*;

import CA2.Book;
import static CA2.startMenuForm.books;
import static CA2.startMenuForm.studentList;
import java.awt.Color;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.border.TitledBorder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import javax.swing.border.LineBorder;



/**
 *
 * @author Tan Guan Ying
 * P2331308
 * DIT/FT/2A/04
 */
public class StudentAndBookManagement extends javax.swing.JFrame {

    ArrayList<Book> tempBookList = new ArrayList<>(); // For Display Book Button
    ArrayList<student> tempStudentList = new ArrayList<>(); // For Display Student Button
    
    // Student selection for navigation. We start off with no student selected
    private int currentStudentIndex = 0;
    
    // Book selection for navigation. We start off with no book selected
    private int currentBookIndex = 0;
    
//  config
    private Color bgColor = Color.WHITE;
    private Color textColor = Color.BLACK;
    /**
     * Creates new form StudentAndBookManagment
     */
    public StudentAndBookManagement() {
        initComponents();
        
                try (Scanner scanner = new Scanner(new File("src/CA2/settings.txt"))) {
            while (scanner.hasNextLine()) {
                String[] line = scanner.nextLine().split("=");
                if (line[0].equals("bgColor")) {
                    String[] rgb = line[1].split(",");
                    bgColor = new Color(Integer.parseInt(rgb[0]), Integer.parseInt(rgb[1]), Integer.parseInt(rgb[2]));
                    getContentPane().setBackground(bgColor);
                } else if (line[0].equals("textColor")) {
                    String[] rgb = line[1].split(",");
                    textColor = new Color(Integer.parseInt(rgb[0]), Integer.parseInt(rgb[1]), Integer.parseInt(rgb[2]));
//                  text config
                    TitledBorder tb = (TitledBorder) jPanel1.getBorder();
                    tb.setTitleColor(textColor); 
                    tb.setBorder(new LineBorder(textColor));
                    jPanel1.repaint();
                    
                    tb = (TitledBorder) jPanel4.getBorder();
                    tb.setTitleColor(textColor); 
                    tb.setBorder(new LineBorder(textColor));
                    jPanel4.repaint();      
                    
                    tb = (TitledBorder) jPanel5.getBorder();
                    tb.setTitleColor(textColor); 
                    tb.setBorder(new LineBorder(textColor));
                    jPanel5.repaint();

                    tb = (TitledBorder) jPanel3.getBorder();
                    tb.setTitleColor(textColor); 
                    tb.setBorder(new LineBorder(textColor));
                    jPanel3.repaint();
                    
                    jLabel2.setForeground(textColor);
                    jLabel3.setForeground(textColor);
                    jLabel4.setForeground(textColor);
                    jLabel5.setForeground(textColor);
                    jLabel6.setForeground(textColor);
                    jLabel7.setForeground(textColor);
                    jLabel8.setForeground(textColor);
                    jLabel9.setForeground(textColor);
                    jLabel10.setForeground(textColor);
                    jLabel11.setForeground(textColor);
                    jLabel12.setForeground(textColor);
                    jLabel13.setForeground(textColor);
                    jLabel14.setForeground(textColor);
                    jLabel15.setForeground(textColor);
                    jLabel16.setForeground(textColor);
                    jLabel17.setForeground(textColor);
                    jLabel18.setForeground(textColor);
                    jLabel19.setForeground(textColor);
                    
                    jRadioButton1.setForeground(textColor);
                    jRadioButton1.setBackground(bgColor);
                    jRadioButton2.setForeground(textColor);
                    jRadioButton2.setBackground(bgColor);
                }
            }
        } 
        catch (Exception e) {
            System.out.println("Settings file not found or invalid, using defaults.");
        }
        
     if (studentList.size()==0){
            JOptionPane.showMessageDialog(
            null,
            "Data not initialised.\n Any changes here on out will be saved as a blank slate, \nand will erase all previous data stored. \nExit without making any changes to cancel.",
            "Student Library System",
            JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
    }
    
    // For student navigation 
    private void studentNavigation(int index) {
        if (index >= 0 && index < studentList.size()) {
            student s = studentList.get(index);
            jTextField1.setText(s.getName()); // Dynamically adjust name and admNo 
            jTextField2.setText(s.getAdmNo());
        } 
        
        // Border title change (Student x of y)
        if (jPanel1.getBorder() instanceof javax.swing.border.TitledBorder) {
            javax.swing.border.TitledBorder border = (javax.swing.border.TitledBorder) jPanel1.getBorder();
            border.setTitle("Student " + (index + 1) + " of " + studentList.size());
            jPanel1.repaint();  // refresh to update title display
        }
    }
    
    // For book navigation
    private void bookNavigation(int index) {
        if (index >= 0 && index < books.size()) {
            Book b = books.get(index);
            jTextField3.setText(b.getTitle());
            jTextField4.setText(b.getAuthor());
            jTextField5.setText(String.valueOf(b.getISBN())); // Convert string to int
            jTextField6.setText(String.valueOf(b.getPrice())); // Convert string to double
            jTextField7.setText(b.getCategory());
            
            // Check and display book availablity is true or false
            if (b.getAvailable()) {
                jRadioButton3.setSelected(true);
                jRadioButton4.setSelected(false);
            } else {
                jRadioButton3.setSelected(false);
                jRadioButton4.setSelected(true);
            }
        }
        
        // Border title change (Book x of y)
        if (jPanel3.getBorder() instanceof javax.swing.border.TitledBorder) {
            javax.swing.border.TitledBorder border = (javax.swing.border.TitledBorder) jPanel3.getBorder();
            border.setTitle("Book " + (index + 1) + " of " + books.size());
            jPanel3.repaint();  // refresh to update title display
        }
    }
    
    // Disable of buttons once reaches limit for students
    private void updateNavigationButtonsStudent() {
        jButton3.setEnabled(currentStudentIndex > 0); // First (Disable button if at first student)
        jButton5.setEnabled(currentStudentIndex > 0); // Previous (Disable button if at first student)
        jButton4.setEnabled(currentStudentIndex < studentList.size() - 1); // Last (Disable button if at last student)
        jButton6.setEnabled(currentStudentIndex < studentList.size() - 1); // Next (Disable button if at last student)
    }
    
    // Disable of buttons once reaches limit for books
    private void updateNavigationButtonsBook() {
        jButton10.setEnabled(currentBookIndex > 0); // First (Disable button if at first book)
        jButton9.setEnabled(currentBookIndex > 0); // Previous (Disable button if at first book)
        jButton11.setEnabled(currentBookIndex < books.size() - 1); // Last (Disable button if at last book)
        jButton12.setEnabled(currentBookIndex < books.size() - 1); // Next (Disable button if at last book)
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton18 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jRadioButton3 = new javax.swing.JRadioButton();
        jRadioButton4 = new javax.swing.JRadioButton();
        jButton17 = new javax.swing.JButton();
        jButton20 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jRadioButton1 = new javax.swing.JRadioButton();
        jTextField9 = new javax.swing.JTextField();
        jButton13 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel2 = new javax.swing.JLabel();
        jButton15 = new javax.swing.JButton();
        jButton16 = new javax.swing.JButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jButton19 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jButton14 = new javax.swing.JButton();
        jButton21 = new javax.swing.JButton();
        jButton22 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jButton23 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(255, 51, 51));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("   Student And Book Managment System");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 523, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2), "Student", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP));
        jPanel1.setOpaque(false);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setText("Name:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel4.setText("Student ID:");

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(204, 0, 51));
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Delete");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(0, 153, 51));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Create");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton3.setText("First");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("Last");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("Previous");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setText("Next");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton18.setText("Clear");
        jButton18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton18ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(42, 42, 42))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton18)
                        .addGap(14, 14, 14))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(10, 10, 10)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2)))
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton5)
                    .addComponent(jButton6)
                    .addComponent(jButton3)
                    .addComponent(jButton4)
                    .addComponent(jButton18))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2), "Book", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP));
        jPanel3.setOpaque(false);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel6.setText("Title:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("Author:");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setText("ISBN: ");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setText("Price:");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setText("Category");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setText("Available:");

        jButton7.setBackground(new java.awt.Color(0, 153, 51));
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Add New Book");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(204, 0, 51));
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Delete Book");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton11.setText("Next");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });

        jButton12.setText("Last");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });

        jButton9.setText("Previous");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton10.setText("First");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        buttonGroup2.add(jRadioButton3);
        jRadioButton3.setText("Yes");

        buttonGroup2.add(jRadioButton4);
        jRadioButton4.setText("No");

        jButton17.setText("Clear ");
        jButton17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton17ActionPerformed(evt);
            }
        });

        jButton20.setBackground(new java.awt.Color(255, 153, 0));
        jButton20.setForeground(new java.awt.Color(255, 255, 255));
        jButton20.setText("Edit Book");
        jButton20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton20ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 88, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton17))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jRadioButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jRadioButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(4, 4, 4)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7)
                            .addComponent(jButton20))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton8)
                        .addGap(65, 65, 65)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jRadioButton3)
                    .addComponent(jRadioButton4))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton10)
                    .addComponent(jButton9)
                    .addComponent(jButton11)
                    .addComponent(jButton12)
                    .addComponent(jButton17))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2), "Search", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP));
        jPanel4.setOpaque(false);

        buttonGroup1.add(jRadioButton1);
        jRadioButton1.setText("By Student");
        jRadioButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton1ActionPerformed(evt);
            }
        });

        jButton13.setText("Search");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jLabel2.setText("Search Result:");

        jButton15.setBackground(new java.awt.Color(51, 102, 255));
        jButton15.setForeground(new java.awt.Color(255, 255, 255));
        jButton15.setText("Display Student Information");
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });

        jButton16.setBackground(new java.awt.Color(51, 102, 255));
        jButton16.setForeground(new java.awt.Color(255, 255, 255));
        jButton16.setText("Display Book Information");
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jRadioButton2);
        jRadioButton2.setText(" By Book");

        jButton19.setText("Reset Search");
        jButton19.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton19ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField9)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addGap(6, 6, 6)
                                                .addComponent(jRadioButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jRadioButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(0, 0, Short.MAX_VALUE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jButton15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton19)
                        .addGap(0, 5, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton2)
                    .addComponent(jRadioButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton15)
                    .addComponent(jButton16)
                    .addComponent(jButton19))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2), "Dashboard"));
        jPanel5.setOpaque(false);

        jButton14.setBackground(new java.awt.Color(204, 0, 0));
        jButton14.setForeground(new java.awt.Color(255, 255, 255));
        jButton14.setText("Exit");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });

        jButton21.setBackground(new java.awt.Color(51, 102, 255));
        jButton21.setForeground(new java.awt.Color(255, 255, 255));
        jButton21.setText("Show Book Table");
        jButton21.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton21ActionPerformed(evt);
            }
        });

        jButton22.setBackground(new java.awt.Color(51, 102, 255));
        jButton22.setForeground(new java.awt.Color(255, 255, 255));
        jButton22.setText("Show Student Table");
        jButton22.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton22ActionPerformed(evt);
            }
        });

        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane2.setViewportView(jTextArea2);

        jLabel5.setText("Category Overview");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel13.setText("Total Student:");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel14.setText("Total Book:");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel15.setText("Books Available:");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel16.setText("Books On Loan:");

        jLabel12.setText("X");

        jLabel17.setText("X");

        jLabel18.setText("X");

        jLabel19.setText("X");

        jButton23.setBackground(new java.awt.Color(51, 102, 255));
        jButton23.setForeground(new java.awt.Color(255, 255, 255));
        jButton23.setText("Populate Dashboard");
        jButton23.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton23ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jButton21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton22, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(jButton23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton14)))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(jLabel12))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel14)
                            .addComponent(jLabel17))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel15)
                            .addComponent(jLabel18))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel16)
                            .addComponent(jLabel19))
                        .addGap(18, 18, 18)
                        .addComponent(jButton22))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton21)
                    .addComponent(jButton14)
                    .addComponent(jButton23))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        // Delete STUDENT
        String selectedDeleteStudent = jTextField1.getText();
        boolean found = false;

        // Ensure required fields are not empty
        if (selectedDeleteStudent.isEmpty()) {
            found = true;
            JOptionPane.showMessageDialog(
                null,
                "Please enter the student's name to be deleted",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        } else {
            // Loop through student list to find student to delete
            for (int i = 0; i < studentList.size(); i++) {
                student s = studentList.get(i); // s is a temporary name for student

                // If search result matches student name
                if (s.getName().equalsIgnoreCase(selectedDeleteStudent)) {       
                    // Get the bookLoan array from student
                    // This array contains ISBNs of books loaned by that student
                    ArrayList<String[]> bookLoan = s.loanStatus();

                    // Changing books availability to true once student is deleted
                    // Using a loop method. Loop backward to prevent indexing problem
                    for (int j = bookLoan.size() - 1; j >= 0; j--) {
                        String[] loan = bookLoan.get(j); // Get j from bookLoan and turn it to loan = ["100000"]
                        String loanedISBN = loan[0];     // loan[0] is 100000 which is ISBN 

                        try {
                            int loanedISBNNum = Integer.parseInt(loanedISBN); // Convert to int value

                            // Compare ISBNs by finding the book in books list
                            for (Book b : books) {
                                if (b.getISBN() == loanedISBNNum) {
                                    bookLoan.remove(j);           // Remove loan
                                    b.setAvailable(true);         // Mark book as available
                                    break;                        // Stop searching for this loan
                                }
                            }

                        } catch (NumberFormatException e) {
                            // May not happen, but if ISBN format is wrong in the database
                            System.out.println("Invalid ISBN format in loan data: " + loanedISBN);
                        }
                    }

                    // Remove student from list
                    studentList.remove(i);

                    // Play success sound
                    SoundUtils.playSound("/audioSoundEffect/success.wav");

                    // Success message
                    JOptionPane.showMessageDialog(
                        null,
                        "Student " + s.getName() + " with admission number of " + s.getAdmNo() + " has been successfully deleted ",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    found = true;
                    break; // Stop after deleting the student
                }
            }
        }

        // If student not found
        if (!found) {
            JOptionPane.showMessageDialog(
                null,
                "Student " + selectedDeleteStudent + " not found. ",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }

        // Clear text fields
        jTextField1.setText("");
        jTextField2.setText("");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        // SKIP TO LAST STUDENT BUTTON
        currentStudentIndex = studentList.size() - 1;
        studentNavigation(currentStudentIndex);
        updateNavigationButtonsStudent();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        // CREATE BOOK BUTTON
        try {
            String title = jTextField3.getText().trim();
            String author = jTextField4.getText().trim();
            String isbnStr = jTextField5.getText().trim();
            String priceStr = jTextField6.getText().trim();
            String category = jTextField7.getText().trim();

            // Availablity
            boolean availability = true;
            if (jRadioButton3.isSelected()) {
                availability = true;
            } else if (jRadioButton4.isSelected()) {
                availability = false;
            } else {
                availability = true;
            }

            // Ensure Book title have no duplicates
            for (int i = 0; i < books.size(); i++) {
                if (title.equals(books.get(i).getTitle())) {
                    JOptionPane.showMessageDialog(
                            null,
                            "You must have a unique Book Title for all books.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
            }

            // Ensure required fields are not empty
            StringBuilder errorMsg = new StringBuilder();
            if (title.isEmpty()) {
                errorMsg.append("Title\n");
            }
            if (author.isEmpty()) {
                errorMsg.append("Author\n");
            }
            if (isbnStr.isEmpty()) {
                errorMsg.append("ISBN\n");
            }
            if (priceStr.isEmpty()) {
                errorMsg.append("Price\n");
            }
            if (category.isEmpty()) {
                errorMsg.append("Category\n");
            }

            if (errorMsg.length() > 0) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please fill in the fields:\n" + errorMsg.toString(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Convert isbn and price to INT
            int isbn = 0;
            double price = 0;
            try {
                isbn = Integer.parseInt(isbnStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Invaild ISBN. Please enter a whole number",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Invaild price. Please enter a double value (decimal)",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Create new book
            Book newBook = new Book(title, author, isbn, price, category, availability);
            books.add(newBook);
            SoundUtils.playSound("/audioSoundEffect/success.wav"); // Sound effect
            JOptionPane.showMessageDialog(
                    null,
                    "Book created successfully!\n" +
                    "Title:" + title + "\n" + 
                    "Author:" + author + "\n" +
                    "ISBN:" + isbn + "\n" +
                    "Price: " + price + "\n" +
                    "Category:" + category + "\n" +
                    "Availability: " + availability + "\n",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            jTextField3.setText("");
            jTextField4.setText("");
            jTextField5.setText("");
            jTextField6.setText("");
            jTextField7.setText("");
            buttonGroup2.clearSelection();
            TitledBorder border = (TitledBorder) jPanel3.getBorder();
            border.setTitle("Book");
            jPanel3.repaint();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "An unexpected error occurred.",
                    "Unexpected Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        // DELETE BOOK BY TITLE
        String selectedDeleteBook = jTextField3.getText().trim();
        boolean found = false;

        if (selectedDeleteBook.isEmpty()) {
            found = true;
            JOptionPane.showMessageDialog(
                    null,
                    "Please enter the book's title to be deleted",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        } else {
            // Find the book's ISBN by matching the title first
            Integer isbnToDelete = null;
            int bookIndexToDelete = -1;

            for (int i = 0; i < books.size(); i++) {
                Book b = books.get(i);
                if (b.getTitle().equalsIgnoreCase(selectedDeleteBook)) {
                    isbnToDelete = b.getISBN();
                    bookIndexToDelete = i;
                    break;  // stop searching after finding the book
                }
            }

            if (isbnToDelete != null) {
                // Remove book from the books list
                books.remove(bookIndexToDelete);

                // Remove loan references to this book's ISBN from all students
                for (student s : studentList) {
                    ArrayList<String[]> bookLoan = s.loanStatus();

                    // Loop backward to safely remove while iterating
                    for (int j = bookLoan.size() - 1; j >= 0; j--) {
                        String[] loan = bookLoan.get(j);
                        try {
                            int loanISBN = Integer.parseInt(loan[0]);

                            if (loanISBN == isbnToDelete) {
                                bookLoan.remove(j);    // Remove loan record from student
                            }
                        } catch (NumberFormatException e) {
                            // May not happen but in case ISBN format is invalid
                            System.out.println("Invalid ISBN format in loan data: " + loan[0]);
                        }
                    }
                }

                SoundUtils.playSound("/audioSoundEffect/success.wav"); // Sound effect
                JOptionPane.showMessageDialog(
                        null,
                        selectedDeleteBook + " has been successfully deleted ",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
                found = true;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(
                    null,
                    "Title " + selectedDeleteBook + " cannot be found.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        // Clear text fields
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jTextField6.setText("");
        jTextField7.setText("");
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        // TODO add your handling code here:
        currentBookIndex = books.size() - 1;
        bookNavigation(currentBookIndex);
        updateNavigationButtonsBook();
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jRadioButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        try {
            // CREATE STUDENT BUTTON
            String studName = jTextField1.getText().trim();
            String admNo = jTextField2.getText().trim();

            // Ensure admNo have no duplicates
            for (int i = 0; i < studentList.size(); i++) {
                if (admNo.equals(studentList.get(i).getAdmNo())) {
                    JOptionPane.showMessageDialog(
                            null,
                            "You must have a unique admin No for all students.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
            }

            // Ensure required fields are not empty
            StringBuilder errorMsg = new StringBuilder();
            if (studName.isEmpty()) {
                errorMsg.append("Student Name\n");
            }
            if (admNo.isEmpty()) {
                errorMsg.append("Admin No\n");
            }

            if (errorMsg.length() > 0) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please fill in the fields:\n" + errorMsg.toString(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Confirmation
            // String[] bookLoan = {"",""};
            student newStudent = new student(studName, admNo); // test: bookLoan
            studentList.add(newStudent);
            SoundUtils.playSound("/audioSoundEffect/success.wav"); // Sound effect
            JOptionPane.showMessageDialog(
                    null,
                    "Student created successfully!\n" +
                    "Name:" + studName + "\n" + 
                    "Admin No:" + admNo + "\n",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // Clear text field after adding
            jTextField1.setText("");
            jTextField2.setText("");
            TitledBorder border = (TitledBorder) jPanel1.getBorder();
            border.setTitle("Student");
            jPanel1.repaint();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "An unexpected error occurred.",
                    "Unexpected Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        // SKIP TO FIRST STUDENT BUTTON
        currentStudentIndex = 0;
        studentNavigation(currentStudentIndex);
        updateNavigationButtonsStudent();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        // MOVE TO PREVIOUS STUDENT BUTTON
        currentStudentIndex--;
        studentNavigation(currentStudentIndex);
        updateNavigationButtonsStudent();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        // MOVE TO NEXT STUDENT BUTTON
        currentStudentIndex++;
        studentNavigation(currentStudentIndex);
        updateNavigationButtonsStudent();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        // TODO add your handling code here:
        currentBookIndex = 0;
        bookNavigation(currentBookIndex);
        updateNavigationButtonsBook();
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
        currentBookIndex--;
        bookNavigation(currentBookIndex);
        updateNavigationButtonsBook();
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        // TODO add your handling code here:
        currentBookIndex++;
        bookNavigation(currentBookIndex);
        updateNavigationButtonsBook();
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        if (studentList.size()==0){
            startMenuForm.main(null);
            this.dispose();
            return;
        }

        String saveStudentData="";
        for (student s : studentList) {
            saveStudentData+=(s.getName() + "," + s.getAdmNo()+",");
            ArrayList<String[]> loans = s.loanStatus();
            if (loans.isEmpty() || (loans.size() == 1 && loans.get(0).length == 0)) {
                saveStudentData+=("\n");
                continue;
            }
            for (String[] loan : loans) {
                saveStudentData+=(loan[0] + ";" + loan[1] + ";");
            }saveStudentData+=("\n");
        }
        try {
            FileWriter myWriter = new FileWriter("src/CA2/studentData.txt");
            myWriter.write(saveStudentData);
            myWriter.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        String saveBookData="";
        for (Book a : books) {
            saveBookData+=(a.getTitle() + "," + a.getAuthor() + "," + a.getISBN()+"," + a.getPrice()+"," + a.getCategory()+"," + a.getAvailable()+"\n");
        }
        try {
            FileWriter myWriter = new FileWriter("src/CA2/bookData.txt");
            myWriter.write(saveBookData);
            myWriter.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        startMenuForm.main(null);
        this.dispose();
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton18ActionPerformed
        // TODO add your handling code here:
        jTextField1.setText("");
        jTextField2.setText("");
        TitledBorder border = (TitledBorder) jPanel1.getBorder();
        border.setTitle("Student");
        jPanel1.repaint();
    }//GEN-LAST:event_jButton18ActionPerformed

    private void jButton17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton17ActionPerformed
        // TODO add your handling code here:
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jTextField6.setText("");
        jTextField7.setText("");
        buttonGroup2.clearSelection();
        TitledBorder border = (TitledBorder) jPanel3.getBorder();
        border.setTitle("Book");
        jPanel3.repaint();
    }//GEN-LAST:event_jButton17ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        // TODO add your handling code here:
        // SEARCH BOOK OR STUDENT
        try {
            String search = jTextField9.getText().trim();

            // Radio button to select by book or by student
            String byBookOrStudent = "";
            if (jRadioButton2.isSelected()) {
                byBookOrStudent = "By Book";
            } else if (jRadioButton1.isSelected()) {
                byBookOrStudent = "By Student";
            }

            // Validation (empty input)
            if (search.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter a search value. Please use Student Name or Book Title",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            // Make user select either radio button
            if (byBookOrStudent.isEmpty()) {
                JOptionPane.showMessageDialog(
                    null,
                    "Please select whether to search by Book or Student.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            // Prevent vague search inputs, also to prevent conflicting of search results
            if (search.length() < 2) {
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter at least 2 characters for your search input.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Searching for books
            boolean found = false;
            if (byBookOrStudent.equals("By Book")) {

                tempBookList.clear();

                for (int i = 0; i < books.size(); i++) {
                    Book b = books.get(i);
                    String title = b.getTitle().toLowerCase(); // Simplifying the word only

                    // If the title is found on search value and if the first letter of book title matches with search input, pick that book
                    // This to prevent conflict of books with similar titles like Basic Java and Java Script Essentials
                    
                    // OLD SEARCH CONDITION: title.contains(search.toLowerCase()) && title.charAt(0) == search.toLowerCase().charAt(0)
                    if (title.toLowerCase().contains(search.toLowerCase())) {
                        // Found book
                        tempBookList.add(b); // Add found books to temp array for display later
                        found = true;   
                        jTextArea1.setText(
                                "Book " + b.getTitle() + " found!\n" + 
                                "Press 'Display Book Information' to get details on Book Panel."
                        );
                        
                        // jButton16 is display book information, so it would make sense to disable jButton15 which is display student info
                        jButton16.setEnabled(true);
                        jButton15.setEnabled(false);
                        
                        break; // Stop the search because you already found one
                    }
                }
                if (!found) {
                        jTextArea1.setText("Book " + search + " not found!");
                }
            } else if (byBookOrStudent.equals("By Student")) {

                tempStudentList.clear();

                for (int i = 0; i < studentList.size(); i++) {
                    student s = studentList.get(i);
                    String name = s.getName().toLowerCase();

                    // OLD SEARCH CONDITION: name.contains(search.toLowerCase()) && name.charAt(0) == search.toLowerCase().charAt(0)
                    if (name.toLowerCase().contains(search.toLowerCase())) {
                        // Found student
                        tempStudentList.add(s); // Add found students to temp array for display later
                        found = true;      
                        jTextArea1.setText(
                                "Student " + s.getName() + " found!\n" +
                                "Press 'Display Student Information' to get details on Student Panel."
                        );

                        // jButton15 is display student information, so it would make sense to disable jButton16 which is display book info
                        jButton16.setEnabled(false);
                        jButton15.setEnabled(true);
                        break; // Stop the search because you already found one
                    }
                }
                if (!found) {
                        jTextArea1.setText("Student " + search + " not found!");

                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "An unexpected error occurred.",
                    "Unexpected Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton19ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton19ActionPerformed
        // TODO add your handling code here:
        jTextField9.setText("");
        jTextArea1.setText("");
        buttonGroup1.clearSelection();
        jButton16.setEnabled(true);
        jButton15.setEnabled(true);
        
        // Clear temp list before searching new book or student
        tempStudentList.clear();
        tempBookList.clear();
    }//GEN-LAST:event_jButton19ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
        // TODO add your handling code here:
        // Display result in the student panel
        if (!tempStudentList.isEmpty()) {
            student s = tempStudentList.get(0); // Show the searched student in the panel
            jTextField1.setText(s.getName()); // Update dynamically
            jTextField2.setText(s.getAdmNo());
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "No student to display. Please search for a student first.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_jButton15ActionPerformed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        // TODO add your handling code here:
        // Display result in the book panel
        if (!tempBookList.isEmpty()) {
            Book b = tempBookList.get(0); // Show the searched student in the panel
            jTextField3.setText(b.getTitle()); // Update dynamically
            jTextField4.setText(b.getAuthor());
            jTextField5.setText(String.valueOf(b.getISBN())); // Convert string to int
            jTextField6.setText(String.valueOf(b.getPrice())); // Convert string to double
            jTextField7.setText(b.getCategory());
            
            // Check and display book availablity is true or false
            if (b.getAvailable()) {
                jRadioButton3.setSelected(true);
                jRadioButton4.setSelected(false);
            } else {
                jRadioButton3.setSelected(false);
                jRadioButton4.setSelected(true);
            }
            
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "No book to display. Please search for a book first.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_jButton16ActionPerformed

    private void jButton20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton20ActionPerformed
        // TODO add your handling code here:
        // TODO add your handling code here:
        // Edit Book information
        String selectedBook = jTextField3.getText().trim();

        if (selectedBook.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Please enter a book title to update",
                    "Input",
                    JOptionPane.QUESTION_MESSAGE
            );
            return;
        }

        boolean found = false;

        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(selectedBook)) {
                String newTitle = jTextField3.getText().trim();
                String newAuthor = jTextField4.getText().trim();
                String newISBNStr = jTextField5.getText().trim();
                String newPriceStr = jTextField6.getText().trim();
                String newCategory = jTextField7.getText().trim();

                try {
                    int newISBN = Integer.parseInt(newISBNStr);
                    double newPrice = Double.parseDouble(newPriceStr);

                    // Ensure no ISBN duplicates among all other books except the current one
                    for (Book other : books) {
                        if (other != b && other.getISBN() == newISBN) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "ISBN already exists for another book. Please enter a unique ISBN.",
                                    "Duplicate ISBN",
                                    JOptionPane.ERROR_MESSAGE
                            );
                            return;
                        }
                    }

                    // Update book information
                    b.setTitle(newTitle);
                    b.setAuthor(newAuthor);
                    b.setISBN(newISBN);
                    b.setPrice(newPrice);
                    b.setCategory(newCategory);

                    found = true;
                    SoundUtils.playSound("/audioSoundEffect/success.wav"); // Sound effect
                    JOptionPane.showMessageDialog(
                            null,
                            "Book Updated Successful!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE // Use information message, not error
                    );

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please enter valid numeric values for ISBN and/or Price.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                break; // since book is found and updated, no need to continue looping
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(
                    null,
                    "Book not found. Please enter the correct book title to update.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_jButton20ActionPerformed

    private void jButton22ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton22ActionPerformed
        // TODO add your handling code here:
        // Testing if student is add. If table shows new student, it naturally mean student is added to array
        JScrollPane displayStudentTable = TableUtils.createStudentTable(studentList); 
        JFrame tableFrame = new JFrame("Student Table");
        tableFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Keeps your main app open
        tableFrame.getContentPane().add(displayStudentTable);
        tableFrame.setSize(600, 600);
        tableFrame.setVisible(true);  
    }//GEN-LAST:event_jButton22ActionPerformed

    private void jButton21ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton21ActionPerformed
        // TODO add your handling code here:
        // Testing if student is add. If table shows new student, it naturally mean student is added to array
        JScrollPane displayBookTable = TableUtils.createBookTable(books); 
        JFrame tableFrame = new JFrame("Book Table");
        tableFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Keeps your main app open
        tableFrame.getContentPane().add(displayBookTable);
        tableFrame.setSize(600, 600);
        tableFrame.setVisible(true);
    }//GEN-LAST:event_jButton21ActionPerformed

    private void jButton23ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton23ActionPerformed
        // TODO add your handling code here:
        // Popular Dashboard
        
        // Count categories and books inside it by using HashMap
        Map<String, Integer> categoryCount = new HashMap<>();
        // String is category, Integer is number of books related to the category
        
        // Find loaned books
        int loanedBookNo = 0;
        int availableBookNo = 0;
        
        // Loop through all books and count each category
        for (Book b : books) {
            String category = b.getCategory();
            if (categoryCount.containsKey(category)) {
                // Category already exists, increase the count
                categoryCount.put(category, categoryCount.get(category) + 1);
            } else {
                // First time seeing this category, start count at 1
                categoryCount.put(category, 1);
            }
            
            // Count books loaned and availablity
            if (!b.getAvailable()) {
                loanedBookNo++;
            } else if (b.getAvailable()) {
                availableBookNo++;
            }
        }
        
        // Populate the textarea
        StringBuilder result = new StringBuilder();
        for (Map.Entry<String, Integer> entry : categoryCount.entrySet()) {
            result.append(entry.getKey()).append(" (").append(entry.getValue()).append(" books)\n");
        }
        
        jTextArea2.setText(result.toString()); // Show category overview
        jLabel12.setText(String.valueOf(studentList.size())); // Show total amount of students
        jLabel17.setText(String.valueOf(books.size())); // Show total amount of books
        jLabel18.setText(String.valueOf(availableBookNo)); // Show available books
        jLabel19.setText(String.valueOf(loanedBookNo)); // Show loaned books
    }//GEN-LAST:event_jButton23ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(StudentAndBookManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentAndBookManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentAndBookManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentAndBookManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentAndBookManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton17;
    private javax.swing.JButton jButton18;
    private javax.swing.JButton jButton19;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton20;
    private javax.swing.JButton jButton21;
    private javax.swing.JButton jButton22;
    private javax.swing.JButton jButton23;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JRadioButton jRadioButton4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField9;
    // End of variables declaration//GEN-END:variables
}
