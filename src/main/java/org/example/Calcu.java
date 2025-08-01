package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class Calcu implements ActionListener {
    JFrame jframe;
    JTextField jTextField;
    JButton[] numButton = new JButton[10];
    JButton[] funButton = new JButton[8];
    JButton addButton, subButton, multButton, divButton;
    JButton decButton, equButton, delButton, clrButton;
    JPanel jPanel;

    Font myFont = new Font("Ink free", Font.BOLD, 30);

    double num1 = 0, num2 = 0, result = 0;
    char operator;

    private static final String[] operators = new String[] {"-","+","*","/"};

    void calcu() {

        jframe = new JFrame("calculator");
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.setSize(420, 550);
        jframe.setLayout(null);

        jTextField = new JTextField();
        jTextField.setBounds(50, 25, 300, 50);
        jTextField.setFont(myFont);
        jTextField.setEditable(false);

        addButton = new JButton("+");
        subButton = new JButton("-");
        multButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        equButton = new JButton("=");
        clrButton = new JButton("clear");
        delButton = new JButton("delete");


        funButton[0] = addButton;
        funButton[1] = subButton;
        funButton[2] = multButton;
        funButton[3] = divButton;
        funButton[4] = decButton;
        funButton[5] = equButton;
        funButton[6] = delButton;
        funButton[7] = clrButton;

        for (int i = 0; i < 8; i++) {
//            funButton[i] = new JButton(String.valueOf(i));
            funButton[i].addActionListener(this);
            funButton[i].setFont(myFont);
            funButton[i].setFocusable(false);
        }
        for (int i = 0; i < 10; i++) {
            numButton[i] = new JButton(String.valueOf(i));
            numButton[i].addActionListener(this);
            numButton[i].setFont(myFont);
            numButton[i].setFocusable(false);
        }

        delButton.setBounds(50, 430, 145, 50);
        clrButton.setBounds(205, 430, 145, 50);

        jPanel = new JPanel();
        jPanel.setBounds(50, 100, 300, 300);
        jPanel.setLayout(new GridLayout(4, 4, 10, 10));

        jPanel.add(numButton[1]);
        jPanel.add(numButton[2]);
        jPanel.add(numButton[3]);
        jPanel.add(addButton);
        jPanel.add(numButton[4]);
        jPanel.add(numButton[5]);
        jPanel.add(numButton[6]);
        jPanel.add(subButton);
        jPanel.add(numButton[7]);
        jPanel.add(numButton[8]);
        jPanel.add(numButton[9]);
        jPanel.add(multButton);
        jPanel.add(decButton);
        jPanel.add(numButton[0]);
        jPanel.add(equButton);
        jPanel.add(divButton);

        jframe.add(jPanel);
        jframe.add(delButton);
        jframe.add(clrButton);
        jframe.add(jTextField);
        jframe.setVisible(true);
    }

    public static void main(String args[]) {

        Calcu calculator = new Calcu();
        calculator.calcu();
    }
    public static String symbol(String nums){
        for(String operator : operators){
            if(nums.contains(operator)){
                return operator;
            }
        }
        return "invalid input";
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numButton[i]) {
                jTextField.setText(jTextField.getText().concat(String.valueOf(i)));
            }
        }
        if(e.getSource() == delButton){
            jTextField.setText("");
            num1 =0;
            operator = ' ';
        }
        if(e.getSource() == clrButton){
            String currentText  = jTextField.getText();
            if(currentText != null && currentText.length()>0){
                String newText = currentText.substring(0, currentText.length()-1);
                jTextField.setText(newText);
            }
        }
        if (e.getSource() == decButton) {
            jTextField.setText(jTextField.getText().concat("."));
        }
        if (e.getSource() == addButton) {
            num1 = Double.parseDouble(jTextField.getText());
            operator = '+';
            jTextField.setText(jTextField.getText().concat("+"));
        }
        if (e.getSource() == subButton) {
            num1 = Double.parseDouble(jTextField.getText());
            operator = '-';
            jTextField.setText(jTextField.getText().concat("-"));
        }
        if (e.getSource() == multButton) {
            num1 = Double.parseDouble(jTextField.getText());
            operator = '*';
            jTextField.setText(jTextField.getText().concat("*"));
        }
        if (e.getSource() == divButton) {
            num1 = Double.parseDouble(jTextField.getText());
            operator = '/';
            jTextField.setText(jTextField.getText().concat("/"));
        }
        if (e.getSource() == equButton) {
            System.out.println("==== " + jTextField.getText());

            String operator1 = symbol(jTextField.getText());

            String operator2 = operator1;

            if (operator1.equals("+")) {
                operator2 = "\\+";
            }

            if (operator1.equals("*")) {
                operator2 = "\\*";
            }

            String[] spl = jTextField.getText().split(operator2);
            System.out.println(Arrays.toString(spl));

            num1 = Double.parseDouble(spl[0]);
            num2 = Double.parseDouble(spl[1]);

            switch (operator1) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    result = num1 / num2;
                    break;
            }
            jTextField.setText(String.valueOf(result));
            num1 = result;
        }
    }
}

