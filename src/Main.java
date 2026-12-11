
class Main {
  public static void main(String[] args) 
  {
    SoccerTeam br = new SoccerTeam("Brazil");
    SoccerTeam mr = new SoccerTeam("Morocco");
    SoccerTeam sl = new SoccerTeam("Scotland");
    SoccerTeam ht = new SoccerTeam("Haiti");

    br.played(mr, 1, 1);
    ht.played(sl, 0, 1);
    sl.played(mr, 0, 1);
    br.played(ht, 3, 0);
    mr.played(ht, 4, 2);
    sl.played(br, 0, 3);
    System.out.println(br);
    System.out.println(mr);
    System.out.println(sl);
    System.out.println(ht);
    System.out.println();
    System.out.println("Matches played: " + SoccerTeam.getMatchesPlayed());
    System.out.println("Goals scored: " + SoccerTeam.getGoalsScored());




  }
  
}
