package ex1.q4;

/**
 * @author saade
 **/
public class Couloir implements Observer {
    @Override
    public void update(int score) {
        System.out.println("Couloir notified. Score = " + score);
    }
}
