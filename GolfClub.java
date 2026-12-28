import java.util.Random;

public class GolfClub {
    private String clubSelected;
    private int minRange;
    private int maxRange;

    public String getClubSelected() {
        return clubSelected;
    }

    public void setClubSelected(String clubSelected) {
        this.clubSelected = clubSelected;
    }

    public int getMinRange() {
        return minRange;
    }

    public void setMinRange(int minRange) {
        this.minRange = minRange;
    }

    public int getMaxRange() {
        return maxRange;
    }

    public void setMaxRange(int maxRange) {
        this.maxRange = maxRange;
    }

    public void selectClub(String clubName) {
        switch (clubName.toLowerCase()) {
            case "putter":
                setClubSelected("Putter");
                setMinRange(1);
                setMaxRange(10);
                break;
            case "wedge":
                setClubSelected("Wedge");
                setMinRange(10);
                setMaxRange(50);
                break;
            case "7 iron":
                setClubSelected("7 iron");
                setMinRange(20);
                setMaxRange(100);
                break;
            case "5 iron":
                setClubSelected("5 iron");
                setMinRange(30);
                setMaxRange(150);
                break;
            case "3 wood":
                setClubSelected("3 wood");
                setMinRange(40);
                setMaxRange(250);
                break;
            case "driver":
                setClubSelected("Driver");
                setMinRange(100);
                setMaxRange(300);
                break;
            default:
                System.out.println("Invalid club selected. Defaulting to Driver.");
                setClubSelected("Driver");
                setMinRange(100);
                setMaxRange(300);
                break;
        }
    }

    public int hitBall(Random random) {
        return random.nextInt((maxRange - minRange) + 1) + minRange;
    }
}
