/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package q;

import java.util.Locale;
import java.util.Scanner;






	
	public class PasswordServices {
	public static void main(String[] args) { 
            Scanner input = new Scanner(System.in).useLocale(Locale.US);
        System.out.println("Welcome to our password services project \n");
        
        do{
            
            System.out.println("\n1.To generate passwords, please enter  ");
            System.out.println("2.To check strength of your password,please enter   ");
            System.out.println("3.To generate passwords and check their strenghts,please enter ");
            System.out.println("0.To exit the program, please enter ");
            
            int user = input.nextInt(); 
            input.nextLine(); 
            String[] passwords;
                
            switch (user) {
               case 0: 
                   System.out.println("Program ended");
                   System.exit(0);
              
               case 1:
                  System.out.println("Enter the password length:");
                  double len = input.nextDouble();
                  if (len==0)
                       System.out.println("The length does not have to be zero");
                  else if (len<0)
                       System.out.println("Length must be a positive integer");
                  else if(len%1!=0)
                       System.out.println("Length must be a positive integer");
                  else {
                  passwords = generatePasswords(len);
                  printPasswords(passwords); 
                  }
                  continue;
              
               case 2:
                  System.out.println("Enter your password:");
                  String s = input.nextLine();
                  int score = checkStrength(s);
                  printStrength(score);
                  continue;
                 
            
               case 3:
                   System.out.println("Enter the password length:");
                    int x = input.nextInt();
                    passwords = generatePasswords(x);
                    int[] scores = new int[3] ;
                    scores[0]=checkStrength(passwords[0]);
                    scores[1]=checkStrength(passwords[1]);
                    scores[2]=checkStrength(passwords[2]) ;
                    printPasswords(passwords,scores);
                    continue;
                    
            
               default: 
                System.out.println("Errors: invalid status");
                continue; 
        
        }
        } while(true);
     
    }
    
    
    public static String[] generatePasswords(double len) {
        
     String possibleCharacters = "0123456789AaBbCcDdEeFfGgHhIiJjKkLlMmNnOoPpQqRrSsTtUuVvWwXxYyZz^&()!@#$%*()_-";
        String[] passwords = new String[3];

        for (int i = 0; i < 3; i++) { 
            String password = "";
            for (int j = 0; j < len; j++) {
                int passNumber = (int) (Math.random() * possibleCharacters.length());
                password += (possibleCharacters.charAt(passNumber)); 
            }
            passwords[i] = password;
            
        }
        return passwords;
    }
    
    public static void printPasswords(String[] passwords){
        
            System.out.println("Generated Passwords:");
        for (int i = 0; i < passwords.length; i++) {
            System.out.println("Password " + (i + 1) + ": " + passwords[i]);
        }

    }
   
     public static void printPasswords(String[] passwords, int[] scores){
		
              System.out.println("Generated Passwords:\n");
              
           for (int i = 0; i < passwords.length; i++) {
               System.out.print("Password " + (i + 1) + ": " + passwords[i]+"    ");
               
              printStrength(scores[i]);
              
             }
            
    }
    public static int checkStrength(String s){
        
      int passwordLenght = s.length();

      int length=0,digit=0,upperLitter=0,lowerLitter=0,sympols=0;
      
    
      
           for (int i =0;i<s.length();i++){
                char a = s.charAt(i);
                  if (passwordLenght>=8){
                     length=1;   }
                   if (a>='0'&& a<='9'){
                     digit=1;    }
                   if (a>='A'&& a<='Z'){
                     upperLitter=1; }
                   if (a>='a'&& a<='z'){
                     lowerLitter=1; }
                   if (a>='!'&& a<='/'||a>=':'&& a<='@'){
                     sympols=1;   }
                   
                 }      
                
                int result = length+digit+upperLitter+lowerLitter+sympols;
                
                return result  ;      
            }
        
        public static void printStrength(int score) {
        
            if (score==0)
               System.out.println("This password is not secure at all!");
           else if (score ==1||score ==2)
                System.out.println("The password is weak and easy to guess, it is better to change it\n");
           else if (score ==3)
                System.out.println("Password is acceptable, try to make it stronger\n");
           else  if (score ==4)
                System.out.println("The password is good, but there are stronger options.\n");
            else 
                System.out.println("The password is very strong, you are in the safe line\n");
           
        
        }
        
       }


	


