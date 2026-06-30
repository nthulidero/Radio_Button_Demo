package button;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Button extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel imageLabel;

    public Button() {

        setTitle("RadioButtonDemo");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5,1));

        leftPanel.add(bird);
        leftPanel.add(cat);
        leftPanel.add(dog);
        leftPanel.add(rabbit);
        leftPanel.add(pig);

        imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(300,250));

        add(leftPanel);
        add(imageLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String pet = "";

        if (bird.isSelected()) {
            pet = "Bird";
            System.out.println(getClass().getResource("bird.png"));
            imageLabel.setIcon(new ImageIcon(getClass().getResource("bird.png")));
        }

        if (cat.isSelected()) {
            pet = "Cat";
            imageLabel.setIcon(new ImageIcon(getClass().getResource("cat.png")));
        }

        if (dog.isSelected()) {
            pet = "Dog";
            imageLabel.setIcon(new ImageIcon(getClass().getResource("dog.png")));
        }

        if (rabbit.isSelected()) {
            pet = "Rabbit";
            imageLabel.setIcon(new ImageIcon(getClass().getResource("rabbit.png")));
        }

        if (pig.isSelected()) {
            pet = "Pig";
            imageLabel.setIcon(new ImageIcon(getClass().getResource("pig.png")));
        }

        JOptionPane.showMessageDialog(this,
                "You selected: " + pet,
                "Pet Selection",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        new Button();
    }
}