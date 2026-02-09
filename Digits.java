/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.util.*;

/**
 *
 * @author alara
 */
public class Digits {
    
    public static int digitZero(int n){
        n = n % 10;
        return n;
    }
    public static int digitAt(int n, int i){
        if(i == 0){
            return n % 10;
        }
        else{
            return digitAt(n / 10, i - 1);
        }
    }
    public static int digitSumLargerThan(int n, int limit){
        
        int sum = 0;
        while(n > 0){
            if(n % 10 > limit){
                sum = sum + (n % 10);
                n = n /10;
            }
            else{
                n = n / 10;
            }
        }
           return sum; 
    }
        
    
    
    public static int digitCount(int n, int digit){
           
        int digit_count = 0;
        while(n > 0){
            if(n % 10 == digit){
                 digit_count++;
                 n = n / 10;
            }
            else{
                 n = n / 10;
           }
        }
           return digit_count;
    }
        
    public static int digitRemoveAt(int n, int i){
            int digit_count = 0;
            int n_backup = n;
            while(n > 0){ 
                n = n / 10;
                digit_count++;
            }
            n = n_backup;
            int [] digits = new int [digit_count];
         
            
            for(int a = 0; a < digits.length; a++){
                if(a != i){
                    digits[a]= digitAt(n,a);
                }
                
            }
            
            int result = 0;
            int index = 0;
            
            for(int c = 0; c < digits.length; c++){
                
                if(c != i){
                    result += (int)(digits[c]*(Math.pow(10, index)));
                    index ++;
                }
            }
            return result;
            
                        
    }
        
        public static int digitRemoveAll(int n, int dgt){
            int digit_count = 0;
            int n_backup = n;
            while(n > 0){ 
                n = n / 10;
                digit_count++;
            }
            n = n_backup;
            int [] digits = new int [digit_count];
            
            for(int a = 0; a < digits.length; a++){
                digits[a]= digitAt(n,a);
            }
            
            int result = 0;
            int index = 0;
          
            for(int c = 0; c < digits.length; c++){
                
                if(digits[c] != dgt){
                    result += (int)(digits[c]*(Math.pow(10, index)));
                    index ++;
                }
            }
            return result;
            
        }
        
        public static int randomNumber(int k){
             
           int [] numbers = new int [k];
           
           int result = 0;
           boolean check = false; // false = wrong
           
           while(check == false)
           {
               check = true;
               for(int i = 0; i < numbers.length; i++){
                    int random_digit = (int)(Math.random()*10);
                    numbers[i] = random_digit;
               }
               
               for(int a = 0; a <numbers.length; a++){

                   for(int b = 0; b < numbers.length; b++){
                       if(numbers[a] == numbers[b] && a != b){
                           check = false;
                       }
                   }                 
               }      
           }
               
               
            for(int c = 0; c < numbers.length; c++){
                
                result += (int)(numbers[c]*(Math.pow(10, c)));
            }
            
           
           return result;
                 
               
           }
               
               

        
        public static int reverse(int n){
            int digit_count = 0;
            int n_backup = n;
            while(n > 0){ 
                n = n / 10;
                digit_count++;
            }
            n = n_backup;
            int [] digits = new int [digit_count];
            
            
            for(int a = 0; a < digits.length; a++){
                digits[a]= digitAt(n,a);
            }
            
            int result = 0;
          
            for(int c = 0; c < digits.length; c++){
                
                result += (int)(digits[c]*(Math.pow(10, (digits.length-1)-c))); 

            } // for 89745, digits[1] = 4, digits.length = 5, 10*10*10*4 = 4000
            return result;
           
            
            
        }
        
        public static boolean isPalindrome(int n){
            boolean palindrome = true;
            if(reverse(n) == n){
                palindrome = true;
            } 
            else{
                palindrome = false;
            } 
            return palindrome;
        }
        
        public static int charDigitSum(String str){
            
            int sum = 0;
            int ascıı = 0;
            char character;
            for(int i = 0; i < str.length(); i++){
                character = str.charAt(i); 
                int a = (int)character; 
                sum += a;
            }
            return sum;
        }
        
        
        public static void main(String[] args) {
         
         System.out.println("Digits Library Menu: ");
         System.out.println("1. Least significant digit ");
         System.out.println("2. ith digit ");
         System.out.println("3. Sum of digits ");
         System.out.println("4. Count digits ");
         System.out.println("5. Remove digitK ");
         System.out.println("6. Remove digit with value ");
         System.out.println("7. Generate random number ");
         System.out.println("8. Reverse digits ");
         System.out.println("9. Check palindrome ");
         System.out.println("10. CharDigitSum ");
         System.out.println("11. Quit ");
         
         Scanner input = new Scanner(System.in);
         System.out.println("Choose action to perform: ");
         int act = input.nextInt();
         
         if(act == 1){
             System.out.println("Enter an integer to find the least significant digit: ");
             int N = input.nextInt();
             System.out.println("Least significant digit is " + digitZero(N));
         }
         else if(act == 2){
             System.out.println("Enter a number: ");
             int n = input.nextInt();
             System.out.println("Enter i-th digit: ");
             int i = input.nextInt();
             System.out.println(i + "-th digit is " + digitAt(n,i));
         }
         else if(act == 3){
             System.out.println("Enter a number to find digit sum: ");
             int n = input.nextInt();
             System.out.println("Enter a limit: ");
             int limit = input.nextInt();
             System.out.println("The sum of the digits that are larger than " + limit + " is " + digitSumLargerThan(n,limit));
         }
         else if(act == 4){
             System.out.println("Enter a number: ");
             int n = input.nextInt();
             System.out.println("Enter a digit: ");
             int digit = input.nextInt();
             System.out.println(digit + " occurs " + digitCount(n, digit)+ " times in " + n);
         } 
         else if(act == 5){
             System.out.println("Enter the number to remove digit: ");
             int n = input.nextInt();
             System.out.println("Enter the i-th digit: ");
             int i = input.nextInt();
             System.out.println("New number is " + digitRemoveAt(n,i));
             System.out.println("The " + i + "-th digit is removed from " + n);
         }
         else if(act == 6){
             System.out.println("Enter a number: ");
             int n = input.nextInt();
             System.out.println("Enter a digit to remove all of them in the number: ");
             int digit = input.nextInt();
             System.out.println("New number is " + digitRemoveAll(n,digit));
             System.out.println("All occurrences of " + digit + " in " + n + " are removed. ");
         }
         else if(act == 7){
             System.out.println("Enter the number of digits to generate random number: ");
             int n = input.nextInt();
             System.out.println("The number is " + randomNumber(n));
         }
         else if(act == 8){
             System.out.println("Enter the number to invert: ");
             int n = input.nextInt();
             System.out.println("Reverse is found as " + reverse(n));
         }
         else if(act == 9){
             System.out.println("Enter a number: ");
             int n = input.nextInt();
             if(isPalindrome(n)== true){
                 System.out.println("The number is a palindrome. ");
             }
             else{
                 System.out.println("The number is not a palindrome. ");
             }
         }
         else if(act == 10){
             System.out.println("Write a word to find the sum of the ASCII codes: ");
             String word = input.next();
             System.out.println("The sum of the digits is " + charDigitSum(word));
         }
         else{
             System.out.println("Ok, good bye.");
         }
         
         
         
         
         
         
         
         
         
         
         
         
    }
    
}
