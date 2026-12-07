import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Scheduler {
    private final Team[] teams;
    private final ArrayList<Game> seasonGames = new ArrayList<>();
    private int freezingWeeks;

    public Scheduler() {
        teams = new Team[] {
            new Team("Team 1"), new Team("Team 2"),
            new Team("Team 3"), new Team("Team 4")
        };
    }

    public void runSeason(Scanner input) {
        while (freezingWeeks < 3) {
            System.out.print("Enter this week's temperature in Fahrenheit: ");
            if (!input.hasNextLine()) {
                System.out.println("\nInput ended. Showing results so far.");
                printResults();
                return;
            }

            double temperature;
            try {
                temperature = Double.parseDouble(input.nextLine().trim());
                if (!Double.isFinite(temperature)) {
                    System.out.println("Please enter a finite number.");
                    continue;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a number, such as 70.");
                continue;
            }

            if (temperature <= 32) {
                freezingWeeks++;
                System.out.println("Too cold to play.");
            } else {
                // A warm week breaks the consecutive freezing streak.
                freezingWeeks = 0;
                scheduleGames(temperature);
            }
        }

        System.out.println("Season is over.");
        printResults();
    }

    private void scheduleGames(double temperature) {
        // Shuffle a copy, then pair neighbors so every team plays once.
        Team[] matchups = teams.clone();
        Collections.shuffle(Arrays.asList(matchups));

        for (int i = 0; i < matchups.length; i += 2) {
            Game game = new Game(matchups[i], matchups[i + 1], temperature);
            seasonGames.add(game);
            System.out.println(game);
        }
    }

    private void printResults() {
        System.out.println("\n*********RESULTS*********");
        for (Team team : teams) {
            System.out.println("\n" + team);
        }

        if (seasonGames.isEmpty()) {
            System.out.println("\nNo games were played. No temperature statistics available.");
            return;
        }

        double hottest = seasonGames.get(0).getTemperature();
        double average = 0;
        int gameCount = 0;
        for (Game game : seasonGames) {
            System.out.println("\n" + game);
            hottest = Math.max(hottest, game.getTemperature());
            // Only temperatures from games played count toward the average.
            gameCount++;
            average += (game.getTemperature() - average) / gameCount;
        }

        System.out.println("\nHottest Temp: " + hottest + " F");
        System.out.println("Average Temp: " + average + " F");
    }
}
