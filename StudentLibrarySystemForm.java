package CA2;

import CA2.Book;
import static CA2.startMenuForm.books;
import static CA2.startMenuForm.studentList;
import java.awt.Color;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Javier Tan Jia Ye
 * P2429618
 * DIT/FT/2A/04
 */
public class StudentLibrarySystemForm extends javax.swing.JFrame {
    private int currentIndexStudent = 0; 
    private int currentIndexBook = 0;
    private int start = 0;
    int IBSN=0;
    ArrayList<String[]> loans;
    private Color bgColor = Color.WHITE;
    private Color textColor = Color.BLACK;
    
    /**
     * Creates new form form
     */
    public StudentLibrarySystemForm() {
        initComponents();
        //      settings config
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
                    
                    tb = (TitledBorder) jPanel2.getBorder();
                    tb.setTitleColor(textColor); 
                    tb.setBorder(new LineBorder(textColor));
                    jPanel2.repaint();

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
        }else{
            studentNavigation(0); 
        }
    }

    
    public void studentNavigation(int index) {
        if (index >= 0 && index < studentList.size()) {
            student s = studentList.get(index);
            jTextField1.setText(s.getName());
            jTextField2.setText(s.getAdmNo());
            
            loans = s.loanStatus();
        } 
        
        if (jPanel1.getBorder() instanceof javax.swing.border.TitledBorder) {
            javax.swing.border.TitledBorder border = (javax.swing.border.TitledBorder) jPanel1.getBorder();
            border.setTitle(" Student " + (index + 1) + " of " + studentList.size()+"  ");
            jPanel1.repaint();
        }
        
        if (jPanel3.getBorder() instanceof javax.swing.border.TitledBorder) {
            javax.swing.border.TitledBorder border = (javax.swing.border.TitledBorder) jPanel3.getBorder();
            border.setTitle(" Book 1 of " + loans.size()+"  ");
            jPanel3.repaint();
        }
        
        bookNavigation(0);
    }
    
    private void bookNavigation(int index) {
        student q = studentList.get(currentIndexStudent);
        loans = q.loanStatus();

        if (index >= 0 && index < loans.size()) {
            try {
                String[] loanRecord = loans.get(index);
                String isbnStr = loanRecord[0];
                if (isbnStr != null) {
                    IBSN = Integer.parseInt(isbnStr);
                    Book s = findBookByISBN(IBSN);

                    jTextField4.setText(s.getTitle());
                    jTextField5.setText(s.getAuthor());
                    jTextField6.setText(String.valueOf(s.getISBN()));
                    jTextField7.setText(s.getAvailable() ? "Available" : "Not Available");
                } else {
                    jTextField4.setText("Unknown Book");
                    jTextField5.setText("");
                    jTextField6.setText(isbnStr);
                    jTextField7.setText("");
                }
            } catch (IndexOutOfBoundsException e) {
                jTextField4.setText("");
                jTextField5.setText("");
                jTextField6.setText("");
                jTextField7.setText("");
            }
        } else {
            // No books available, clear all fields
            jTextField4.setText("");
            jTextField5.setText("");
            jTextField6.setText("");
            jTextField7.setText("");
        }
        
        if (jPanel3.getBorder() instanceof javax.swing.border.TitledBorder) {
            javax.swing.border.TitledBorder border = (javax.swing.border.TitledBorder) jPanel3.getBorder();
            border.setTitle(" Book " + (index+1) + " of " + loans.size()+"  ");
            jPanel3.repaint();
        }
        
        updateNavigationButtons();
    }
    
    private Book findBookByISBN(int isbn) {
        for (Book book : books) {
            if (book.getISBN() == isbn) {
                return book; 
            }
        }
        return null;
    }
    
    private void updateNavigationButtons() {
//      student
        jButton1.setEnabled(currentIndexStudent > 0); // First 
        jButton2.setEnabled(currentIndexStudent > 0); // Previous
        jButton3.setEnabled(currentIndexStudent < studentList.size() - 1); // Last
        jButton4.setEnabled(currentIndexStudent < studentList.size() - 1); // Next
        
//      book
        jButton7.setEnabled(currentIndexBook > 0); // First 
        jButton8.setEnabled(currentIndexBook > 0); // Previous
        jButton9.setEnabled(currentIndexBook < loans.size() - 1); // Last
        jButton10.setEnabled(currentIndexBook < loans.size() - 1); // Next
        jButton11.setEnabled(loans.size()!=0); // return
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
        jLabel9 = new javax.swing.JLabel();
        jButton12 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jTextField3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();

        jLabel9.setText("jLabel9");

        jButton12.setText("jButton12");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setFocusable(false);

        jLabel1.setBackground(new java.awt.Color(255, 51, 51));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("   Student Library System");
        jLabel1.setOpaque(true);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153), 2), "  Student   ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP));
        jPanel1.setOpaque(false);

        jLabel2.setText("Name:");

        jLabel3.setText("Student ID:");

        jButton1.setText("   First   ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText(" Previous ");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("   Next   ");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("   Last   ");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("Display Student Information");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton4))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3)
                    .addComponent(jButton4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153), 2), "  Search  ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP));
        jPanel2.setOpaque(false);

        buttonGroup1.add(jRadioButton1);
        jRadioButton1.setText("students");

        buttonGroup1.add(jRadioButton2);
        jRadioButton2.setText("book");

        jLabel4.setText("Search result:");

        jButton6.setText("  Search  ");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jTextArea1.setEditable(false);
        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jTextArea1.setAutoscrolls(false);
        jTextArea1.setEnabled(false);
        jScrollPane1.setViewportView(jTextArea1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jRadioButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jRadioButton2))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton6)))
                        .addGap(0, 103, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton2)
                    .addComponent(jRadioButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton6))
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1)
                .addContainerGap())
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153), 2), "  Books  "));
        jPanel3.setOpaque(false);

        jLabel6.setText("Author");

        jLabel5.setText("Title:");

        jLabel7.setText("ISBN:");

        jLabel8.setText("Available:");

        jButton7.setText("   First   ");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setText(" Previous ");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton9.setText("   Next   ");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton10.setText("   Last   ");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        jButton11.setText("Return Book");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });

        jButton13.setText("Borrow Book");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel5))
                        .addGap(6, 6, 6)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTextField6, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField5, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField4, javax.swing.GroupLayout.Alignment.LEADING)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jButton11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jButton7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton8)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jButton9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton10)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(jButton13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField7)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton7)
                    .addComponent(jButton8)
                    .addComponent(jButton9)
                    .addComponent(jButton10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton13, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                    .addComponent(jButton11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jButton14.setText("Exit");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(17, 17, 17))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
//  exit
    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        // TODO add your handling code here:
        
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

//  Student first
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        currentIndexStudent = 0;
        studentNavigation(currentIndexStudent);
        updateNavigationButtons();
        currentIndexBook = 0;
    }//GEN-LAST:event_jButton1ActionPerformed
