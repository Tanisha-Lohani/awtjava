import java.awt.*;
import java.awt.event.*;

class Calculator extends Frame implements ActionListener {

    static TextField txt;
    double a, b, res;
    String op;

    public static void main(String arr[]) {
        Calculator c = new Calculator();
        Panel p = new Panel();
        p.setLayout(new FlowLayout());
        txt = new TextField(20);
        Button btn = new Button("ON/OFF");
        p.add(txt);
        p.add(btn);
        c.setLayout(new BorderLayout());
        c.add(p, BorderLayout.NORTH);
        Panel p1 = new Panel();
        p1.setLayout(new GridLayout(4, 6));
        Button b1 = new Button("7");
        Button b2 = new Button("8");
        Button b3 = new Button("9");
        Button b4 = new Button("+");
        Button b5 = new Button("%");
        Button b6 = new Button("clear");
        Button b7 = new Button("4");
        Button b8 = new Button("5");
        Button b9 = new Button("6");
        Button b10 = new Button("-");
        Button b11 = new Button("sqrt");
        Button b12 = new Button("log");
        Button b13 = new Button("1");
        Button b14 = new Button("2");
        Button b15 = new Button("3");
        Button b16 = new Button("*");
        Button b17 = new Button("exp");
        Button b18 = new Button("n!");
        Button b19 = new Button("0");
        Button b20 = new Button(".");
        Button b21 = new Button("=");
        Button b22 = new Button("/");
        Button b23 = new Button("Ac");
        Button b24 = new Button("close");
        b1.setBackground(Color.GRAY);
        b2.setBackground(Color.GRAY);
        b3.setBackground(Color.GRAY);
        b4.setBackground(Color.blue);
        b4.setForeground(Color.white);
        b5.setBackground(Color.blue);
        b5.setForeground(Color.white);
        b6.setBackground(Color.black);
        b6.setForeground(Color.red);
        b7.setBackground(Color.GRAY);
        b8.setBackground(Color.GRAY);
        b9.setBackground(Color.GRAY);
        b10.setBackground(Color.blue);
        b10.setForeground(Color.white);
        b11.setBackground(Color.black);
        b11.setForeground(Color.red);
        b12.setBackground(Color.black);
        b12.setForeground(Color.red);
        b13.setBackground(Color.GRAY);
        b14.setBackground(Color.GRAY);
        b15.setBackground(Color.GRAY);
        b16.setBackground(Color.blue);
        b16.setForeground(Color.white);
        b17.setBackground(Color.black);
        b17.setForeground(Color.red);
        b18.setBackground(Color.black);
        b18.setForeground(Color.red);
        b19.setBackground(Color.GRAY);
        b20.setBackground(Color.GRAY);
        b21.setBackground(Color.blue);
        b21.setForeground(Color.white);
        b22.setBackground(Color.blue);
        b22.setForeground(Color.white);
        b23.setBackground(Color.black);
        b23.setForeground(Color.red);
        b24.setBackground(Color.black);
        b24.setForeground(Color.red);
        p1.add(b1);
        p1.add(b2);
        p1.add(b3);
        p1.add(b4);
        p1.add(b5);
        p1.add(b6);
        p1.add(b7);
        p1.add(b8);
        p1.add(b9);
        p1.add(b10);
        p1.add(b11);
        p1.add(b12);
        p1.add(b13);
        p1.add(b14);
        p1.add(b15);
        p1.add(b16);
        p1.add(b17);
        p1.add(b18);
        p1.add(b19);
        p1.add(b20);
        p1.add(b21);
        p1.add(b22);
        p1.add(b23);
        p1.add(b24);
        c.add(p1, BorderLayout.CENTER);
        Label lbl = new Label("Developed by Tanisha Lohani");
        c.add(lbl, BorderLayout.SOUTH);
        c.setTitle("Calculator");
        c.setSize(400, 375);
        c.setVisible(true);
        b1.addActionListener(c);
        b2.addActionListener(c);
        b3.addActionListener(c);
        b4.addActionListener(c);
        b5.addActionListener(c);
        b6.addActionListener(c);
        b7.addActionListener(c);
        b8.addActionListener(c);
        b9.addActionListener(c);
        b10.addActionListener(c);
        b11.addActionListener(c);
        b12.addActionListener(c);
        b13.addActionListener(c);
        b14.addActionListener(c);
        b15.addActionListener(c);
        b16.addActionListener(c);
        b17.addActionListener(c);
        b18.addActionListener(c);
        b19.addActionListener(c);
        b20.addActionListener(c);
        b21.addActionListener(c);
        b22.addActionListener(c);
        b23.addActionListener(c);
        b24.addActionListener(c);
       
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if (s.equals("7") || s.equals("8") || s.equals("9") || s.equals("4") || s.equals("5") || s.equals("6") || s.equals("1") || s.equals("2") || s.equals("3") || s.equals("0") || s.equals(".")) {
            Concate(s);
        } else if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/") || s.equals("%")) {
            a = Double.parseDouble(txt.getText());
            op = s;
            txt.setText("");
        } else if (s.equals("=")) {
            b = Double.parseDouble(txt.getText());
            if (op.equals("+")) {
                res = a + b;
            } else if (op.equals("-")) {
                res = a - b;
            } else if (op.equals("*")) {
                res = a * b;
            } else if (op.equals("/")) {
                res = a / b;
            } else if (op.equals("%")) {
                res = a % b;
            }
            txt.setText(String.valueOf(res));

        } else if (s.equals("sqrt")) {
            a = Double.parseDouble(txt.getText());
            res = Math.sqrt(a);
            txt.setText(String.valueOf(res));

        } else if (s.equals("Ac")) {
            txt.setText("");
        } else if (s.equals("close")) {
            System.exit(0);
        }
        else if(s.equals("n!")){
        int n = Integer.parseInt(txt.getText());
        int f = 1;
        while(n>1)
            f = f*n--;
        txt.setText(String.valueOf(f));
    }
    else if(s.equals("log"))
        txt.setText(String.valueOf(Math.log(Integer.parseInt(txt.getText()))));
    else if (s.equals("exp"))
        txt.setText(String.valueOf(Math.exp(Integer.parseInt(txt.getText()))));
    else if (s.equals("clear")){
        String p = txt.getText();
        StringBuffer s1 = new StringBuffer(p);
        int n = s1.length()-1;
        s1 = s1.deleteCharAt(n);
        p = s1.toString();
        txt.setText(p);
    }

    }
    
    public static void Concate(String s)
     {
        if(txt.getText().equals("0"))
       txt.setText("0");
    String s1 = txt.getText()+s;
    txt.setText(s1);
    }

}