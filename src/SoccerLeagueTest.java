import java.util.Scanner;

public class SoccerLeagueTest {
    public static void main(String[] args) {
        // Start the league and read weekly temperatures from the terminal.
        Scheduler scheduler = new Scheduler();
        try (Scanner input = new Scanner(System.in)) {
            scheduler.runSeason(input);
        }
    }
}
