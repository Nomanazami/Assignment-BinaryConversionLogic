//Part (b) Write user defined Java functions to carry out calculation as mentioned in Part (a).
//  This function should take an integer number as parameter, calculates its binary representation,
//  stores it in an integer array and returns that array of integers (that contains its binary digits) as return value.

import java.util.Scanner;

class BinaryNumber_2 {

    // Function jo integer le aur binary array return kare
    public static int[] decimalToBinary(int num) {

        int[] binary = new int[32]; // max 32 bits
        int i = 0;

        while (num > 0) {
            binary[i] = num % 2;  // remainder store
            num = num / 2;        // number update
            i++;
        }

        // reverse order me new array banayenge
        int[] result = new int[i];
        for (int j = 0; j < i; j++) {
            result[j] = binary[i - j - 1];
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int num = input.nextInt();

        int[] ans = decimalToBinary(num);// fn ka arg

        System.out.print("Binary: ");
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]);
        }
    }
}