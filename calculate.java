import java.awt.*;
import java.awt.event.*;

public class calculate extends Frame implements ActionListener {

    TextField t1, t2, t3;
    Button bAdd, bSub, bMul, bDiv, bEq, bClear;

    String operator = "";

    calculate() {
        setTitle("Calculator");
        setSize(300, 250);
        setLayout(new FlowLayout());

        // Text fields
        t1 = new TextField(10);
        t2 = new TextField(10);
        t3 = new TextField(15);
        t3.setEditable(false);

        // Buttons
        bAdd = new Button("+");
        bSub = new Button("-");
        bMul = new Button("*");
        bDiv = new Button("/");
        bEq = new Button("=");
        bClear = new Button("Clear");

        // Add components
        add(new Label("First Number:"));
        add(t1);

        add(new Label("Second Number:"));
        add(t2);

        add(bAdd);
        add(bSub);
        add(bMul);
        add(bDiv);

        add(bEq);
        add(bClear);

        add(new Label("Result:"));
        add(t3);

        // Add action listeners
        bAdd.addActionListener(this);
        bSub.addActionListener(this);
        bMul.addActionListener(this);
        bDiv.addActionListener(this);
        bEq.addActionListener(this);
        bClear.addActionListener(this);

        // Close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == bAdd) operator = "+";
            else if (e.getSource() == bSub) operator = "-";
            else if (e.getSource() == bMul) operator = "*";
            else if (e.getSource() == bDiv) operator = "/";

            else if (e.getSource() == bEq) {
                double num1 = Double.parseDouble(t1.getText());
                double num2 = Double.parseDouble(t2.getText());
                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/":
                        if (num2 != 0)
                            result = num1 / num2;
                        else {
                            t3.setText("Divide by 0 error");
                            return;
                        }
                        break;
                }

                t3.setText(String.valueOf(result));
            }

            else if (e.getSource() == bClear) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
                operator = "";
            }

        } catch (Exception ex) {
            t3.setText("Invalid Input");
        }
    }

    public static void main(String[] args) {
        new calculate();
    }
}