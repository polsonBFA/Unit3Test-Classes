public class SoccerTeam {
    private String country;
    private int numWins;
    private int numLosses;
    private int numTies;

    static int goals = 0;
    static int matchesPlayed = 0;

    public SoccerTeam(String c) {
        country = c;
    }
    public int getPoints(){
        int points = 0;

        while (numWins > 0){
            points+=3;
            numWins--;
        }
        while (numTies > 0){
            points++;
            numTies--;
        }
        return points;
    }
    public void reset() {
        numWins = 0;
        numLosses = 0;
        numTies = 0;
    }
    public void played(SoccerTeam teamTwo, int goalsOne, int goalsTwo) {

        if (goalsOne > goalsTwo) {
            this.numWins += 1;
            teamTwo.numLosses += 1;
        }
        else if (goalsOne < goalsTwo) {
            this.numLosses += 1;
            teamTwo.numWins += 1;
        }
        else if (goalsOne == goalsTwo) {
            this.numTies += 1;
            teamTwo.numTies += 1;
        }
        goals += (goalsOne + goalsTwo);
        matchesPlayed += 1;
    }
    public static int getGoalsScored() {
        return goals;
    }
    public static int getMatchesPlayed() {
        return matchesPlayed;
    }
    public static void resetTournament() {
        matchesPlayed = 0;
        goals = 0;
    }

    public String toString() {
        return country + ": " + numWins + " " + numLosses + " " + numTies + " " + getPoints();
    }
}
