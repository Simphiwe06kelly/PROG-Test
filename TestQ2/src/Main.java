import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("The cricketer name: ");
        String batsmanName = scanner.nextLine();
        System.out.println("Enter the stadium name: ");
        String stadiumName = scanner.nextLine();
        System.out.println("Enter the total runs scored by " +batsmanName + " at " + stadiumName + ": " );
        int totalRunsScored = scanner.nextInt();
        scanner.nextLine();

        CricketRunsScored cricketRunsScored = new CricketRunsScored(batsmanName, stadiumName, totalRunsScored);
        cricketRunsScored.printReport();
    }
    }

