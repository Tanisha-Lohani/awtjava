import java.awt.*;
import java.awt.event.*;


class TicTakToe extends Frame implements ActionListener{
    static TextField txt;
    double X,O;


    public static void main(String arr[]){
        TicTakToe t=new TicTakToe();
        Panel p=new Panel();
        p.setLayout(new FlowLayout());
       Label lbl1=new Label("welcome to tic tak toe game");
       lbl1.setAlignment(Label.CENTER);
        
        Button btn2=new Button("Reset");
        Button btn3=new Button("Exit");
        p.add(lbl1);
        
        p.add(btn2);
        p.add(btn3);
        t.setLayout(new BorderLayout());
        t.add(p,BorderLayout.NORTH);
        Panel p1=new Panel();
        p1.setLayout(new GridLayout(3,3));
        Button b1=new Button();
        Button b2=new Button();
        Button b3=new Button();
        Button b4=new Button();
        Button b5=new Button();
        Button b6=new Button();
        Button b7=new Button();
        Button b8=new Button();
        Button b9=new Button();
        
        b1.setBackground(Color.decode("#1e4625"));
        b1.setForeground(Color.black);
        b2.setBackground(Color.decode("#1e4625"));
        b2.setForeground(Color.black);
        b3.setBackground(Color.decode("#1e4625"));
        b3.setForeground(Color.black);
        b4.setBackground(Color.decode("#1e4625"));
        b4.setForeground(Color.black);
        b5.setBackground(Color.decode("#1e4625"));
        b5.setForeground(Color.black);
        b6.setBackground(Color.decode("#1e4625"));
        b6.setForeground(Color.black);
        b7.setBackground(Color.decode("#1e4625"));
        b7.setForeground(Color.black);
        b8.setBackground(Color.decode("#1e4625"));
        b9.setBackground(Color.decode("#1e4625"));
        b9.setForeground(Color.black);
        p1.add(b1);
        p1.add(b2);
        p1.add(b3);
        p1.add(b4);
        p1.add(b5);
        p1.add(b6);
        p1.add(b7);p1.add(b8);
        p1.add(b9);
        t.add(p1,BorderLayout.CENTER);
         Label lbl3=new Label("X=wins or O=wins or Draw");
        lbl3.setAlignment(Label.CENTER);
        t.add(lbl3,BorderLayout.SOUTH);
        Label lbl2=new Label("Developed by Tanisha Lohani");
        lbl2.setAlignment(Label.CENTER);
        t.add(lbl2,BorderLayout.SOUTH);
        t.setSize(400,375);
        t.setVisible(true);
        
        btn2.addActionListener(t);
        btn3.addActionListener(t);
        b1.addActionListener(t);
        b2.addActionListener(t);
        b3.addActionListener(t);
        b4.addActionListener(t);
        b5.addActionListener(t);
        b6.addActionListener(t);
        b7.addActionListener(t);
        b8.addActionListener(t);
        b9.addActionListener(t);

}
       
    public void actionPerformed(ActionEvent e){
          String s=e.getActionCommand();
          for(int i=1;i<=9;i++){
            if(s.equals("b"+i)){
                if(X==O){
                    s="X";
                }
                else{
                    s="O";

                }
            }
          }
           if(s.equals("Exit"))
          System.exit(0);
           
          
    }

}