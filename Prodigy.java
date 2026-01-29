import java.awt.*;
import javax.swing.*;


public class Prodigy {
    public static void main(String[] args) {

        Card cmaj = new Card("C major", "chords/cmaj.wav", "cmaj.png");
        loadCards();
        launch(cmaj);
    }


    public static void launch(Card dummy) {


        JFrame frame0 = new JFrame();
        JPanel window1 = new JPanel(new BorderLayout());
        frame0.add(window1);

        // header
        JPanel heading2 = new JPanel();
        heading2.add(new JLabel("heading"));
        window1.add(heading2, BorderLayout.NORTH);

        //lower half
        JPanel content2 = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        content2.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        window1.add(content2, BorderLayout.CENTER);

        //grid
        JPanel grid3 = new JPanel(new GridBagLayout());
        gbc.gridx=0; gbc.gridy=0; gbc.weightx=0.7;
        content2.add(grid3, gbc);
        JPanel propertiesPane3 = new JPanel();
        grid3.add(new JLabel("grid"));

        //set gbc for card size and borders
        for(int i=0; i<6; i++) {
            for(int j=0; j<6; j++) {
                gbc.gridx=i; gbc.gridy=j;
                Card card = dummy.drawCard();
                grid3.add(displayTile(card), gbc); 
            }
        }

        //properties pane
        gbc.gridx=1; gbc.gridy=0; gbc.weightx=0.3;
        propertiesPane3.add(new JLabel("prop"));
        content2.add(propertiesPane3);


       

        frame0.setVisible(true);
        frame0.setSize(300, 300);
        //frame0.pack();


        //// INTEGRATE TS
                

        JFrame frame = new JFrame();

        JPanel grid = new JPanel(new GridLayout(6, 6));
        frame.add(grid);

        grid.add(new JLabel(dummy.face));
        JButton c = new JButton();
        c.setIcon(dummy.face);
        c.setBackground(Color.WHITE);
        grid.add(c);

        c.addActionListener(e -> {
            dummy.playSound();
        });
        
        frame.pack();
        frame.setVisible(true);

    }

