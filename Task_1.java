// Part (a) Write Java program that takes input an integer number and converts it into a  binary number   
// TEST CASES (1) 32 = 10000   (2)   27 = 11011    (3)  26 = 11010

import java.util.Scanner;

class BinaryNumber_1 {
        public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int num = input.nextInt();

        String binary = "" ; // 5 % 2 = 1 → "1"

        while(num > 0){
       int reminder = num % 2; // 1
       binary = reminder + binary; // % 2 = "last bit nikaalo" and / 2 = "number ko aage bhejo"

        num = num/2 ; // for next number use / "5/2 = 2" and "2/2 = 1" and "1/2 = 0 stop"
    }
        System.out.print("binary " + binary);
        }

}
    
