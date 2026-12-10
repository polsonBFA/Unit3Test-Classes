public class SoccerTeam
{
    private String name;
    private int wins;
    private int losses;
    private int ties;

    private static int matches;
    private static int goals;

    public SoccerTeam(String name)
    {
        this.name = name;
        this.wins = 0;
        this.losses = 0;
        this.ties = 0;
    }

    public void reset()
    {
        wins = 0;
        losses = 0;
        ties = 0;
    }

    public void played(SoccerTeam other, int thisScored, int otherScored)
    {
        matches++;
        goals = goals + thisScored + otherScored;
        if (thisScored > otherScored)
        {
            this.wins++;
            other.losses++;
        }
        else if (thisScored < otherScored)
        {
            other.wins++;
            this.losses++;

        }
        else
        {
            other.ties++;
            this.ties++;
        }
    }

    public static int getMatchesPlayed()
    {
        return matches;
    }
    public static int getGoalsScored()
    {
        return goals;
    }
    public static void resetTournament()
    {
        matches = 0;
        goals = 0;
    }

    public String toString()
    {
        return name + ": " + wins + " " + losses + " " + ties + " " + (wins * 3 + ties * 1);
    }
}
