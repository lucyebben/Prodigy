import javax.swing.JPanel;
import java.util.List;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.awt.Insets;

public class Grid extends JPanel {

    private List<Chord> activeChords = new ArrayList<>();
    private List<Card> activeDeck = new ArrayList<>();
    private GridBagConstraints gbc = new GridBagConstraints();


    public Grid(List<Chord> selection, int size) {

        setLayout(new GridBagLayout());

        for(Chord c : selection) {
            activeDeck.add(new Card(c));
            activeDeck.add(new Card(c));
        }

        Collections.shuffle(activeDeck);

        gbc.gridx=0; gbc.gridy=0;

        for(int i=0; i<size; i++) {
            for(int j=0; j<size; j++) {
                gbc.gridx=i;
                gbc.gridy=j;

                add(activeDeck.get(i*size+j), gbc);
                System.out.println(gbc.gridx + ", "+ gbc.gridy);

            }
            
        }


            
    }

}

    
