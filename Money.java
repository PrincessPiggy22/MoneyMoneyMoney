import java.util.Scanner;
public class Money {
    public static Scanner scanner = new Scanner(System.in);

    public static double getTheMoney(String prompt) {
        System.out.print(prompt);
        return scanner.nextDouble();
    }

    public static void main(String[] args) {
        System.out.println(" ");
        System.out.println("________________________________________");
        System.out.println("Find the max coins you can have!!");
        System.out.println("________________________________________");
        System.out.println(" ");

        double userMoney = getTheMoney("How much money do you have? ($ and ¢): ");
        int userCents = (int)(userMoney * 100);


        final int CENTS_IN_DOLLAR = 100;
        final int CENTS_IN_QUARTER = 25;
        final int CENTS_IN_DIME = 10;
        final int CENTS_IN_NICKEL = 5;
        final int CENTS_IN_PENNY = 1;


        int userDollars = (int)(userMoney);
        int centsRemain = userCents-(userDollars*100);

        int userQuarters = centsRemain/25;
        centsRemain -= userQuarters*25;

        int userDimes = centsRemain/10;
        centsRemain -= userDimes*10;

        int userNickels = centsRemain/5;
        centsRemain -= userNickels*5;

        int userPenny = centsRemain;
        centsRemain -= userPenny;


        System.out.println(" ");
        System.out.println("________________________________________");
        System.out.println("Here's the Breakdown!");
        System.out.println("________________________________________");
        System.out.println(" ");

        System.out.println("Dollars: " + userDollars);
        System.out.println("Quarters: " + userQuarters);
        System.out.println("Dimes: " + userDimes);
        System.out.println("Nickels: " + userNickels);
        System.out.println("Pennies: " + userPenny);
        System.out.println(" ");
        System.out.println("Remaining Cents: " + centsRemain);
        System.out.println("________________________________________");
    }
}
