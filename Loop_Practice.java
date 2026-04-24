import java.util.Scanner;
public class Loop_Practice {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        // 1. Print numbers from 1 to 10
        /*int num=1;
        while (num<=10){
            System.out.print(num+" "); num++;}*/

        // 2.Print even numbers between 1 and 10
        /*int num=1;
        while (num<=10){
            if (num%2!=0)
                System.out.print(num+" "); num++;
        }*/

        // 3. Count digits in a number
        /* int num, digit=0;
        System.out.println("Enter a number: ");
        num=sc.nextInt();
        do{
            digit++;
            num=num/10;
        }while(num>0);
        System.out.println("Total number of digits: "+ digit);*/

        // 4. Reverse a number (this logic only works if the number is not starting or ending with 0's)
        /*int num1, num2=0;
        System.out.print("Enter a number to reverse: ");
        num1=sc.nextInt();
        do{
            num2=num2*10 + (num1%10);
            num1=num1/10;
        }while (num1>0);
        System.out.println("Reversed number: "+ num2);*/


    }
}
