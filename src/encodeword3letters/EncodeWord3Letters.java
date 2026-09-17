/*Contributor 07/08/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package encodeword3letters;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class EncodeWord3Letters {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          String word = JOptionPane.showInputDialog ("Input any word").toUpperCase();
         String temp1 = "", temp2 = "";
         if (word.length() > 3)
            temp1 = word.substring(3) + word.substring(0,3);
         else {
            for (int i = word.length()-1 ; i >= 0; i--)
               temp1 = temp1 + word.charAt (i);   
         }
         
         //the word must be encoded AFTER the if statement since it must be done regardless of the number of letters in the word
         for (int i = 0 ; i < word.length(); i++)
         {
            
            char ch = temp1.charAt(i);
            if (ch == 'Z')
                ch = 'A';
            else
                ch++;
            temp2= temp2+ ch;
         }
      
         System.out.println ("The word is " + temp2);
    }
    
}
