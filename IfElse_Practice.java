import java.util.Scanner;
public class IfElse_Practice {
    public static void main(){
        Scanner sc = new Scanner(System.in);

        // 1. Write a program to check whether a given number is positive, negative, or zero.
        int num1;
        System.out.println("Enter a number to check: ");
        num1= sc.nextInt();
        if (num1>0)
            System.out.println("Positive");
        else if (num1<0)
            System.out.println("Negative");
        else
            System.out.println("Zero");

        // 2.Find the largest among three numbers using if-else.
        /* int a, b, c;
        System.out.println("Enter 1st number");
        a= sc.nextInt();
        System.out.println("Enter 2nd number");
        b= sc.nextInt();
        System.out.println("Enter 3rd number");
        c= sc.nextInt();
        if(a>b && a>c)
            System.out.println("Largest number: "+ a);
        else if(b>a && b>c)
            System.out.println("Largest number: "+ b);
        else
            System.out.println("Largest number: "+ c); */

        // 3. Determine if a number is even or odd.
        /* int a;
        System.out.println("Enter a number: ");
        a= sc.nextInt();
        if (a%2==0)
            System.out.println("Even");
        else
            System.out.println("Odd"); */

        // 4. Check whether a given year is a leap year.
        /*int year;
        System.out.println("Enter a year: ");
        year = sc.nextInt();
        if(year%4==0){
            if (year%100==0 && year%400!=0)
                System.out.println("Not a Leap Year");
            else
                System.out.println("Leap Year");
        }
        else
            System.out.println("Not a Leap Year");*/

        // 5. Check if a given character is a vowel or consonant.
        /*char var;
        System.out.println("Enter a character: ");
        var= Character.toLowerCase(sc.next().charAt(0));
        if (var=='a' || var=='e' || var=='i' || var=='o' || var=='u')
            System.out.println("Vowel");
        else
            System.out.println("Consonant");*/

        // 6. Check if a number is divisible by both 3 and 5.
        /*int num;
        System.out.println("Enter a number: ");
        num= sc.nextInt();
        if (num%3==0 && num%5==0)
            System.out.println("Divisible by 3 & 5");
        else
            System.out.println("Not divisible by both 3 & 5");*/

        // 7. Check if three angles can form a triangle (sum = 180).
        /*int a, b,c;
        System.out.println("Enter 1st angle");
        a=sc.nextInt();
        System.out.println("Enter 2nd angle");
        b=sc.nextInt();
        System.out.println("Enter 3rd angle");
        c=sc.nextInt();
        if (a+b+c==180)
            System.out.println("Triangle");
        else
            System.out.println("Not a Triangle"); */
    }
}
