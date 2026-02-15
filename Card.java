
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.util.List;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Dimension;

public class Card extends JPanel {

    private Chord chord;
    private ImageIcon image;
    private Clip sound;

    private JLabel face;
    private JLabel label;

    private static List<Card> deck = new ArrayList<>();


    public Card(Chord c) {

        chord = c;
        image = new ImageIcon(c.image());
        face = new JLabel(image);
        label = new JLabel(chord.name());

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(face);
        add(label);

        setPreferredSize(new Dimension(150, 150));
        setBorder(BorderFactory.createLineBorder(Color.BLACK));

        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(
                getClass().getResource(c.sound()) );

            sound = AudioSystem.getClip();
            sound.open(ais);
 
        } catch (Exception e) {
            System.out.println("gg");
        }

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                reveal();
                playSound();
                System.out.println(chord.name() + " clicked");
                Prodigy.move(Card.this);
            }
        });


        deck.add(this);

    }

    public void playSound() {
        if (sound==null) {return;}
        sound.stop();
        sound.setFramePosition(2940);
        sound.start();
    }

    public void reveal() {
        face.setIcon(image);
        label.setText(chord.name());
        repaint();
    }

    public void hide() {
        remove(face);
        remove(label);
        repaint();
        setBackground(Color.CYAN);
    }

    public Chord getChord() {
        return chord;
    }



}
