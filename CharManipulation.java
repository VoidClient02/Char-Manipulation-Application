
package charmanipulation;

import java.util.Scanner;


public class CharManipulation {
    
    public static boolean isCharacterALetter(char ch){
     if(Character.isLetter(ch))
     {
         return true;
     }else{
         return false;
     }    
    }
    
    public static boolean isCharacterADigit(char chara){
     if(Character.isDigit(chara))
      {  
          return true;
      }else{
         return false;
      }
      
    }
    
    public static int incrementCounter(boolean val, int counter){
        if(val)
        {
            counter++;
        } 
        return counter++;
    }
    
    public static void display(int letterCounter, int numCounter){
        System.out.println("Number of letters entered:" + letterCounter);
        System.out.println("Number of digits entered:" + numCounter);
    }
    
    public static void main(String[] args) {
     //scanner
     Scanner sc = new Scanner(System.in);
     //variables   
     int counterNum = 0,counterLetter = 0;   
     char ch;
        System.out.print("Enter a character(or enter *, to exit):");
        ch = sc.next().charAt(0);
     
     while(ch != '*'){
         
       boolean isLetter = isCharacterALetter(ch);  
       boolean isDigit = isCharacterADigit(ch);
       
       counterLetter = incrementCounter(isLetter, counterLetter);
       counterNum = incrementCounter(isDigit, counterNum);
       
     }
     
     display(counterLetter, counterNum);
    }
    
}
