
class Player{
    private String Name;
    private int matches;
    public int runs;
    public int wickets;

    void Player(String Name,int matches,int runs,int wickets ){
        this.Name=Name;
        this.matches=matches;
        this.runs=runs;
        this.wickets=wickets;

    }
    void display(){
        System.out.println("Player Name:"+Name);
        System.out.println("Matches Played:"+matches);
        System.out.println("Runs Scored: "+runs);
        System.out.println("Wickets Taken: "+wickets);
    }
}
public class Cricket {

    public static void main(String[] args) {
        Player p1=new Player();
        p1.Player("virat kholi",100,7318,8);
    
     
     
        Player p2=new Player();
        p2.Player("hardik", 50, 4539, 77);
    
      
        Player p3=new Player();
        p3.Player("rohit", 87, 6892, 0);



        Player[] players = {p1,p2,p3};
        
        Player max = players[0];
        for(int i=1;i<players.length;i++){
            if(players[i].runs>max.runs){
                max=players[i];
            }
            
        }

   
    
        max.display();
    }
       
}
