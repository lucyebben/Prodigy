import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import java.awt.Dimension;
public class PropertiesPane extends JPanel {

    private JTextArea info = new JTextArea();
    private JLabel label = new JLabel();

    public PropertiesPane() {
        setBackground(Prodigy.background);
        setBorder(Prodigy.borders);
        int width = 300;
        setPreferredSize(new Dimension(width, width));

        label.setText("Chord properties: ");
        label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        info.setText("Select a card to see its properties");
        info.setColumns(width/12);
        info.setLineWrap(true);
        info.setWrapStyleWord(true);
        info.setEditable(false);
        info.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        add(label);
        add(info);

    }

    public void displayProperties(Card c) {
        info.setText(c.getProperties());
        System.out.println(c.getProperties());
        repaint();
        revalidate();
    }



}