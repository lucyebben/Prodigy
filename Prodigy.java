import java.awt.BorderLayout;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Prodigy {

    private static final int boardSize = 4;
    private static List<Card> opened = new ArrayList<>();
    private static Grid grid;

    public static void main(String[] args) {

        //creating decck
        loadCards();
        List<Chord> chordBank = Chord.getChords();
        System.out.println(chordBank.size());
        Collections.shuffle(chordBank);
        List<Chord> activeChords = chordBank.subList(0, boardSize*boardSize/2);

        //graphics
        JFrame frame = new JFrame();
        JPanel window = new JPanel(new BorderLayout());

        grid = new Grid(activeChords, boardSize);

        window.add(grid);
        frame.add(window);
        frame.setVisible(true);
        frame.pack();

    }

    public static void move(Card card) {
        opened.add(card);
        card.reveal();

        if (opened.size()==2) {
            Card.locked = true;

            Card card1 = opened.get(0);
            Card card2 = opened.get(1);

            if(card1==card2) {
                opened.remove(1);
                Card.locked = false;
            }

            else if(card1.getChord() == card2.getChord()) {
                delay(() -> {
                    grid.remove(card1);
                    grid.remove(card2); 
                    grid.repaint();
                    grid.revalidate();   
                    Card.locked = false;           
                });

                opened.clear();
                
            }

            else {

                delay(() -> {
                    card1.hide();
                    card2.hide();
                    Card.locked = false;
                });

                opened.clear();
            }

        }
        
    }

    private static void delay(Runnable action) {
        Timer delay = new Timer(1000, e -> {
            
            action.run();

        });
        delay.setRepeats(false);
        delay.start();

    }


    //vibecoded
    private static void loadCards() {
        // C
        Chord cmaj = new Chord("C major", "resources/chords/cmaj.wav", "resources/screenies/cmaj.png");
        Chord cdim = new Chord("C diminished", "resources/chords/cdim.wav", "resources/screenies/cdim.png");
        Chord caug = new Chord("C augmented", "resources/chords/caug.wav", "resources/screenies/caug.png");
        Chord c7 = new Chord("C dominant 7", "resources/chords/c7.wav", "resources/screenies/c7.png");
        Chord cmaj7 = new Chord("C major 7", "resources/chords/cmaj7.wav", "resources/screenies/cmaj7.png");

        // D
        Chord dmaj = new Chord("D major", "resources/chords/dmaj.wav", "resources/screenies/dmaj.png");
        Chord dmin = new Chord("D minor", "resources/chords/dmin.wav", "resources/screenies/dmin.png");
        Chord ddim = new Chord("D diminished", "resources/chords/ddim.wav", "resources/screenies/ddim.png");
        Chord daug = new Chord("D augmented", "resources/chords/daug.wav", "resources/screenies/daug.png");
        Chord d7 = new Chord("D dominant 7", "resources/chords/d7.wav", "resources/screenies/d7.png");
        Chord dmaj7 = new Chord("D major 7", "resources/chords/dmaj7.wav", "resources/screenies/dmaj7.png");
        Chord dm7 = new Chord("D minor 7", "resources/chords/dm7.wav", "resources/screenies/dm7.png");
        Chord do7 = new Chord("D half-diminished 7", "resources/chords/do7.wav", "resources/screenies/do7.png");
        Chord ddim7 = new Chord("D fully-diminished 7", "resources/chords/ddim7.wav", "resources/screenies/ddim7.png");

        // E
        Chord emaj = new Chord("E major", "resources/chords/emaj.wav", "resources/screenies/emaj.png");
        Chord emin = new Chord("E minor", "resources/chords/emin.wav", "resources/screenies/emin.png");
        Chord edim = new Chord("E diminished", "resources/chords/edim.wav", "resources/screenies/edim.png");
        Chord eaug = new Chord("E augmented", "resources/chords/eaug.wav", "resources/screenies/eaug.png");
        Chord e7 = new Chord("E dominant 7", "resources/chords/e7.wav", "resources/screenies/e7.png");
        Chord emaj7 = new Chord("E major 7", "resources/chords/emaj7.wav", "resources/screenies/emaj7.png");
        Chord em7 = new Chord("E minor 7", "resources/chords/em7.wav", "resources/screenies/em7.png");
        Chord eo7 = new Chord("E half-diminished 7", "resources/chords/eo7.wav", "resources/screenies/eo7.png");
        Chord edim7 = new Chord("E fully-diminished 7", "resources/chords/edim7.wav", "resources/screenies/edim7.png");

        // F
        Chord fmaj = new Chord("F major", "resources/chords/fmaj.wav", "resources/screenies/fmaj.png");
        Chord fmin = new Chord("F minor", "resources/chords/fmin.wav", "resources/screenies/fmin.png");
        Chord fdim = new Chord("F diminished", "resources/chords/fdim.wav", "resources/screenies/fdim.png");
        Chord faug = new Chord("F augmented", "resources/chords/faug.wav", "resources/screenies/faug.png");
        Chord f7 = new Chord("F dominant 7", "resources/chords/f7.wav", "resources/screenies/f7.png");
        Chord fmaj7 = new Chord("F major 7", "resources/chords/fmaj7.wav", "resources/screenies/fmaj7.png");
        Chord fm7 = new Chord("F minor 7", "resources/chords/fm7.wav", "resources/screenies/fm7.png");
        Chord fo7 = new Chord("F half-diminished 7", "resources/chords/fo7.wav", "resources/screenies/fo7.png");
        Chord fdim7 = new Chord("F fully-diminished 7", "resources/chords/fdim7.wav", "resources/screenies/fdim7.png");

    }


    
}
