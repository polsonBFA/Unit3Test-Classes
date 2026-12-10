
class Main {
  public static void main(String[] args)
  {
    //Write code to test your class here
    SoccerTeam ch = new SoccerTeam("Switzerland");
    SoccerTeam ca = new SoccerTeam("Canada");
    SoccerTeam bh = new SoccerTeam("Bosnia-Herzegovina");
    SoccerTeam qa = new SoccerTeam("Qatar");

    ca.played(bh,1,1);
    qa.played(ch,1,1);
    ch.played(bh,4,1);
    ca.played(qa,6,0);
    bh.played(qa,3,1);
    ch.played(ca,2,1);

    System.out.println(ch.getPoints());
    System.out.println(ca.getPoints());
    System.out.println(bh.getPoints());
    System.out.println(qa.getPoints());

    System.out.println(ch.toString());
    System.out.println(ca.toString());
    System.out.println(bh.toString());
    System.out.println(qa.toString());

    System.out.println(SoccerTeam.getMatchesPlayed());
    System.out.println(SoccerTeam.getGoalsScored());
    SoccerTeam.resetTournament();

//    System.out.println(SoccerTeam.getMatchesPlayed());
//    System.out.println(SoccerTeam.getGoalsScored());






  }
}
