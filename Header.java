import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import java.awt.event.MouseEvent;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.MouseAdapter;

public class Header extends JPanel {

    private int moves = 0;
    private int hints = 0;
    private JLabel moveCounter = new JLabel("Moves: " + moves);
    private JButton hintButton = new JButton("Hint");

    public Header() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        setBackground(Prodigy.background);
        setPreferredSize(new Dimension(200, 100));
        setBorder(Prodigy.borders);


        createHintButton();
        moveCounter.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx=0; gbc.gridy=0;
        gbc.weightx = 1; gbc.weighty=1;
        add(moveCounter, gbc);
        gbc.gridx=1;
        add(hintButton, gbc);
        
    }

    private void createHintButton() {

        hintButton.setBackground(Prodigy.background);
        hintButton.setBorder(Prodigy.borders);
        hintButton.setPreferredSize(new Dimension(40, 20));

        hintButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                hints++;
                Prodigy.customizeCursor(Header.this, "resources/quillCursorClicked.png");

            }
            @Override
            public void mouseReleased(MouseEvent e) {
                Prodigy.customizeCursor(Header.this, "resources/quillCursorEngaged.png");
                Prodigy.hint();

            }

        });


    }
    

    public void addMove() {
        moveCounter.setText("Moves: " + ++moves);

        repaint();
        revalidate();
    }

    public int getMoves() {
        return moves;
    }

    public int getHints() {
        return hints;
    }



}

    
