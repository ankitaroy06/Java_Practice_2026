import java.util.Scanner;
public class SwitchCase_Practice {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        /* 1. Browser Launch Selection
        Description:
        Write a program using switch-case to launch different browsers based on input:
        "chrome" → launch Chrome
        "firefox" → launch Firefox
        "edge" → launch Edge*/
        System.out.println("Enter a browser of your choice, chrome, firefox, edge: ");
        String browser= sc.next().toLowerCase();
        switch (browser) {
            case "chrome":
                System.out.println("User choice is CHROME");
                break;
            case "firefox":
                System.out.println("User choice is FIREFOX");
                break;
            case "edge":
                System.out.println("User choice is EDGE");
                break;
            default:
                System.out.println("Invalid choice");
        }

    }
}
/*Browser Launch Selection

Description:
Write a program using switch-case to launch different browsers based on input:

"chrome" → launch Chrome
"firefox" → launch Firefox
"edge" → launch Edge

👉 What interviewer tests:

Real Selenium usage
Clean alternative to multiple if-else
Handling invalid input (default case)
2. Environment-Based URL Selection

Description:
Use switch-case to select URL based on environment:

"QA" → qa.example.com
"UAT" → uat.example.com
"PROD" → prod.example.com

👉 What interviewer tests:

Framework-level thinking
Config-based execution
Use of default for unknown environment
3. Test Result Status Handling

Description:
Based on test result status, print message:

"PASS" → “Test Passed Successfully”
"FAIL" → “Test Failed”
"SKIP" → “Test Skipped”*/