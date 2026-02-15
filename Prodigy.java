import java.awt.BorderLayout;
import java.awt.Color;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.border.Border;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.LineBorder;
import javax.swing.JOptionPane;

public class Prodigy {

    private static final int boardSize = 4;
    private static List<Card> opened = new ArrayList<>();
    private static JFrame frame; 
    private static Grid grid;
    private static Header header;

    public static final Border borders = new LineBorder(new Color(201, 168, 115), 2);
    public static final Color background = new Color(250, 221, 162);

    public static void main(String[] args) {

        //creating deck
        loadCards();
        List<Chord> chordBank = Chord.getChords();
        System.out.println(chordBank.size());
        Collections.shuffle(chordBank);
        List<Chord> activeChords = chordBank.subList(0, boardSize*boardSize/2);

        //graphics
        frame = new JFrame("Prodigy - Lucy Ebben");
        JPanel window = new JPanel(new BorderLayout());

        grid = new Grid(activeChords, boardSize);
        header = new Header();

        window.add(header, BorderLayout.NORTH);
        window.add(grid, BorderLayout.CENTER);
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
                
                header.addMove();

                
                delay(() -> {
                    grid.remove(card1);
                    grid.remove(card2); 
                    grid.repaint();
                    grid.revalidate();  

                    grid.solve(card1, card2); 

                    Card.locked = false;           
                });

                opened.clear();
                
            }

            else 
                header.addMove();

                delay(() -> {
                    card1.hide();
                    card2.hide();
                    Card.locked = false;
                });

