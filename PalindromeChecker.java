import java.util.Scanner;
public class PalindromeChecker {
   

    public static void Ispalindrome(String str)
    {
        String rev="";
        for(int i=str.length()-1;i>=0;i--)
        {
            rev=rev+str.charAt(i);
        }
      
        if(str.equals(rev))
        {
            System.out.println(str+" is palindrome string");
        }
        else{
            System.out.println(str+" is not a palindrome string");
        }

    }
   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any string");
        String str=sc.nextLine();
        str=str.toLowerCase();
        Ispalindrome(str);
        
       
    }


}