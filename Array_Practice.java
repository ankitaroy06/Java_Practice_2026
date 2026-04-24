import java.util.Scanner;
public class Array_Practice {
    public static void main(){
        Scanner sc= new Scanner(System.in);

        /* 1.Store multiple usernames.
        Description: Create an array of usernames and print all of them using a loop.*/
        /*String names[]= new String[5];
        int i=0;
        while(i<5){
            System.out.print("Enter name "+(i+1)+" : ");
            names[i]= sc.next();
            System.out.println();
            i++;
        }
        for (String n: names)
        System.out.print(n+" ;");*/

        /* 2. Find maximum value in array.
        Description: Given an array of numbers, find the largest value.*/
        /*int n[]= new int[5];
        int i=0, max;
        while(i<5){
            System.out.print("Enter number "+(i+1)+" : ");
            n[i]= sc.nextInt();
            System.out.println();
            i++;
        }
        max = n[0];
        for (i=1; i<5; i++){
            if (max<n[i])
                max= n[i];
        }
        System.out.println("Largest number: "+ max);*/

        /* 3. Check if element exists.
        Description: Check whether a specific value exists in an array.*/
        /*int n[]= {2,7,4,6,1,9};
        int i=0, flag, counter=0;
        System.out.println("Enter a number to search: ");
        flag= sc.nextInt();
        while(i<n.length){
            if (flag == n[i]){
                counter++;
            System.out.println("Search variable is available.");
            break;}
            i++;
        }
        if (counter==0)
            System.out.println("Search variable is not available.");*/

        /* 4. Count occurrences of an element. Description:
        Count how many times a value appears in an array.*/
        /*int n[]= {3,6,4,6,7,3,6,7,2,6,6,7};
        int i=0, var, flag=0;
        System.out.println("Enter a number to check the occurrences: ");
        var= sc.nextInt();
        while(i<n.length){
            if (var==n[i])
                flag++;
            i++;
        }
        if (flag==0)
            System.out.println("Number is not available ih the array.");
        else
            System.out.println("Occurrences of "+var+" is :"+flag);*/

        // 5. Reverse an array
        /*int n[]= {6,7,8,3,4,2,6,0,1,9};
        int i=0, j =n.length-1;
        int m[]= new int[j+1];

        while (i<n.length)
            m[j--]=n[i++];
        System.out.print("Original array : ");
        for (int x:n)
            System.out.print(x);
        System.out.println();
        System.out.print("Reversed array : ");
        for (int y:m)
            System.out.print(y);*/

        // 6. Compare two arrays. Check if two arrays are equal
        /* int a[]=new int[5];
        int b[]= new int[5];
        int i=0, flag=0;
        System.out.print("Enter 5 numbers for the first array : ");
        while (i<5)
            a[i++]=sc.nextInt();
        System.out.print("Enter 5 numbers for the second array : ");
        i=0;
        while (i<5)
            b[i++]=sc.nextInt();
        i=0;
        while(i<5){
            if (a[i]!=b[i]) {
                System.out.println("Arrays are not equal");
                break;
            }
            else{
                i++; flag++;
            }
        }
            if (flag==(a.length))
                System.out.println("Arrays are equal"); */

        // 9. Remove duplicates from array
        /*int a[]= new int[5];
        int b[]=new int[5];
        int i=0, var=0, j,k=0;
        System.out.print("Enter 5 for an array");
        while(i<5)
            a[i++]=sc.nextInt();
        //sorting the array
        for(i=0;i<4;i++){
            for (j=i+1;j<5;j++){
                if(a[i]>a[j]){
                var=a[i];
                a[i]=a[j];
                a[j]=var;}
            }
        }

        for (i=0;i<4;i++){
            for (j=i+1;j<5;j++){
              //  System.out.println("value of k: "+k);
                //System.out.println("value of var: "+var);
                if (a[j]!=a[i]){
                    b[k++]= a[i];
                    break;}
            }
        }
        b[k]=a[a.length-1];
        System.out.print("New array : ");
        for (int x: b)
            System.out.print(x+" ; ");*/
    }
}