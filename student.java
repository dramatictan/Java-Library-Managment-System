    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CA2;

import java.util.ArrayList;

/**
 * @author Javier Tan Jia Ye
 * P2429618
 * DIT/FT/2A/04
 */
public class student {
    private String admNo = "";
    private String studName = "";
    ArrayList<String[]> bookLoan = new ArrayList<>();
    
    public String getName(){
        return studName;
    }  
    
    public void setName(String name) {
        this.studName = name;
    }
    
    public String getAdmNo(){
        return admNo;
    } 
    
        
    
    public student(String studName, String admNo){
        this.studName = studName;
        this.admNo = admNo;

    }   
    
    public void bookLoan(String[] input){
        this.bookLoan.add(input);
    }
    
    public void bookReturn(int input) {
        for (int i = 0; i < bookLoan.size(); i++) {
            String[] loan = bookLoan.get(i);
            if (loan[0].equals(input)) { 
                System.out.print(input);
                bookLoan.remove(i);
                break;
            }
        }
    }

    
    public ArrayList<String[]> loanStatus() {
        return bookLoan;
    }
}
