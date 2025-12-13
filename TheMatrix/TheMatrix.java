// Start: 2024-04-09 Tuesday 21:46:52
// Owner: AOSpro
// Call: t.me/aospro

import java.util.Random;
import javax.swing.*;
import javax.swing.UIManager.LookAndFeelInfo;
import java.awt.*;
import java.awt.event.*;

public class TheMatrix implements ActionListener{
    public static void main(String[] args){
        new TheMatrix();
    }
    JFrame jf;
    JPanel jp;
    final int n;
    static int speed=0,S=0;
    JMenuBar jmb;
    JMenu jmSpeed,jmColor,jmChar,jmAbout;
    JMenuItem jmiSpeed0,jmiSpeed1,jmiSpeed2,jmiSpeed3,jmiRed,jmiGreen,jmiBlue,jmiOther,jmiIn,jmiMe,jmiWhat;
    JComboBox<String> jc;
    JComboBox<Integer> jc2;
    JLabel jl[];
    static Color fg;
    String text="";
    public TheMatrix(){
        jf=new JFrame("The Matrix");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setSize(500,500);
        jf.setLocationRelativeTo(null);

        n=jf.getWidth()*2/3;
        jl=new JLabel[n];

        jmb=new JMenuBar();
        //speed
        jmSpeed=new JMenu("Speed");
        jmiSpeed0=new JMenuItem("+0");
        jmiSpeed0.addActionListener(this);
        jmSpeed.add(jmiSpeed0);
        jmiSpeed1=new JMenuItem("+10");
        jmiSpeed1.addActionListener(this);
        jmSpeed.add(jmiSpeed1);
        jmiSpeed2=new JMenuItem("+20");
        jmiSpeed2.addActionListener(this);
        jmSpeed.add(jmiSpeed2);
        jmiSpeed3=new JMenuItem("+30");
        jmiSpeed3.addActionListener(this);
        jmSpeed.add(jmiSpeed3);
        jmb.add(jmSpeed);
        //color
        jmColor=new JMenu("Color");
        jmiRed=new JMenuItem("red");
        jmiRed.addActionListener(this);
        jmColor.add(jmiRed);
        jmiGreen=new JMenuItem("green");
        jmiGreen.addActionListener(this);
        jmColor.add(jmiGreen);
        jmiBlue=new JMenuItem("blue");
        jmiBlue.addActionListener(this);
        jmColor.add(jmiBlue);
        jmiOther=new JMenuItem("other");
        jmiOther.addActionListener(this);
        jmColor.add(jmiOther);
        jmb.add(jmColor);
        //text
        jmChar=new JMenu("Chars");
        jmiIn=new JMenuItem("input text");
        jmiIn.addActionListener(this);
        jmChar.add(jmiIn);
        jmb.add(jmChar);
        //font        
        String[] combo=GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        jc=new JComboBox<String>(combo);
        jc.addActionListener(this);
        jmb.add(jc);
        Integer[] size=new Integer[30];
        for(int i=0;i<30;i++){
            size[i]=i+1;
        }
        jc2=new JComboBox<Integer>(size);
        jc2.addActionListener(this);
        jmb.add(jc2);
        //About
        jmAbout=new JMenu("About");
        jmiMe=new JMenuItem("Me");
        jmiMe.addActionListener(this);
        jmAbout.add(jmiMe);
        jmiWhat=new JMenuItem("what is this");
        jmiWhat.addActionListener(this);
        jmAbout.add(jmiWhat);
        jmb.add(jmAbout);
        //
        jf.setJMenuBar(jmb);
        //BackGround
        jp=new JPanel();
        jp.setBackground(Color.black);
        jp.setLayout(null);
        jf.add(jp);

        char ch=' ';
        for(int i=0;i<10000;i++){
            ch=(char)i;
            text+=ch;
        }
        for(int i=0;i<n;i++){
            l8r(".",i);
        }
        for(int r=0;r<n;r++){
            jc.setSelectedItem(jl[r].getFont().getName());
        }
        jc.setSelectedItem(jl[0].getFont().getName());
        jc2.setSelectedItem(jl[0].getFont().getSize());
        jf.setVisible(true);

        try {
            for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        }catch(Exception e) {}

        down(jl);
    }
    void l8r(String s,int x){
        jl[x]=new JLabel(s);
        Random ra=new Random();
        int i=ra.nextInt(0,jf.getWidth()-30),j=ra.nextInt(0,jf.getHeight()-30);
        jl[x].setBounds(i,j,11,14);
        jl[x].setBackground(Color.black);
        jl[x].setOpaque(true);
        jl[x].setFont(new Font("Consolas",Font.PLAIN,13));
        jl[x].setHorizontalTextPosition(JLabel.CENTER);
        jl[x].setVerticalTextPosition(JLabel.CENTER);
        jp.add(jl[x]);
    }
    void down(JLabel[] jl){
        Random ra=new Random();
        int h=jf.getHeight(),w=jf.getWidth(),i=0;
        while(h==jf.getHeight() && w==jf.getWidth()){
            char ch=text.charAt(ra.nextInt(0,text.length()));
            if(i>=n){
                i=0;
            }
            if(jl[i].getY()>=jf.getHeight()){
                jl[i].setLocation(jl[i].getX(),jl[i].getY()-jf.getHeight());
            }else{
                jl[i].setLocation(jl[i].getX(),jl[i].getY()+speed);
            }
            speed=i/10+1+S;
            if(jl[i].getForeground()!=fg){
                jl[i].setForeground(fg);
            }
            jl[i].setBackground(fg);
            try{
                Thread.sleep(1);
            }catch(InterruptedException e){ }
            jl[i].setBackground(jp.getBackground());
            jl[i].setText(""+ch);
            i++;
        }
        jp.removeAll();
        jp.revalidate();
        jp.repaint();
        for(int x=0;x<n;x++){
            jl[x]=null;
        }
        for(int x=0;x<n;x++){
            l8r(".",x);
        }
        down(jl);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        //speed
        if(e.getSource()==jmiSpeed0){
            S=0;
        }
        if(e.getSource()==jmiSpeed1){
            S=10;
        }
        if(e.getSource()==jmiSpeed2){
            S=20;
        }
        if(e.getSource()==jmiSpeed3){
            S=30;
        }
        //color
        if(e.getSource()==jmiRed){
            fg=Color.red;
            jp.setBackground(new Color(10,0,0));
        }
        if(e.getSource()==jmiGreen){
            fg=Color.green;
            jp.setBackground(new Color(0,10,0));
        }
        if(e.getSource()==jmiBlue){
            fg=Color.blue;
            jp.setBackground(new Color(0,0,10));
        }
        if(e.getSource()==jmiOther){
            JColorChooser jcc=new JColorChooser();
            fg=JColorChooser.showDialog(null,"choose color",Color.black);
            Color c;
            if(fg.getRed()!=0 && fg.getGreen()!=0 && fg.getBlue()!=0){
                c=new Color(10,10,10);
            }else if(fg.getRed()!=0 && fg.getGreen()!=0){
                c=new Color(10,10,0);
            }else if(fg.getRed()!=0 && fg.getBlue()!=0){
                c=new Color(10,0,10);
            }else if(fg.getGreen()!=0 && fg.getBlue()!=0){
                c=new Color(0,10,10);
            }else if(fg.getRed()!=0){
                c=new Color(10,0,0);
            }else if(fg.getGreen()!=0){
                c=new Color(0,10,0);
            }else if(fg.getBlue()!=0){
                c=new Color(0,0,10);
            }else{
                c=new Color(0,0,0);
            }
            jp.setBackground(c);
        }
        //text
        if(e.getSource()==jmiIn){
            text=JOptionPane.showInputDialog("input text");
        }
        //font
        if(e.getSource()==jc){
            for(int i=0;i<n;i++){
                jl[i].setFont(new Font((String)jc.getSelectedItem(),Font.PLAIN,jl[i].getFont().getSize())); 
            }
        }
        if(e.getSource()==jc2){
            for(int i=0;i<n;i++){
                jl[i].setFont(new Font(jl[i].getFont().getName(),Font.PLAIN,(int)jc2.getSelectedItem())); 
                jl[i].setBounds(jl[i].getX(),jl[i].getY(),(int)jc2.getSelectedItem()+1,(int)jc2.getSelectedItem()+2);
            }
        }
        //About
        if(e.getSource()==jmiMe){
            String html1="<html>"+"<body>",html2="</body>"+"</html>";
            String h=html1+"<h5>By: A.O.S</h5><br/><h5>Created: 2024-04-09 Tuesday 21:46:52</h5><br/><h5>call me:</h5>"+html2;
            String link=html1+"<a href='https://t.me/aospro'>aospro</a>"+html2;
            JLabel me=new JLabel(h),linkLabel=new JLabel(link);
            linkLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            linkLabel.addMouseListener(new MouseAdapter(){
                @Override
                public void mouseClicked(MouseEvent ev){
                    if(Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)){
                        try{
                            Desktop.getDesktop().browse(new java.net.URI("https://t.me/aospro"));
                        }catch(Exception ex){
                            JOptionPane.showMessageDialog(null,"FAILD TO OPEN LINK!");
                            System.out.print(ex);
                        }
                    }
                }
            });
            JPanel j=new JPanel();
            j.setLayout(new BorderLayout(1,2));
            j.add(me,BorderLayout.NORTH);
            j.add(linkLabel,BorderLayout.SOUTH);
            JOptionPane.showMessageDialog(null,j,"Me",JOptionPane.INFORMATION_MESSAGE);
        }
        if(e.getSource()==jmiWhat){
            String html1="<html>"+"<head>"+"<body>",html2="</body>"+"</html>";
            String h=html1+"<h5>The Matrix BackGround, you can change:</h5><ul><li>Falling Characters</li><li>Their Speed</li><li>Color</li><li>Font</li><li>& Size</li></ul>"+html2;
            JOptionPane.showMessageDialog(null,h,"what is this?",JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
