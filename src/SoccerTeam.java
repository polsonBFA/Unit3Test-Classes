public class SoccerTeam
{
    private String name;
    private int wins;
    private int losses;
    private int ties;
    private int points;
    private int matchesPlayed;
    private int goalsScored;


    public SoccerTeam(String initName)
    {
        this.name = name;
        this.wins = 0;
        this.losses = 0;
        this.ties = 0;
        this.points = 0;


    }
    public int getPoints()
    {
        points = wins * 3 + ties;
        return points;
    }
    public int reset()
    {
        wins = 0;
        losses = 0;
        ties = 0;
    }
    public void played(String teamName, int yourPoints, int oppoPoints)
    {
        if (yourPoints > oppoPoints)
        {
            this.wins = this.wins + 1;
        }
        else if (oppoPoints > yourPoints)
        {
            this.losses = this.losses + 1;
        }
        else
        {
            this.ties = this.ties + 1;
        }
        matchesPlayed++;

    }
    public static int getMatchesPlayed()
    {
        int matchesPlayed = wins + losses + ties;
        return matchesPlayed;
    }
    public static int getGoalsScored()
    {
        int goalsScored = matchesPlayed * 3;
        return goalsScored;
    }
    public static void resetTournament()
    {
        goalsScored = 0;
        matchesPlayed = 0;
    }
    public String toString()
    {
        return name + " : " +  wins + " "  + losses + " " + ties + " " + points;
    }

}
