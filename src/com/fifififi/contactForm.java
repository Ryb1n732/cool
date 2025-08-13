package com.fifififi;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class contactForm extends JFrame {

    JTextField name_field, email_field;
    JRadioButton male, female;
    JCheckBox check;

    public contactForm(){
        super("Grows OFFLINE");
        super.setBounds(200,100, 300, 230);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container container = super.getContentPane();
        container.setLayout(new GridLayout(5, 2, 2, 10));

        JLabel name = new JLabel("Write your name");
        name_field = new JTextField("", 1);

        JLabel email = new JLabel("Write your email");
        email_field = new JTextField("@", 1);

        container.add(name);
        container.add(name_field);
        container.add(email);
        container.add(email_field);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        check = new JCheckBox("Are you agree?", false);
        JButton sendButton = new JButton("Enter");

        male.setSelected(true);
        container.add(male);
        container.add(female);

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        container.add(check);
        container.add(sendButton);

        sendButton.addActionListener(new ButtonEvent());
    }

    class ButtonEvent implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            String name = name_field.getText();
            String email = email_field.getText();

            String isMale = "Male";
            if (!male.isSelected())
                isMale = "Female";

            boolean checkBox = check.isSelected();

            JOptionPane.showMessageDialog(null, "Your email: " + email
                    + "\nYour gender: " + isMale + "\nAre you agree? " + checkBox,
                    "Hello, " + name + "!", JOptionPane.PLAIN_MESSAGE);
        }
    }

}
