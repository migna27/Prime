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
    
     String text = value.replaceAll("\\s+", ""); // Elimina todos los espacios
    String palindrome = text.toUpperCase();
    String reversed = new StringBuilder(palindrome).reverse().toString();
     if(palindrome == reversed){
     return true;
     } else{
     return false;
     }
    
}
}
