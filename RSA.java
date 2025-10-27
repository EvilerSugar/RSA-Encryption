
import java.util.Scanner;
public class RSA{
      
   static final int p = 23; 
   static final int q = 31;
   static final int n = 713; 
   static final int phi = 660;
   static final int e = 29;
   static final int d = 569; 
   
   //encrypt a single char
   public static int encryptChar(char c){
      int m=(int)c; //get char and turn to int 
      return modPow(m,e,n); 
      } 
      
   //decrypt a single char 
   public static char decryptChar(int num){
      int m=modPow(num,d,n);
      return(char)m;
      }
      
    
    public static int modPow(int base, int exp, int mod){
      long result = 1; 
      long b = base%mod;
      for(int i = 0; i<exp;i++){
         result =(result*b)%mod; 
         }
         return(int)result; 
         }
    
    public static void main (String[]args){
    Scanner keyboard = new Scanner (System.in);
    
    System.out.println("enter message"); 
    String message = keyboard.nextLine();
    
    System.out.println("\nClear Text Message");
    System.out.println(message);
    
    System.out.println("\nEncrypted Message");
    int[] encrypted = new int [message.length()]; 
    for(int i = 0; i<message.length();i++){
      encrypted[i] = encryptChar(message.charAt(i));
      System.out.print(encrypted[i]+ " "); 
      }
      
      System.out.println("\n\nDecrypted Message");
        StringBuilder decrypted = new StringBuilder();
        for (int c : encrypted) {
            decrypted.append(decryptChar(c));
        }
        System.out.println(decrypted.toString());

       keyboard.close();

   
    
   
   }
   
   }
   