//  Student last
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        currentIndexStudent = studentList.size() - 1;
        studentNavigation(currentIndexStudent);
        updateNavigationButtons();
        currentIndexBook = 0;
    }//GEN-LAST:event_jButton4ActionPerformed
//  Student prev
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        currentIndexStudent--;
        studentNavigation(currentIndexStudent);
        updateNavigationButtons();
        currentIndexBook = 0;
    }//GEN-LAST:event_jButton2ActionPerformed
//  Student next
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        currentIndexStudent++;
        studentNavigation(currentIndexStudent);
        updateNavigationButtons();
        currentIndexBook = 0;
    }//GEN-LAST:event_jButton3ActionPerformed
//  display student info
    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        JScrollPane displayStudentTable = TableUtils.createStudentTable(studentList); 
        JFrame tableFrame = new JFrame("Student Table");
        tableFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Keeps your main app open
        tableFrame.getContentPane().add(displayStudentTable);
        tableFrame.setSize(400, 300);
        tableFrame.setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    
//  book first
    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        currentIndexBook = 0;
        bookNavigation(currentIndexBook);
        updateNavigationButtons();
    }//GEN-LAST:event_jButton7ActionPerformed
//  book prev
    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        currentIndexBook--;
        bookNavigation(currentIndexBook);
        updateNavigationButtons();
    }//GEN-LAST:event_jButton8ActionPerformed
//  book next
    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
        currentIndexBook++;
        bookNavigation(currentIndexBook);
        updateNavigationButtons();
    }//GEN-LAST:event_jButton9ActionPerformed
//  book last
    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        // TODO add your handling code here:
        currentIndexBook = loans.size() - 1;
        bookNavigation(currentIndexBook);
        updateNavigationButtons();
    }//GEN-LAST:event_jButton10ActionPerformed
//  book return
    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        // TODO add your handling code here:
        if (currentIndexStudent >= 0 && currentIndexStudent < studentList.size()) {
            student s = studentList.get(currentIndexStudent);
            ArrayList<String[]> loanList = s.loanStatus();

            for (int i = 0; i < loanList.size(); i++) {
                String[] loan = loanList.get(i);
                int loanISBN = Integer.parseInt(loan[0]);
                if (loanISBN == IBSN) {
                    loanList.remove(i);
                    s.bookReturn(IBSN);
                    
                    for (int a = 0; a < books.size(); a++){
                        Book e = books.get(a);
                        if (e.getISBN() == IBSN){
                            e.setAvailable(true);
                            break;
                        }
                    }
                }
            }

            loans = s.loanStatus();
            currentIndexBook = 0;

            if (!loans.isEmpty()) {
                bookNavigation(currentIndexBook);
            } else {
                jTextField4.setText("");
                jTextField5.setText("");
                jTextField6.setText("");
                jTextField7.setText("");
                updateNavigationButtons();
            }

            if (jPanel3.getBorder() instanceof javax.swing.border.TitledBorder) {
                javax.swing.border.TitledBorder border = (javax.swing.border.TitledBorder) jPanel3.getBorder();
                border.setTitle(" Book 1 of " + loans.size() + "  ");
                jPanel3.repaint();
            }

            updateNavigationButtons();
        }
    }//GEN-LAST:event_jButton11ActionPerformed
