import java.util.Scanner;
import java.util.Random;

public class GolfGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalStrokes = 0;
        int totalPar = 18 * 4; // 18 holes, each par 4

        for (int i = 1; i <= 18; i++) {
            GolfHole hole = new GolfHole(i, 300, 4, 0);
            System.out.println("Starting hole #" + hole.getCurrentHoleNumber());
            
            while (hole.getDistanceToHole() > 5) {
                System.out.println("Distance to hole: " + hole.getDistanceToHole() + " yards");
                System.out.println("Stroke count: " + hole.getStrokeCount());
                System.out.println("Select a club: Putter, Wedge, 7 iron, 5 iron, 3 wood, Driver");

                String clubName = scanner.nextLine();
                GolfClub club = new GolfClub();
                club.selectClub(clubName);

                int distanceOfShot = club.hitBall(random);
                hole.setDistanceToHole(Math.abs(hole.getDistanceToHole() - distanceOfShot));
                hole.setStrokeCount(hole.getStrokeCount() + 1);

                System.out.println("You hit the ball " + distanceOfShot + " yards.");
            }

            System.out.println("Ball is within 5 yards, using Putter to finish.");
            hole.setStrokeCount(hole.getStrokeCount() + 1); // Final stroke with putter

            totalStrokes += hole.getStrokeCount();
            System.out.println("Completed hole #" + hole.getCurrentHoleNumber() + " in " + hole.getStrokeCount() + " strokes.");
        }

        System.out.println("Game Over!");
        System.out.println("Total strokes: " + totalStrokes);
        System.out.println("Total par: " + totalPar);
        System.out.println("You are " + (totalStrokes - totalPar) + " over/under par.");
    }
}
