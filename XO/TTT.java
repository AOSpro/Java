// Start: 2024-02-08 Thursday 13:55:38
// Owner: AOSpro
// Call: t.me/aospro

import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TTT implements ActionListener{
    Random ra=new Random();
    JFrame jfr=new JFrame();
    JMenuBar jmb=new JMenuBar();;
    JMenu jm=new JMenu("game");;
    JMenuItem jmi=new JMenuItem("again"),jmi2=new JMenuItem("exit");
    JPanel jpl1=new JPanel(new BorderLayout()),jpl2=new JPanel(new GridLayout(3,3,2,2));
    JLabel jl=new JLabel("X-O by:A.O.S");
    JButton jbt[]=new JButton[9];
    boolean p1=true;
    public TTT(){
        jfr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfr.setSize(600,600);
        jfr.setTitle("XO");
        jfr.setLocationRelativeTo(null);
        jfr.getContentPane().setBackground(new Color(50,50,50));
        jfr.setLayout(new BorderLayout());

        jmi.addActionListener(this);
        jmi2.addActionListener(this);

        jpl1.setBounds(0,0,600,100);

        jpl2.setBackground(new Color(125,125,125));

        jl.setForeground(new Color(25,255,0));
        jl.setBackground(new Color(25,25,25));
        jl.setFont(new Font("Consolas",Font.PLAIN,75));
        jl.setHorizontalAlignment(JLabel.CENTER);
        jl.setOpaque(true);

        for(int i=0;i<9;i++){
            jbt[i]=new JButton();
            jbt[i].addActionListener(this);
            jbt[i].setText(".");
            jbt[i].setFocusable(false);
            jbt[i].setForeground(Color.white);
            jbt[i].setBackground(Color.black);
            jbt[i].setFont(new Font("Consolas",Font.PLAIN,100));
            jpl2.add(jbt[i]);
        }

        jpl1.add(jl);
        jfr.add(jpl1,BorderLayout.NORTH);
        jfr.add(jpl2);
        jm.add(jmi);
        jm.add(jmi2);
        jmb.add(jm);
        jfr.setJMenuBar(jmb);
        jfr.setVisible(true);

        firstTurn();
    }

    @Override
    public void actionPerformed(ActionEvent e){
        for(int i=0;i<9;i++){
            if(e.getSource()==jbt[i]){
                if(p1){
                    if(jbt[i].getText()=="."){
                        jbt[i].setForeground(Color.red);
                        jbt[i].setText("X");
                        p1=false;
                        jl.setText("O turn");
                        check();
                    }
                }else{
                    if(jbt[i].getText()=="."){
                        jbt[i].setForeground(Color.blue);
                        jbt[i].setText("O");
                        p1=true;
                        jl.setText("X turn");
                        check();
                    }   
                }
            }
        }
        if(e.getSource()==jmi){
            jl.setText("X-O by:A.O.S");
            for(int i=0;i<9;i++){
                jbt[i].setText(".");
                jbt[i].setForeground(Color.white);
                jbt[i].setBackground(Color.black);
            }
            jfr.repaint();
            Thread go=new Thread(new Runnable(){public void run(){
                firstTurn();
            }});
            go.start();
        }
        if(e.getSource()==jmi2){
            System.exit(0);
        }
    }
    void firstTurn(){
        for(int i=0;i<9;i++){
            jbt[i].setEnabled(false);
        }
        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){ }
        if(ra.nextInt(2)==0){
            p1=true;
            jl.setText("X turn");
        }else{
            p1=false;     
            jl.setText("O turn");
        }
        for(int i=0;i<9;i++){
            jbt[i].setEnabled(true);
        }
    }
    void check(){
        //x
        // _
        if(jbt[0].getText()=="X" && jbt[1].getText()=="X" && jbt[2].getText()=="X"){
            xWin(0,1,2);
        }
        if(jbt[3].getText()=="X" && jbt[4].getText()=="X" && jbt[5].getText()=="X"){
            xWin(3,4,5);
        }
        if(jbt[6].getText()=="X" && jbt[7].getText()=="X" && jbt[8].getText()=="X"){
            xWin(6,7,8);
        }
        // |
        if(jbt[0].getText()=="X" && jbt[3].getText()=="X" && jbt[6].getText()=="X"){
            xWin(0,3,6);
        }
        if(jbt[1].getText()=="X" && jbt[4].getText()=="X" && jbt[7].getText()=="X"){
            xWin(1,4,7);
        }
        if(jbt[2].getText()=="X" && jbt[5].getText()=="X" && jbt[8].getText()=="X"){
            xWin(2,5,8);
        }
        // \
        if(jbt[0].getText()=="X" && jbt[4].getText()=="X" && jbt[8].getText()=="X"){
            xWin(0,4,8);
        }
        if(jbt[2].getText()=="X" && jbt[4].getText()=="X" && jbt[6].getText()=="X"){
            xWin(2,4,6);
        }
        //o
        // _
        if(jbt[0].getText()=="O" && jbt[1].getText()=="O" && jbt[2].getText()=="O"){
            oWin(0,1,2);
        }
        if(jbt[3].getText()=="O" && jbt[4].getText()=="O" && jbt[5].getText()=="O"){
            oWin(3,4,5);
        }
        if(jbt[6].getText()=="O" && jbt[7].getText()=="O" && jbt[8].getText()=="O"){
            oWin(6,7,8);
        }
        // |
        if(jbt[0].getText()=="O" && jbt[3].getText()=="O" && jbt[6].getText()=="O"){
            oWin(0,3,6);
        }
        if(jbt[1].getText()=="O" && jbt[4].getText()=="O" && jbt[7].getText()=="O"){
            oWin(1,4,7);
        }
        if(jbt[2].getText()=="O" && jbt[5].getText()=="O" && jbt[8].getText()=="O"){
            oWin(2,5,8);
        }
        // \
        if(jbt[0].getText()=="O" && jbt[4].getText()=="O" && jbt[8].getText()=="O"){
            oWin(0,4,8);
        }
        if(jbt[2].getText()=="O" && jbt[4].getText()=="O" && jbt[6].getText()=="O"){
            oWin(2,4,6);
        }
        //draw
        int dots=0;
        for(int i=0;i<9;i++){
            if(jbt[i].getText()=="."){
                dots++;
            }
        }
        if(dots==0 && (jl.getText()=="X turn" || jl.getText()=="O turn")){
            draw();
        }
    }
    void xWin(int a,int b,int c){
        jbt[a].setBackground(Color.green);
        jbt[b].setBackground(Color.green);
        jbt[c].setBackground(Color.green);
        jl.setText("X win");
        for(int i=0;i<9;i++){
            if(i==a || i==b || i==c){
                continue;
            }
            jbt[i].setEnabled(false);
        }
    }
    void oWin(int a,int b,int c){
        jbt[a].setBackground(Color.green);
        jbt[b].setBackground(Color.green);
        jbt[c].setBackground(Color.green);
        jl.setText("O win");
        for(int i=0;i<9;i++){
            if(i==a || i==b || i==c){
                continue;
            }
            jbt[i].setEnabled(false);
        }
    }
    void draw(){
        jl.setText("draw");
    }
}
