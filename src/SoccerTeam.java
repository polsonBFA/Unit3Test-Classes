public class SoccerTeam
{
    private int Wins;
    private int Losses;
    private int Ties;
    private String TeamName;
    private static  int matchesPlayed = 0;
    private static int goalsScored = 0;

    public SoccerTeam(String initTeamName) {
        Wins = 0;
        Losses = 0;
        Ties = 0;
        TeamName = initTeamName;
    }

        public int getPoints()
        {

            return Wins * 3 + Ties;
        }


        public void reset()
        {
            Wins = 0;
            Losses = 0;
            Ties = 0;
        }


        public void played(String oppName, int yourScore, int oppScore)
        {
            if (yourScore > oppScore)
            {
                Wins++
            }
            else if (yourScore < oppScore)
            {
                Losses++
            }
            else
            {
                Ties++
            }



            matchesPlayed++;
        }

        public int getMatchesPlayed()
        {
            return gameCount;
        }

        public static void resetTournament()
        {
            matchesPlayed = 0;
        }

        public int getGoalsScored()
        {
            return getPoints();
        }



        public String toString()
        {
            return TeamName + ": " + Wins + " " + Losses + " " + Ties + " " + getPoints();
        }



}
