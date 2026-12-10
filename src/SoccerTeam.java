public class SoccerTeam
{
    private String name;
    private int wins;
    private int losses;
    private int ties;
    private static int matches;
    private static int goals;

    public SoccerTeam(String name){
        this.name = name;
        wins = 0;
        losses = 0;
        ties = 0;
    }

    public int getPoints(){
        return ties + 3*wins;
    }

    public static int getMatchesPlayed(){
        return matches;
    }

    public static int getGoalsScored(){
        return goals;
    }

    public void reset(){
        wins = 0;
        losses = 0;
        ties = 0;
    }

    public static void resetTournament(){
        matches = 0;
        goals = 0;
    }

    public void played(SoccerTeam t, int goals1, int goals2){
        if (goals1 > goals2){
            this.wins ++;
            t.losses ++;
        }else if (goals1 == goals2){
            this.ties ++;
            t.ties ++;
        }else{
            t.wins ++;
            this.losses ++;
        }
        goals += goals1 + goals2;
        matches ++;
    }

    public String toString(){
        return name + ": " + wins + " " + losses + " " + ties + " " + getPoints();
    }


}
