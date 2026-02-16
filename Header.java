import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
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
    private JButton hintButton = new JButton("Sit on keyboard");
    private JComboBox<String> dropdown;
    GridBagConstraints gbc = new GridBagConstraints();

    public Header() {
        setLayout(new GridBagLayout());
        

        setBackground(Prodigy.background);
        setPreferredSize(new Dimension(200, 75));
        setBorder(Prodigy.compound);
        
        moveCounter.setHorizontalAlignment(SwingConstants.CENTER);


        gbc.gridx=0; gbc.gridy=1;
        
        gbc.weightx = 1; gbc.weighty=1;
        createDropdown();

        gbc.gridx++;
        add(moveCounter, gbc);

        gbc.gridx++;
        createHintButton();
        
    }

    private void createHintButton() {

        hintButton.setBackground(Prodigy.background);
        hintButton.setBorder(Prodigy.border);
        hintButton.setPreferredSize(new Dimension(100, 20));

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

        add(hintButton, gbc);

    }

    public void createDropdown() {
        String[] gamemodes = {"Select Gamemode", "Student", "Composer", "Prodigy"};
        dropdown = new JComboBox<>(gamemodes);
        add(dropdown, gbc);
    }

    public void createVolumeNotice() {

    }

    public String getGamemode() {
        return (String) dropdown.getSelectedItem();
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

    
