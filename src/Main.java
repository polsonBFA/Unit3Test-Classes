
class Main {
  public static void main(String[] args) 
  {
    //Write code to test your class here
    SoccerTeam mexico = new SoccerTeam ("Mexico");
    SoccerTeam southAfrica = new SoccerTeam ("South Africa");
    SoccerTeam southKorea = new SoccerTeam ("South Korea");
    SoccerTeam czech = new SoccerTeam ("Czech Republic");

    mexicoPlay1 = mexico.played(southAfrica, 2 ,0);
    mexicoPlay2 = mexico.played(southKorea, 1 ,0);
    mexicoPlay3 = mexico.played(czech, 3 ,0);
    southAfricaPlay1 = southAfrica.played(czech , 1 , 1);
    southAfricaPlay2 = southAfrica.played(southKorea , 1 , 0);
    southKoreaPlay1 = southKorea.played(czech , 2 , 1);

     mexico.toString();
     southAfrica.toString();
     southKorea.toString();
     czech.toString();

     SoccerTeam.getMatchesScored();
     SoccerTeam.getGoalsScored();
     SoccerTeam.resetTournament();






  }
  
}
