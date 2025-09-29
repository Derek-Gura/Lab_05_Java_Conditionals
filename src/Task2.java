import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your birth month (1-12)");
        int birthMonth = input.nextInt();
        if (birthMonth <= 12 && birthMonth > 0) {
            System.out.println("Your birth month is " + birthMonth);
        } else {
            System.out.println("You entered an incorrect month value: " + birthMonth);
        }


    }
}

