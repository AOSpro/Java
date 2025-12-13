// Start: 2024-02-24 Saturday 14:47:30
// Owner: AOSpro
// Call: t.me/aospro

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Connenct4 implements MouseListener{
    public static void main(String[] args){
        new Connenct4();
    }
    final Color bgP=Color.gray,bgB=Color.black,fg=Color.white,p1=Color.blue,p2=Color.yellow,win=Color.green;
    static Color p=Color.yellow,last;
    JFrame jf;
    JPanel jp;
    JLabel[][] jl=new JLabel[7][7];
    Match m;
    public Connenct4(){
        jf=new JFrame("Connect 4");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setSize(500,500);
        jf.setLocationRelativeTo(null);

        jp=new JPanel();
        jp.setBackground(bgP);
        jp.setLayout(new GridLayout(7,7,2,2));
        jf.add(jp);

        m=new Match(jl,7,fg,bgB,this,jp);

        jf.setVisible(true);
    }
    @Override
    public void mouseClicked(MouseEvent e){
        if(jf.getTitle().equals("Connect 4")){
            int i=m.click(e).charAt(0)-48;
            int j=m.click(e).charAt(2)-48;
            p=m.swap(p,p1,p2,bgB,i,j);
            if(!p.equals(Color.black)){
                last=p;
                jp.setBackground(p);
                m.down(i,j,jl,bgB,p);
                win(m.lastI(),j);
            }else{
                p=last;
            }
        }else{
            jf.setTitle("Connect 4");     
            m.again(fg,bgB);
        }
    }
    @Override
    public void mousePressed(MouseEvent e){
    }
    @Override
    public void mouseReleased(MouseEvent e){
    }
    @Override
    public void mouseEntered(MouseEvent e){
    }
    @Override
    public void mouseExited(MouseEvent e){
    }
    void win(int i,int j){
        if(m.inLine(i,j) || m.inRow(i,j) || m.inDiam(i,j)){
            String winner="";
            if(p==p1){
                winner="p1";
            }else{
                winner="p2";
            }
            jf.setTitle(winner+" won! click to play again");
        }
        int c=0;
        for(int k=0;k<7;k++){
            for(int l=0;l<7;l++){
                if(jl[k][l].getBackground()!=bgB){
                    c++;
                }
            }
        }
        if(c==49){
            jf.setTitle("draw! click to play again");
        }
    }
}
