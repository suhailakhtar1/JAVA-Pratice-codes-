import java.util.Scanner;

public class Main {

    public static int getSum(int base, int number1, int number2) { // create a function
        int returnValue = 0;    // function return type
        int carry = 0;         // carry before calculation
        int power = 1;          // initially power
        while (number1 > 0 || number2 > 0 || carry > 0) {    // compare number should not less than zero

            int digit1 = number1 % 10;    // extract the reminder
            int digit2 = number2 % 10;     // extract the last digit

            number1 = number1 / 10;     // make number shorter
            number2 = number2 / 10;     // make number shorter

            int digit = digit1 + digit2 + carry;   // add the both extract number and new carry

            carry = digit / base;
            digit = digit % base;

            returnValue += digit * power;    //add the returnValue and
            power = power * 10;

        }
        return returnValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of base : ");
        int base = sc.nextInt();

        System.out.print("Enter the value of number1 : ");
        int number1 = sc.nextInt();


        System.out.print("Enter the value of number2 : ");
        int number2 = sc.nextInt();

        int digit = getSum(base, number1, number2);
        System.out.println(digit);

    }
}