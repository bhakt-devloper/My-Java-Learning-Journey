package OOPS.Association;
class musicplayer{
    private String name;
    public musicplayer(String name){
        this.name=name;
    }
    public void start(){
        System.out.println("Music player "+name+" started");
    }
    public void stop(){
        System.out.println("Music player "+name+" stopped");
    }
}
class car{
    private String name;
    private musicplayer player;
    public car(String name,musicplayer player){
        this.name=name;
        this.player=player;
    }
    public String getname(){
        return name;
    }
    public void startplayer(){
        player.start();
    }
    public void stopplayer(){
        player.stop();
    }

}
public class Aggregation {
    public static void main(String[] args) {
        musicplayer player=new musicplayer("Sonny");
        car brezza=new car("Brezza",player);
        System.out.println("Car is: "+brezza.getname());
        brezza.startplayer();
        brezza.stopplayer();
    }
}
