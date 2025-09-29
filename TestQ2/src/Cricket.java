public abstract class Cricket implements iCricket{
    public String batsmanName;
    public String stadiumName;
    public int totalRunsScored;

    public Cricket(String batsmanName,String stadiumName,int totalRunsScored ){
        this.batsmanName= batsmanName;
        this.stadiumName=stadiumName;
        this.totalRunsScored=totalRunsScored;
    }

    public String getBatsmanName() {
        return batsmanName;
    }

    public String getStadiumName() {
        return stadiumName;
    }

    public int getTotalRunsScored() {
        return totalRunsScored;
    }
}
