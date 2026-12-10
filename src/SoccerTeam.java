public class SoccerTeam
{
    private String name;
    private int wins;
    private int ties;
    private int losses;

    public SoccerTeam(String name, int wins, int ties, int losses)
    {
        this.name = name;
        this.wins = wins;
        this.ties = ties;
        this.losses = losses;
    }

    private int points;
    public int getPoints()
    {
        points = wins * 3 + ties;
        return points;
    }

    public void reset()
    {
        this.wins = 0;
        this.ties = 0;
        this.losses = 0;
    }

    public void resetTournament()
    {
        this.reset();
        this.points = 0;
        this.matches = 0;
    }

    private int matches = 0;

    public played(this.name, goals, letIns)
    {
        matches++;
        if (goals > letIns)
           wins++;
        else if ( goals < letIns)
            losses++;
        else
            ties++;
    }

    public static int getMatchesPlayed()
    {
        return this.matches;
    }

    public static String toString()
    {
        return name + ": " + wins + " " + losses + " " + ties + " " + getPoints();
    }
}
