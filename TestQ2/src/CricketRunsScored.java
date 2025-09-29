public class CricketRunsScored extends Cricket{
    public CricketRunsScored(String batsmanName, String stadiumName, int totalRunsScored) {
        super(batsmanName, stadiumName, totalRunsScored);
    }

    @Override
    public String getBatsman() {
        return batsmanName ;
    }

    @Override
    public String getStadium() {
        return stadiumName ;
    }

    @Override
    public int getRunsScored() {
        return totalRunsScored;
    }

    public void printReport() {
        System.out.println("\nBATSMAN RUNS SCORED REPORT");
        System.out.println("**************************");
        System.out.println("CRICKET PLAYER: "+ batsmanName);
        System.out.println("STADIUM : "+ stadiumName);
        System.out.println("TOTAL RUNS SCORED : "+ totalRunsScored);

    }

}
