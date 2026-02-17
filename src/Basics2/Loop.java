package Basics2;
import java.util.Scanner;

public class Loop {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int sum = 0;

        for(int i=1; i<=n; i++) {
            sum = sum + i;
        }
            System.out.println(sum);


        int i=0;
        while(i<=5) {
            System.out.println("My name is Saniya");
            i++;

        }
        int a=1;
        do {
            System.out.println("Hey!! Good morning");
            a++;
        } while (a<=5);
    }
}
