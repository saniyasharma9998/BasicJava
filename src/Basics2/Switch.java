package Basics2;
import java.util.Scanner;

public class Switch {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your day:");
        int day = sc.nextInt();
        switch (day){
            case 1:
                System.out.println("Today is Sunday");
                break;
            case 2:
                System.out.println("Today is Monday");
                break;
            case 3:
                System.out.println("Today is Tuesday");
                break;
            case 4:
                System.out.println("Today is Wednesday");
                break;
            case 5:
                System.out.println("Today is Thursday");
                break;
            case 6:
                System.out.println("Today is friday");
                break;
            case 7:
                System.out.println("Today is Saturday");
            default:
                System.out.println("you entered invalid day");

        }

    }
}
