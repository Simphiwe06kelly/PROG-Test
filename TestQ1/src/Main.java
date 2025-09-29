import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String batsmen []= {"Jacques Kallis"," Hashim Amla", " AB De Villiers"};
        String stadium []= {"Kingsmead", "St Georges","Wanderers"};
        int runsScored [][]= {{5000,3800,4200},
                {3500, 3700,3900},
                {6200, 5000,5200}};
                int max ;
                int min = 0;

                System.out.printf("%-20s", "");
                System.out.printf("%-15s %-10s %-10s%n", batsmen[0],batsmen[1],batsmen[2]);

                System.out.println();


                for (int i = 0; i < runsScored.length; i++) {
                    System.out.printf("%-20s", stadium[i]);

                    for (int j = 0; j < runsScored[i].length; j++) {
                        System.out.printf("%-20d", runsScored[i][j]);
                    }
                    System.out.println();
                }
                System.out.println("\nSA CRICKETER APPLICATION ");
                System.out.println("-------------------------");
                System.out.println("Enter the number runs scored by "+ batsmen[0] +"at" +stadium[0] +": "+runsScored[0][0]);
                System.out.println("Enter the number runs scored by "+ batsmen[1] +"at" +stadium[0]+": "+runsScored[0][1]);
                System.out.println("Enter the number runs scored by "+ batsmen[2] +"at" +stadium[0]+": "+runsScored[0][2]);
                System.out.println("Enter the number runs scored by "+ batsmen[0] +"at" +stadium[1]+": "+runsScored[1][0]);
                System.out.println("Enter the number runs scored by "+ batsmen[1] +"at" +stadium[1]+": "+runsScored[1][1]);
                System.out.println("Enter the number runs scored by "+ batsmen[2] +"at" +stadium[1]+": "+runsScored[1][2]);
                System.out.println("Enter the number runs scored by "+ batsmen[0] +"at" +stadium[2]+": "+runsScored[2][0]);
                System.out.println("Enter the number runs scored by "+ batsmen[1] +"at" +stadium[2]+": "+runsScored[2][1]);
                System.out.println("Enter the number runs scored by "+ batsmen[2] +"at" +stadium[2]+": "+runsScored[2][2]);


                max = runsScored[0][0];
                String maxPos = "", minPos = "";

                int totalRow =0;
                for (int i = 0; i < runsScored.length; i++) {
                    for (int j = 0; j < runsScored[i].length; j++) {
                        int val = runsScored[i][j];
                        totalRow += val;

                        if (val > max) {
                            max = val;
                            // maxPos = deliveries[i] + " , " + months[j];
                        }
                        if (val < min) {
                            min = val;
                            //  minPos = deliveries[i] + " , " + months[j];
                        }
                    }
                }

                // Print results stacked
        System.out.println("\n-------------------------");
        System.out.println("RUNS SCORED REPORT ");
        System.out.println("-------------------------");

        System.out.println( batsmen[0]+" runs scored at " +stadium[0] +" :" +runsScored[0][0]);
        System.out.println( batsmen[0]+" runs scored at "+stadium[1] +" :" +runsScored[0][1]);
        System.out.println( batsmen[0]+" runs scored at "+stadium[2] +" :" +runsScored[0][2]);

        System.out.println("\n" +batsmen[1]+" runs scored at "+stadium[0] +" :" +runsScored[1][0]);
        System.out.println( batsmen[1]+" runs scored at "+stadium[1] +" :" +runsScored[1][1]);
        System.out.println( batsmen[1]+" runs scored at "+stadium[2] +" :" +runsScored[1][2]);

        System.out.println("\n"+ batsmen[2]+" runs scored at "+stadium[0] +" :" +runsScored[2][0]);
        System.out.println( batsmen[2]+" runs scored at "+stadium[1] +" :" +runsScored[2][1]);
        System.out.println( batsmen[2]+" runs scored at "+stadium[2] +" :" +runsScored[2][2] +"\n");

        System.out.println("\n-------------------------");
        System.out.println(" TOTAL RUNS AT STADIUMS ");
        System.out.println("-------------------------");



        System.out.println(stadium[0] +"\t\t" + totalRow);
        System.out.println(stadium[1] +"\t   "+ totalRow);
        System.out.println(stadium[2] +"\t   "+ totalRow +"\n");

        System.out.println("STADIUM WITH THE MOST RUNS: "+stadium[0]);
            }
        }




