//  book borrow
    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        // TODO add your handling code here:
        student s = studentList.get(currentIndexStudent);
        String[] columnNames = {"Title", "Author", "Category"};

        int rows = 0;
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i); 
            boolean alreadyLoaned = false;

            for (String[] loan : loans) {
                if (Integer.toString(b.getISBN()).equals(loan[0])) {
                    alreadyLoaned = true;
                    break;
                }
            }
            if (b.getAvailable() && !alreadyLoaned) {
                rows++;
            }
        }

        String[][] tableBookData = new String[rows][columnNames.length];
        int rowIndex = 0;

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i); 
            boolean alreadyLoaned = false;
            for (String[] loan : loans) {
                if (Integer.toString(b.getISBN()).equals(loan[0])) {
                    alreadyLoaned = true;
                    break;
                }
            }
            if (b.getAvailable() && !alreadyLoaned) {
                tableBookData[rowIndex][0] = b.getTitle(); 
                tableBookData[rowIndex][1] = b.getAuthor();
                tableBookData[rowIndex][2] = b.getCategory();
                rowIndex++;                
            }
        }
        JTable table = new JTable(tableBookData, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        
//      Instructions first then show table
        JOptionPane.showMessageDialog(
            null,
            "Select a row, then press OK to loan book",
            "Student Library System",
            JOptionPane.INFORMATION_MESSAGE
        );

        JOptionPane.showMessageDialog(
            null,
            scrollPane,
            "Mini Library System - Booking System",
            JOptionPane.INFORMATION_MESSAGE
        );
        
//      get selected row through magical means
//      https://codingtechroom.com/question/java-jtable-selected-row-data
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0 || selectedRow >= tableBookData.length) {
            JOptionPane.showMessageDialog(
                null,
                "No books selected.",
                "Student Library System",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }else{
            int columnIndex = 0;
            Object data = table.getValueAt(selectedRow, 0);
            LocalDate today = LocalDate.now();
            SoundUtils.playSound("/audioSoundEffect/success.wav");
            JOptionPane.showMessageDialog(
                null,
                "Book loaned: "+ data +"\nDate: " + today,
                "Student Library System",
                JOptionPane.INFORMATION_MESSAGE
            );
            String selectedTitle = data.toString();
            Book selectedBook = null;

            for (Book b : books) {
                if (b.getTitle().equals(selectedTitle)) {
                    selectedBook = b;
                    break;
                }
            }

            if (selectedBook != null) {
                String[] loanInfo = {
                    Integer.toString(selectedBook.getISBN()), 
                    today.toString()
                };
                s.bookLoan(loanInfo);
                selectedBook.setAvailable(false);
            }
        }

        bookNavigation(0);
    }//GEN-LAST:event_jButton13ActionPerformed

//  search
    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        String search = jTextField3.getText();
        String searchBy=null;
        String result="";
        
        if (jRadioButton1.isSelected()){
            for (student s : studentList) {
                if(s.getName().toLowerCase().contains(search.toLowerCase())){
                    result+=(s.getName() + " (" + s.getAdmNo() + ")\n");
                    ArrayList<String[]> loans = s.loanStatus();
                    if (loans.isEmpty() || (loans.size() == 1 && loans.get(0).length == 0)) {
                        result+=("  - nil\n");
                        continue;
                    }
                    for (String[] loan : loans) {
                        result+=("  - " + loan[0] + " (Date: " + loan[1] + ")\n");
                    }
                }
            }        
        }else if(jRadioButton2.isSelected()){
            for (Book a : books) {
                if(a.getTitle().toLowerCase().contains(search.toLowerCase())){
                    result+=(a.getTitle() + " (" + a.getAuthor() + ")\n");
                }
            }
        }else{
            JOptionPane.showMessageDialog(
            null,
            "Please select a search type",
            "Error",
            JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        


        
        
        
        jTextArea1.setText(result);
    }//GEN-LAST:event_jButton6ActionPerformed

    
    
    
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
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(StudentLibrarySystemForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StudentLibrarySystemForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StudentLibrarySystemForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StudentLibrarySystemForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                StudentLibrarySystemForm form = new StudentLibrarySystemForm();
                form.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    // End of variables declaration//GEN-END:variables
}




