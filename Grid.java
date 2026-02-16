import javax.swing.JPanel;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.awt.Insets;

public class Grid extends JPanel {

    private List<Card> activeDeck = new ArrayList<>();
    private static Set<Card> unsolved;


    private GridBagConstraints gbc = new GridBagConstraints();

    public Grid(List<Chord> selection, int size) {

        setLayout(new GridBagLayout());
        setBackground(Prodigy.background);

        for(Chord c : selection) {
            activeDeck.add(new Card(c));
            activeDeck.add(new Card(c));
        }

        unsolved = new HashSet<>(activeDeck);

        Collections.shuffle(activeDeck);

        gbc.gridx=0; 
        gbc.gridy=0;
        gbc.insets = new Insets(5, 5, 5, 5);

        for(int i=0; i<size; i++) {
            for(int j=0; j<size; j++) {
                gbc.gridx=i;
                gbc.gridy=j;

                add(activeDeck.get(i*size+j), gbc);
                System.out.println(gbc.gridx + ", "+ gbc.gridy);
            }
        }
    }

    public void solve(Card card1, Card card2) {
        unsolved.remove(card1);
        unsolved.remove(card2);

        if (unsolved.isEmpty()) {
            Prodigy.celebrate();
        }    
    }

    public Set<Card> getUnsolved() {
        return unsolved;
    }

}

    
