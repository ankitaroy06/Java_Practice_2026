import java.sql.SQLOutput;
import java.util.Locale;
import java.util.Scanner;
public class String_Practice {
    public static void main(){
        Scanner sc= new Scanner(System.in);

        //1. Reverse a String
        /*System.out.print("Enter a string to reverse : ");
        String str= sc.nextLine(), str1="";
        int i;
        for (i=str.length()-1;i>=0;i--)
            str1 +=str.charAt(i);
        System.out.println("Reversed string : "+ str1);*/

        // 2. Check Palindrome String
        /*System.out.print("Enter a string to check Palindrome: ");
        String str= sc.nextLine(), str1="";
        for (int i=str.length()-1;i>=0;i--)
            str1 += str.charAt(i);
        if(str.equals(str1))
            System.out.println("Palindrome String");
        else
            System.out.println("Not a Palindrome String"); */

        // 3. Count Vowels and Consonants
        /*System.out.print("Enter a string to count vowel and consonants : ");
        String str= sc.nextLine().toLowerCase(), str1="";
        str = str.replace(" ", "");
        int i, v=0,c=0, n=0; char ch;
        for (i=0;i<str.length();i++){
            ch=str.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
                v++;
            else {
                if (Character.isDigit(ch))
                    n++;
                else
                    c++;
            }
        }
        System.out.println("Total number of vowels: "+v+"; Total number of consonants: "+c+ "; Total number of Digits: "+n );*/

        // 4. Extract Numbers from String
        /*System.out.print("Enter a string to extract the numbers: ");
        String str= sc.nextLine(), str1="";
        int i;
        for(i=0;i<str.length();i++){
            if (Character.isDigit(str.charAt(i))){
                str1 += str.charAt(i);
            }
        }
        System.out.println("Extracted Digits : "+ str1);*/

    }
}
