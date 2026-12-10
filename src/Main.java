class Main {
  public static void main(String[] args)
  {
    //Write code to test your class here
    SoccerTeam usa = new SoccerTeam("United States");
    SoccerTeam aus = new SoccerTeam("Australia");
    SoccerTeam par = new SoccerTeam("Paraguay");
    SoccerTeam tur = new SoccerTeam("Turkey");

    usa.played(par, 4, 1);
    aus.played(tur, 2, 0);
    usa.played(aus, 2, 0);
    tur.played(par, 0, 1);
    par.played(aus, 0, 0);
    tur.played(usa, 3, 2);

    System.out.println(usa);
    System.out.println(aus);
    System.out.println(par);
    System.out.println(tur);

    System.out.println();

    System.out.println("Matches Played: " + SoccerTeam.getMatchesPlayed());
    System.out.println("Goals Scored: " + SoccerTeam.getGoalsScored());

  }
  
}
