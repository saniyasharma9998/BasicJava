package Basics2;

import java.util.Scanner;

class San {
    void grade() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num>=90) {
            System.out.println("Grade A");

        }
        else if(num>=70) {
            System.out.println("Grade B");
        }
        else if(num>=50) {
            System.out.println("Grade C");
        }
        else if(num>=35) {
            System.out.println("Grade D");

        }
        else {
            System.out.println("Fail");
        }

    }

}

class Grade {
    public static void main(String[] args){
        San s = new San();
        s.grade();
    }

}