                opened.clear();
            }

        }
        
    private static void delay(Runnable action) {
        Timer delay = new Timer(1000, e -> {
            
            action.run();

        });
        delay.setRepeats(false);
        delay.start();

    }

    public static void hint() {
        for (Card c : grid.getUnsolved()) {
            c.reveal();
        }

        delay(() -> {
            for (Card c : grid.getUnsolved()) {
                c.hide();
            } 
        });

    }
    
    public static void celebrate() {
        JOptionPane.showMessageDialog(frame, "Congratulations! You used " + header.getMoves()+" moves and " + header.getHints() + " hints.");
        System.out.println("Congratulations!");
    }



    //vibecoded
    private static void loadCards() {
        // C
        Chord cmaj  = new Chord("C major", "resources/chords/cmaj.wav", "resources/screenies/cmaj.png");
        Chord cmin  = new Chord("C minor", "resources/chords/cmin.wav", "resources/screenies/cmin.png");
        Chord cdim  = new Chord("C diminished", "resources/chords/cdim.wav", "resources/screenies/cdim.png");
        Chord caug  = new Chord("C augmented", "resources/chords/caug.wav", "resources/screenies/caug.png");
        Chord c7    = new Chord("C dominant 7", "resources/chords/c7.wav", "resources/screenies/c7.png");
        Chord cmaj7 = new Chord("C major 7", "resources/chords/cmaj7.wav", "resources/screenies/cmaj7.png");
        Chord cm7   = new Chord("C minor 7", "resources/chords/cm7.wav", "resources/screenies/cm7.png");
        Chord co7   = new Chord("C half-diminished 7", "resources/chords/co7.wav", "resources/screenies/co7.png");
        Chord cdim7  = new Chord("C fully-diminished 7", "resources/chords/cdim7.wav", "resources/screenies/cdim7.png");

        // D
        Chord dmaj  = new Chord("D major", "resources/chords/dmaj.wav", "resources/screenies/dmaj.png");
        Chord dmin  = new Chord("D minor", "resources/chords/dmin.wav", "resources/screenies/dmin.png");
        Chord ddim  = new Chord("D diminished", "resources/chords/ddim.wav", "resources/screenies/ddim.png");
        Chord daug  = new Chord("D augmented", "resources/chords/daug.wav", "resources/screenies/daug.png");
        Chord d7    = new Chord("D dominant 7", "resources/chords/d7.wav", "resources/screenies/d7.png");
        Chord dmaj7 = new Chord("D major 7", "resources/chords/dmaj7.wav", "resources/screenies/dmaj7.png");
        Chord dm7   = new Chord("D minor 7", "resources/chords/dm7.wav", "resources/screenies/dm7.png");
        Chord do7   = new Chord("D half-diminished 7", "resources/chords/do7.wav", "resources/screenies/do7.png");
        Chord ddim7  = new Chord("D fully-diminished 7", "resources/chords/ddim7.wav", "resources/screenies/ddim7.png");

        // E
        Chord emaj  = new Chord("E major", "resources/chords/emaj.wav", "resources/screenies/emaj.png");
        Chord emin  = new Chord("E minor", "resources/chords/emin.wav", "resources/screenies/emin.png");
        Chord edim  = new Chord("E diminished", "resources/chords/edim.wav", "resources/screenies/edim.png");
        Chord eaug  = new Chord("E augmented", "resources/chords/eaug.wav", "resources/screenies/eaug.png");
        Chord e7    = new Chord("E dominant 7", "resources/chords/e7.wav", "resources/screenies/e7.png");
        Chord emaj7 = new Chord("E major 7", "resources/chords/emaj7.wav", "resources/screenies/emaj7.png");
        Chord em7   = new Chord("E minor 7", "resources/chords/em7.wav", "resources/screenies/em7.png");
        Chord eo7   = new Chord("E half-diminished 7", "resources/chords/eo7.wav", "resources/screenies/eo7.png");
        Chord edim7  = new Chord("E fully-diminished 7", "resources/chords/edim7.wav", "resources/screenies/edim7.png");

        // F
        Chord fmaj  = new Chord("F major", "resources/chords/fmaj.wav", "resources/screenies/fmaj.png");
        Chord fmin  = new Chord("F minor", "resources/chords/fmin.wav", "resources/screenies/fmin.png");
        Chord fdim  = new Chord("F diminished", "resources/chords/fdim.wav", "resources/screenies/fdim.png");
        Chord faug  = new Chord("F augmented", "resources/chords/faug.wav", "resources/screenies/faug.png");
        Chord f7    = new Chord("F dominant 7", "resources/chords/f7.wav", "resources/screenies/f7.png");
        Chord fmaj7 = new Chord("F major 7", "resources/chords/fmaj7.wav", "resources/screenies/fmaj7.png");
        Chord fm7   = new Chord("F minor 7", "resources/chords/fm7.wav", "resources/screenies/fm7.png");
        Chord fo7   = new Chord("F half-diminished 7", "resources/chords/fo7.wav", "resources/screenies/fo7.png");
        Chord fdim7  = new Chord("F fully-diminished 7", "resources/chords/fdim7.wav", "resources/screenies/fdim7.png");

        // G
        Chord gmaj  = new Chord("G major", "resources/chords/gmaj.wav", "resources/screenies/gmaj.png");
        Chord gmin  = new Chord("G minor", "resources/chords/gmin.wav", "resources/screenies/gmin.png");
        Chord gdim  = new Chord("G diminished", "resources/chords/gdim.wav", "resources/screenies/gdim.png");
        Chord gaug  = new Chord("G augmented", "resources/chords/gaug.wav", "resources/screenies/gaug.png");
        Chord g7    = new Chord("G dominant 7", "resources/chords/g7.wav", "resources/screenies/g7.png");
        Chord gmaj7 = new Chord("G major 7", "resources/chords/gmaj7.wav", "resources/screenies/gmaj7.png");
        Chord gm7   = new Chord("G minor 7", "resources/chords/gm7.wav", "resources/screenies/gm7.png");
        Chord go7   = new Chord("G half-diminished 7", "resources/chords/go7.wav", "resources/screenies/go7.png");
        Chord gdim7  = new Chord("G fully-diminished 7", "resources/chords/gdim7.wav", "resources/screenies/gdim7.png");

        // A
        Chord amaj  = new Chord("A major", "resources/chords/amaj.wav", "resources/screenies/amaj.png");
        Chord amin  = new Chord("A minor", "resources/chords/amin.wav", "resources/screenies/amin.png");
        Chord adim  = new Chord("A diminished", "resources/chords/adim.wav", "resources/screenies/adim.png");
        Chord aaug  = new Chord("A augmented", "resources/chords/aaug.wav", "resources/screenies/aaug.png");
        Chord a7    = new Chord("A dominant 7", "resources/chords/a7.wav", "resources/screenies/a7.png");
        Chord amaj7 = new Chord("A major 7", "resources/chords/amaj7.wav", "resources/screenies/amaj7.png");
        Chord am7   = new Chord("A minor 7", "resources/chords/am7.wav", "resources/screenies/am7.png");
        Chord ao7   = new Chord("A half-diminished 7", "resources/chords/ao7.wav", "resources/screenies/ao7.png");
        Chord adim7  = new Chord("A fully-diminished 7", "resources/chords/adim7.wav", "resources/screenies/adim7.png");

        // B
        Chord bmaj  = new Chord("B major", "resources/chords/bmaj.wav", "resources/screenies/bmaj.png");
        Chord bmin  = new Chord("B minor", "resources/chords/bmin.wav", "resources/screenies/bmin.png");
        Chord bdim  = new Chord("B diminished", "resources/chords/bdim.wav", "resources/screenies/bdim.png");
        Chord baug  = new Chord("B augmented", "resources/chords/baug.wav", "resources/screenies/baug.png");
        Chord b7    = new Chord("B dominant 7", "resources/chords/b7.wav", "resources/screenies/b7.png");
        Chord bmaj7 = new Chord("B major 7", "resources/chords/bmaj7.wav", "resources/screenies/bmaj7.png");
        Chord bm7   = new Chord("B minor 7", "resources/chords/bm7.wav", "resources/screenies/bm7.png");
        Chord bo7   = new Chord("B half-diminished 7", "resources/chords/bo7.wav", "resources/screenies/bo7.png");
        Chord bdim7  = new Chord("B fully-diminished 7", "resources/chords/bdim7.wav", "resources/screenies/bdim7.png");

    }


    
}
