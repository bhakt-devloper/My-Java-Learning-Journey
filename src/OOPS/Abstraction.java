package OOPS;

public class Abstraction {
    private void movebreak(){
    }
    private void changepistonspeed(){
    }
    public void breke(){
        movebreak();
    }
    public void accelerate(){
        changepistonspeed();
    }

    static void main(String[] args) {
        Abstraction ab = new Abstraction();
        ab.breke();
        ab.accelerate();
    }
}
