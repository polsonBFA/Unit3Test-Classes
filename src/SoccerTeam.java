public class SoccerTeam {
    private String name;
    private int wins;
    private int losses;
    private int ties;
    private static int matchesPlayed = 0;
    private static int goalsScored = 0;

    public SoccerTeam(String name) {
        this.name = name;
        this.wins = 0;
        this.losses = 0;
        this.ties = 0;
    }

    public int getPoints() {
        return wins * 3 + ties;
    }

    public void reset() {
        wins = 0;
        losses = 0;
        ties = 0;
    }

    public void played(SoccerTeam other, int goals, int otherGoals) {
        if (otherGoals > goals) {
            this.losses++;
            other.wins++;
        }
        else if (otherGoals < goals) {
            this.wins++;
            other.losses++;
        }
        else {
            this.ties++;
            other.ties++;
        }

        matchesPlayed++;
        goalsScored += goals + otherGoals;

    }

    public static int getMatchesPlayed() {
        return matchesPlayed;
    }

    public static int getGoalsScored() {
        return goalsScored;
    }

    public static void resetTournament() {
        matchesPlayed = 0;
        goalsScored = 0;
    }

    public String toString() {
        return name + ": " + wins + " " + losses + " " + ties + " " + getPoints();
    }
}
