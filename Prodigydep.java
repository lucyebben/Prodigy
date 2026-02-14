import java.awt.*;
import javax.swing.*;

/*
public class Prodigydep {
    public static void main(String[] args) {

        Card cmaj = new Card("C major", "resources/chords/cmaj.wav", "resources/screenies/cmaj.png");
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
}
*/