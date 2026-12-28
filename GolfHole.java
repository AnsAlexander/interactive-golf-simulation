public class GolfHole {
    private int currentHoleNumber;
    private int distanceToHole;
    private int par;
    private int strokeCount;

    public GolfHole(int currentHoleNumber, int distanceToHole, int par, int strokeCount) {
        this.currentHoleNumber = currentHoleNumber;
        this.distanceToHole = distanceToHole;
        this.par = par;
        this.strokeCount = strokeCount;
    }

    public int getCurrentHoleNumber() {
        return currentHoleNumber;
    }

    public void setCurrentHoleNumber(int currentHoleNumber) {
        this.currentHoleNumber = currentHoleNumber;
    }

    public int getDistanceToHole() {
        return distanceToHole;
    }

    public void setDistanceToHole(int distanceToHole) {
        this.distanceToHole = distanceToHole;
    }

    public int getPar() {
        return par;
    }

    public void setPar(int par) {
        this.par = par;
    }

    public int getStrokeCount() {
        return strokeCount;
    }

    public void setStrokeCount(int strokeCount) {
        this.strokeCount = strokeCount;
    }
}
