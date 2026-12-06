public class Team {
    // Each team keeps its own season totals.
    private String name;
    private int wins;
    private int losses;
    private int ties;
    private int goalsScored;
    private int goalsAllowed;

    public Team(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getTies() {
        return ties;
    }

    public int getGoalsScored() {
        return goalsScored;
    }

    public int getGoalsAllowed() {
        return goalsAllowed;
    }

    // Record one game from this team's point of view.
    public void recordResult(int scored, int allowed) {
        goalsScored += scored;
        goalsAllowed += allowed;

        if (scored > allowed) {
            wins++;
        } else if (scored < allowed) {
            losses++;
        } else {
            ties++;
        }
    }

    // Summary
    @Override
    public String toString() {
        return name
                + "\nWins: " + wins + ", Losses: " + losses + ", Ties: " + ties
                + "\nGoals Scored: " + goalsScored + ", Goals Allowed: " + goalsAllowed;
    }
}
