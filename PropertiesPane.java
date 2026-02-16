import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import java.awt.Dimension;
public class PropertiesPane extends JPanel {

    private JTextArea info = new JTextArea();

    public PropertiesPane() {
        setBackground(Prodigy.background);
        setBorder(Prodigy.borders);
        setPreferredSize(new Dimension(300, 400));

        add(new JLabel("Chord properties: "));

        info.setText("Select a card to see its properties");
        info.setColumns(25);

        info.setLineWrap(true);
        info.setWrapStyleWord(true);
        info.setEditable(false);

        add(info);

    }

    public void displayProperties(Card c) {
        info.setText(c.getProperties());
        System.out.println(c.getProperties());
        repaint();
        revalidate();
    }



}