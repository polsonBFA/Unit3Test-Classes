
class Main {
  public static void main(String[] args)
  {
    SoccerTeam t1 = new SoccerTeam("Mexico");
    SoccerTeam t2 = new SoccerTeam("South Africa");
    SoccerTeam t3 = new SoccerTeam("South Korea");
    SoccerTeam t4 = new SoccerTeam("Czech Republic");

    t1.played(t2, 2, 0);
    t3.played(t4, 2, 1);
    t4.played(t2, 1, 1);
    t1.played(t3, 1, 0);
    t4.played(t1, 0, 3);
    t2.played(t3, 1, 0);

    System.out.println(t1.toString());
    System.out.println(t2.toString());
    System.out.println(t3.toString());
    System.out.println(t4.toString());
    System.out.println();
    System.out.println("Matches Played: " + SoccerTeam.getMatchesPlayed());
    System.out.println("Goals Scored: " + SoccerTeam.getGoalsScored());
  }
}
