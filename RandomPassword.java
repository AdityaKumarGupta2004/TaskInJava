import java.util.Scanner;
import java.util.Random;;
public class RandomPassword {
         public static void Random(int len)
         {
            String pass="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890!@#$^&*";
            char word[]=pass.toCharArray();
            char random[]=new char[len];
            Random rd=new Random();
            System.out.print("Your random password of length "+len+" is:");
            for(int i=0;i<len;i++)
            {
                   random[i]=word[rd.nextInt(pass.length())];
                   System.out.print(random[i]);
            }
            
            
         }


    public static void main(String[] args) {
        System.out.println("Random Password Generator");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Length of the password");
        int len=sc.nextInt();
        Random(len);
    }
}