import java.util.Scanner;
public class Task1
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the cost of the item ");
        double theCost = input.nextDouble();
        double theShipping = (theCost * 0.02) + theCost;

        if(theCost > 100)
        {
            System.out.println("The Total price of your item is " + theCost);
        }
        else
        {
            System.out.println("The total price of your item is " + theShipping);
        }
    }
}

