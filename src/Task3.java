import java.util.Scanner;
public class Task3
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("What is your party affiliation? D, R, I, or O: ");
        String party = input.nextLine();
        if(party.equalsIgnoreCase("D"))
        {
            System.out.println("You get the Democratic Donkey ");

        }
        else if(party.equalsIgnoreCase( "R"))
        {
            System.out.println("You get the Republican Elephant");
        }
        else if(party.equalsIgnoreCase("I"))
        {
            System.out.println("You get the Person");
        }
        else
        {
            System.out.println("You're in the Other Party");
        }
    }
}