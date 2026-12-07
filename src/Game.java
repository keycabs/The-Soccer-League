import java.util.ArrayList;
import java.util.Random;

// A completed game cannot be extended into a subclass.
public final class Game {
    // Shared by all games so IDs and season history stay together.
    private static int nextId = 1;
    private static final ArrayList<Game> games = new ArrayList<>();
    private static final Random random = new Random();

    private final int id;
    private final String awayTeamName;
    private final String homeTeamName;
    private final int awayScore;
    private final int homeScore;
    private final double temperature;

    public Game(Team awayTeam, Team homeTeam, double temperature) {
        if (awayTeam == null || homeTeam == null || awayTeam == homeTeam) {
            throw new IllegalArgumentException("A game needs two different teams.");
        }
        if (!Double.isFinite(temperature) || temperature <= 32) {
            throw new IllegalArgumentException("Games require a temperature above 32 F.");
        }

        this.id = nextId++;
        this.awayTeamName = awayTeam.getName();
        this.homeTeamName = homeTeam.getName();
        this.temperature = temperature;

        // Hotter days allow more goals, up to 10 per team.
        int maxGoals = Math.max(1, Math.min(10, (int) (temperature / 10)));
        this.awayScore = random.nextInt(maxGoals + 1);
        this.homeScore = random.nextInt(maxGoals + 1);

        // Each team sees the same result from its own point of view.
        awayTeam.recordResult(awayScore, homeScore);
        homeTeam.recordResult(homeScore, awayScore);
        games.add(this);
    }

    public int getId() {
        return id;
    }

    public String getAwayTeamName() {
        return awayTeamName;
    }

    public String getHomeTeamName() {
        return homeTeamName;
    }

    public int getAwayScore() {
        return awayScore;
    }

    public int getHomeScore() {
        return homeScore;
    }

    public double getTemperature() {
        return temperature;
    }

    public static ArrayList<Game> getGames() {
        // Return a copy so outside code cannot erase the history.
        return new ArrayList<>(games);
    }

    @Override
    public String toString() {
        return "Game #" + id
                + "\nTemperature: " + temperature + " F"
                + "\nAway Team: " + awayTeamName + ", " + awayScore
                + "\nHome Team: " + homeTeamName + ", " + homeScore;
    }
}
