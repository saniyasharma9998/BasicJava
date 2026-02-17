package Basics2;
import java.util.Scanner;

class Solution {
    public void printNumber() {
        Scanner sc = new Scanner(System.in);
        
        int user = sc.nextInt();
        System.out.println(user);

    }

}
 class InputOutput {
     public static void main(String[] args) {
         Solution sol = new Solution();
        sol.printNumber();
    }
 }