    public static JPanel displayTile(Card c) {
        JPanel tile = new JPanel();
        return tile;
    }

public static void loadCards() {
        Card cmaj = new Card("C major", "cmaj.wav", "cmaj.png");
        Card cmin = new Card("C minor", "cmin.wav", "cmin.png");
        Card cdim = new Card("C diminished", "cdim.wav", "cdim.png");
        Card caug = new Card("C augmented", "caug.wav", "caug.png");
        Card c7 = new Card("C7", "c7.wav", "c7.png");
        Card cmaj7 = new Card("Cmaj7", "cmaj7.wav", "cmaj7.png");
        Card cm7 = new Card("Cm7", "cm7.wav", "cm7.png");
        Card co7 = new Card("Cø7", "co7.wav", "co7.png");
        Card cdim7 = new Card("C°7", "cdim7.wav", "cdim7.png");

        Card dmaj = new Card("D major", "dmaj.wav", "dmaj.png");
        Card dmin = new Card("D minor", "dmin.wav", "dmin.png");
        Card ddim = new Card("D diminished", "ddim.wav", "ddim.png");
        Card daug = new Card("D augmented", "daug.wav", "daug.png");
        Card d7 = new Card("D7", "d7.wav", "d7.png");
        Card dmaj7 = new Card("Dmaj7", "dmaj7.wav", "dmaj7.png");
        Card dm7 = new Card("Dm7", "dm7.wav", "dm7.png");
        Card do7 = new Card("Dø7", "do7.wav", "do7.png");
        Card ddim7 = new Card("D°7", "ddim7.wav", "ddim7.png");

        Card emaj = new Card("E major", "emaj.wav", "emaj.png");
        Card emin = new Card("E minor", "emin.wav", "emin.png");
        Card edim = new Card("E diminished", "edim.wav", "edim.png");
        Card eaug = new Card("E augmented", "eaug.wav", "eaug.png");
        Card e7 = new Card("E7", "e7.wav", "e7.png");
        Card emaj7 = new Card("Emaj7", "emaj7.wav", "emaj7.png");
        Card em7 = new Card("Em7", "em7.wav", "em7.png");
        Card eo7 = new Card("Eø7", "eo7.wav", "eo7.png");
        Card edim7 = new Card("E°7", "edim7.wav", "edim7.png");

        Card fmaj = new Card("F major", "fmaj.wav", "fmaj.png");
        Card fmin = new Card("F minor", "fmin.wav", "fmin.png");
        Card fdim = new Card("F diminished", "fdim.wav", "fdim.png");
        Card faug = new Card("F augmented", "faug.wav", "faug.png");
        Card f7 = new Card("F7", "f7.wav", "f7.png");
        Card fmaj7 = new Card("Fmaj7", "fmaj7.wav", "fmaj7.png");
        Card fm7 = new Card("Fm7", "fm7.wav", "fm7.png");
        Card fo7 = new Card("Fø7", "fo7.wav", "fo7.png");
        Card fdim7 = new Card("F°7", "fdim7.wav", "fdim7.png");

        Card gmaj = new Card("G major", "gmaj.wav", "gmaj.png");
        Card gmin = new Card("G minor", "gmin.wav", "gmin.png");
        Card gdim = new Card("G diminished", "gdim.wav", "gdim.png");
        Card gaug = new Card("G augmented", "gaug.wav", "gaug.png");
        Card g7 = new Card("G7", "g7.wav", "g7.png");
        Card gmaj7 = new Card("Gmaj7", "gmaj7.wav", "gmaj7.png");
        Card gm7 = new Card("Gm7", "gm7.wav", "gm7.png");
        Card go7 = new Card("Gø7", "go7.wav", "go7.png");
        Card gdim7 = new Card("G°7", "gdim7.wav", "gdim7.png");

        Card amaj = new Card("A major", "amaj.wav", "amaj.png");
        Card amin = new Card("A minor", "amin.wav", "amin.png");
        Card adim = new Card("A diminished", "adim.wav", "adim.png");
        Card aaug = new Card("A augmented", "aaug.wav", "aaug.png");
        Card a7 = new Card("A7", "a7.wav", "a7.png");
        Card amaj7 = new Card("Amaj7", "amaj7.wav", "amaj7.png");
        Card am7 = new Card("Am7", "am7.wav", "am7.png");
        Card ao7 = new Card("Aø7", "ao7.wav", "ao7.png");
        Card adim7 = new Card("A°7", "adim7.wav", "adim7.png");

        Card bmaj = new Card("B major", "bmaj.wav", "bmaj.png");
        Card bmin = new Card("B minor", "bmin.wav", "bmin.png");
        Card bdim = new Card("B diminished", "bdim.wav", "bdim.png");
        Card baug = new Card("B augmented", "baug.wav", "baug.png");
        Card b7 = new Card("B7", "b7.wav", "b7.png");
        Card bmaj7 = new Card("Bmaj7", "bmaj7.wav", "bmaj7.png");
        Card bm7 = new Card("Bm7", "bm7.wav", "bm7.png");
        Card bo7 = new Card("Bø7", "bo7.wav", "bo7.png");
        Card bdim7 = new Card("B°7", "bdim7.wav", "bdim7.png");

        Card ebmaj = new Card("E♭ major", "ebmaj.wav", "ebmaj.png");
        Card eb7 = new Card("E♭7", "eb7.wav", "eb7.png");
        Card ebmaj7 = new Card("E♭maj7", "ebmaj7.wav", "ebmaj7.png");

        Card bbmaj = new Card("B♭ major", "bbmaj.wav", "bbmaj.png");
        Card bb7 = new Card("B♭7", "bb7.wav", "bb7.png");
        Card bbmaj7 = new Card("B♭maj7", "bbmaj7.wav", "bbmaj7.png");

        Card abmaj = new Card("A♭ major", "abmaj.wav", "abmaj.png");
        Card ab7 = new Card("A♭7", "ab7.wav", "ab7.png");
        Card abmaj7 = new Card("A♭maj7", "abmaj7.wav", "abmaj7.png");

        Card fsmin = new Card("F♯ minor", "fsmin.wav", "fsmin.png");
        Card fsm7 = new Card("F♯m7", "fsm7.wav", "fsm7.png");
        Card fsdim7 = new Card("F♯°7", "fsdim7.wav", "fsdim7.png");

        Card gsmin = new Card("G♯ minor", "gsmin.wav", "gsmin.png");
        Card gsm7 = new Card("G♯m7", "gsm7.wav", "gsm7.png");
        Card gsdim7 = new Card("G♯°7", "gsdim7.wav", "gsdim7.png");
    }

}

    



