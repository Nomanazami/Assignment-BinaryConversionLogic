//Part (c) Write user defined Java functions to carry out calculation as mentioned in Part (a).
// This function should take an integer number as parameter, calculates its binary representation,
// stores these bits in a string and returns that string (that has its binary digit representation) as return value


import java.util.Scanner;

class BinaryNumber_3 {

    // Function jo integer le aur binary string return kare
    public static String decimalToBinary(int num) {

        String binary = ""; // empty string for storing result

        // Loop until number becomes 0
        while (num > 0) {
            int remainder = num % 2;       // get last binary digit
            binary = remainder + binary;   // add in reverse order
            num = num / 2;                // reduce number
        }

        return binary; // final binary string
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int number = input.nextInt();

    // Function call
        String result = decimalToBinary(number);

    // Output
        System.out.println("Binary: " + result);
    }
}