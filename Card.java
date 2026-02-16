
import javax.sound.sampled.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.util.List;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Image;

public class Card extends JPanel {

    public static boolean locked = false;
    private Chord chord;
    private ImageIcon image;
    private Clip sound;

    private JLabel face;
    private JLabel label;

    private static List<Card> deck = new ArrayList<>();


    private static final int width = 150;
    private static final int height = 150;


    public Card(Chord c) {

        image = scaleIcon(c);
        chord = c;
        face = new JLabel(image);
        label = new JLabel(chord.name());

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(width, height));
        

        face.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        face.setBorder(Prodigy.margin);
        label.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));

        add(face);
        add(label);
        hide();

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
            public void mousePressed(MouseEvent e) {
                Prodigy.customizeCursor(Card.this, "resources/quillCursorClicked.png");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if(!Card.locked) {
                    Prodigy.move(Card.this);
                    
                    Prodigy.customizeCursor(Card.this, "resources/quillCursorEngaged.png");
                }
            }
        });

        Prodigy.customizeCursor(this, "resources/quillCursorEngaged.png");

        deck.add(this);
        

    }

    public void playSound() {
        if (sound==null) {return;}
        sound.stop();
        sound.setFramePosition(2940);
        sound.start();
    }

    public void reveal(String gamemode) {

        playSound();
        if (!gamemode.equals("Prodigy")) {
            if(!gamemode.equals("Composer")) {
                add(label);
                
            }  
            add(face);
        }
        
        setBorder(BorderFactory.createLineBorder(new Color(107, 150, 250), 5));
        repaint();
        revalidate();
    }

    public void hide() {
        remove(face);
        remove(label);
        repaint();
        setBackground(Color.WHITE);
        setBorder(Prodigy.border);
    }

    public Chord getChord() {
        return chord;
    }

    private ImageIcon scaleIcon(Chord c) {
        ImageIcon raw = new ImageIcon(c.image());
        double scale = (double) (width-15)/raw.getIconWidth();
    

        int newWidth = (int) Math.round(raw.getIconWidth()*scale);
        int newHeight = (int) Math.round(raw.getIconHeight()*scale);
        Image scaled = raw.getImage().getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);

        return new ImageIcon(scaled);
    }

    public String getProperties() {
        return chord.getProperties();
    }

}
