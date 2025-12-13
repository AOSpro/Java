// Start: 2024-02-09 Friday 15:38:54
// Owner: AOSpro
// Call: t.me/aospro

import java.util.Random;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class snakeJP extends JPanel implements ActionListener{
    static final int W=600,H=600,UNIT_SIZE=25,GAME_UNITS=(W*H)/UNIT_SIZE,DELAY=75;
    final int[] x=new int[GAME_UNITS],y=new int[GAME_UNITS];
    int body=6,eaten=0,appleX,appleY;
    char dir='r';
    boolean run=false,pre=true;
    Timer t;
    Random ra=new Random();

    public snakeJP(){
        this.setPreferredSize(new Dimension(W,H));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(new keys());
        pre();
    }
    void pre(){
        JLabel jl=new JLabel("snake game by: A.O.S");
        jl.setForeground(Color.gray);
        jl.setBackground(Color.darkGray);
        jl.setOpaque(true);
        jl.setFont(new Font("Consolas",Font.PLAIN,50));
        this.add(jl);
        JLabel jl1=new JLabel("call me: t.me/aospro");
        jl1.setForeground(Color.gray);
        jl1.setBackground(Color.darkGray);
        jl1.setOpaque(true);
        jl1.setFont(new Font("Consolas",Font.PLAIN,50));
        this.add(jl1);
        JLabel jl3=new JLabel("'s':start");
        jl3.setForeground(Color.gray);
        jl3.setBackground(Color.darkGray);
        jl3.setOpaque(true);
        jl3.setFont(new Font("Consolas",Font.PLAIN,60));
        this.add(jl3);
        JLabel jl4=new JLabel("'e':end");
        jl4.setForeground(Color.gray);
        jl4.setBackground(Color.darkGray);
        jl4.setOpaque(true);
        jl4.setFont(new Font("Consolas",Font.PLAIN,60));
        this.add(jl4);
        JLabel jl5=new JLabel("'c':call me");
        jl5.setForeground(Color.gray);
        jl5.setBackground(Color.darkGray);
        jl5.setOpaque(true);
        jl5.setFont(new Font("Consolas",Font.PLAIN,60));
        this.add(jl5);
        JLabel jl6=new JLabel("'h':help");
        jl6.setForeground(Color.gray);
        jl6.setBackground(Color.darkGray);
        jl6.setOpaque(true);
        jl6.setFont(new Font("Consolas",Font.PLAIN,60));
        this.add(jl6);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if(run){
            move();
            apple();
            checkCollisions();
        }
        repaint();
    }
    void start(){
        newApple();
        run=true;
        t=new Timer(DELAY,this);
        t.start();
    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }
    void draw(Graphics g){
        if(run){
            /*            for(int i=0;i<H/UNIT_SIZE;i++){
                          g.drawLine(i*UNIT_SIZE,0,i*UNIT_SIZE,H);
                          g.drawLine(0,i*UNIT_SIZE,W,i*UNIT_SIZE); 
                          }*/
            g.setColor(Color.red);
            g.fillOval(appleX,appleY,UNIT_SIZE,UNIT_SIZE);
            for(int i=0;i<body;i++){
                if(i==0){
                    g.setColor(Color.green);
                    g.fillRect(x[i],y[i],UNIT_SIZE,UNIT_SIZE);
                }else{
                    g.setColor(new Color(0,250-(i*2),0));
                    g.fillRect(x[i],y[i],UNIT_SIZE,UNIT_SIZE);
                }
            }               
            g.setColor(Color.red);
            g.setFont(new Font("Consolas",Font.PLAIN,40));
            FontMetrics fm=getFontMetrics(g.getFont());
            g.drawString("score:"+eaten,(W-fm.stringWidth("score:"+eaten))/2,g.getFont().getSize());
        }else{
            endGame(g);     
        }
    }
    void newApple(){
        appleX=ra.nextInt((W/UNIT_SIZE))*UNIT_SIZE;
        appleY=ra.nextInt((H/UNIT_SIZE))*UNIT_SIZE;
        boolean empty=true;
        for(int i=1;i<body;i++){
            if(x[i]==appleX && y[i]==appleY){
                empty=false;
            }
        }
        if(!empty){
            newApple();
        }
    }
    void move(){
        for(int i=body;i>0;i--){
            x[i]=x[i-1];
            y[i]=y[i-1];
        }
        switch(dir){
            case 'u':y[0]=y[0]-UNIT_SIZE;
                     break;
            case 'd':y[0]=y[0]+UNIT_SIZE;
                     break;
            case 'r':x[0]=x[0]+UNIT_SIZE;
                     break;
            case 'l':x[0]=x[0]-UNIT_SIZE;
                     break;
        }
    }
    void apple(){
        if((x[0]==appleX) && (y[0]==appleY)){
            body++;
            eaten++;
            newApple();
        }
    }
    void checkCollisions(){
        for(int i=body;i>0;i--){
            if((x[0]==x[i]) && (y[0]==y[i])){
                run=false;
            }
        }
        if(x[0]<0){
            run=false;
        }
        if(x[0]>W){
            run=false;
        }
        if(y[0]<0){
            run=false;
        }
        if(y[0]>H){
            run=false;
        }
        if(!run){
            t.stop();    
        }
    }
    void endGame(Graphics g){
        if(!run && !pre){
            g.setColor(Color.red);
            g.setFont(new Font("Consolas",Font.PLAIN,60));
            FontMetrics fm=getFontMetrics(g.getFont());
            g.drawString("LOOSER (:",(W-fm.stringWidth("LOOSER"))/2,H/2);

            g.setColor(Color.red);
            g.setFont(new Font("Consolas",Font.PLAIN,40));
            FontMetrics fm1=getFontMetrics(g.getFont());
            g.drawString("score:"+eaten,(W-fm1.stringWidth("score:"+eaten))/2,g.getFont().getSize());

            g.setColor(Color.blue);
            g.setFont(new Font("Consolas",Font.PLAIN,10));
            FontMetrics fm2=getFontMetrics(g.getFont());
            g.drawString("'a':again ,'e':end",(W-fm2.stringWidth("'a':again ,'e':end"))/2,(H/3)*2);
        }
    }
    class keys extends KeyAdapter{
        @Override
        public void keyTyped(KeyEvent e){
            if(!run && !pre)
                switch(e.getKeyChar()){
                    case 'a':
                        eaten=0;
                        body=6;
                        x[0]=25;y[0]=0;
                        for(int i=body;i>0;i--){
                            x[i]=x[0]-1;
                            y[i]=y[0];
                        }
                        dir='r';
                        start();
                        repaint();
                        break;
                    case 'e':System.exit(0);
                             break;
                }
            if(pre)
                switch(e.getKeyChar()){
                    case 's':
                        removeAll();
                        repaint();
                        pre=false;
                        start();
                        break;
                    case 'c':
                        JOptionPane.showMessageDialog(null,"use this telegram ID: @aospro","call me",JOptionPane.INFORMATION_MESSAGE);
                        break;
                    case 'h':
                        JOptionPane.showMessageDialog(null,"use arrows to move,eat apples to earn points","help",JOptionPane.INFORMATION_MESSAGE);
                        break;
                    case 'e':System.exit(0);
                             break;
                }
        }
        @Override
        public void keyPressed(KeyEvent e){
            switch(e.getKeyCode()){
                case 37://l
                    if(dir!='r'){
                        dir='l';
                    }
                    break;
                case 39://r
                    if(dir!='l'){
                        dir='r';
                    }
                    break;
                case 38://u
                    if(dir!='d'){
                        dir='u';
                    }
                    break;
                case 40://d
                    if(dir!='u'){
                        dir='d';
                    }
                    break;
            }
        }
        @Override
        public void keyReleased(KeyEvent e){
        }
    }
}
