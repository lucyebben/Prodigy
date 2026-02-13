
import java.util.Random;
import javax.sound.sampled.*;
import javax.swing.*;

public class Card {

    private String name;
    public ImageIcon face;
    private Clip clip;

    public Card(String n, String soundFile, String i) {
        name = n;
        face = new ImageIcon(i);

        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(
                getClass().getResource(soundFile) );

            clip = AudioSystem.getClip();
            clip.open(ais);
 
        } catch (Exception e) {
            System.out.println("gg");
        }
    }

    public void playSound() {
        if (clip==null) {return;}
        clip.stop();
        clip.setFramePosition(2940);
        clip.start();
    }

    public JButton button() {
        JPanel tempPanel = new JPanel();
        tempPanel.setLayout(new BoxLayout(tempPanel, BoxLayout.Y_AXIS));
        JButton b = new JButton(face);
        return b;
    }

    public Card drawCard() {
        Random rand = new Random();
        //int n = rand.nextInt(0, cards.size()+1);
        //return cards.remove(0); bugging rn bc in theory the length could be zero
        return this;
    } 
}
