/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itsom.prime.bussiness;

/**
 *
 * @author gosva
 */
public class Palindrome {
    
public static boolean isPalindrome(String value){
    
     String text = value.replaceAll(" ", ""); // Elimina todos los espacios
    String palindrome = text.toUpperCase();
    String reversed = new StringBuilder(palindrome).reverse().toString();
    // aqui netbeats sugirio la declaracion asi
    //declaracion inicial if(palindrome == reversed);
     if(palindrome == null ? reversed == null : palindrome.equals(reversed)){
     return true;
     } else{
     return false;
     }
    
}
}
