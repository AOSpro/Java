// Start: 2024-02-09 Friday 15:37:46
// Owner: AOSpro
// Call: t.me/aospro

import java.awt.*;
import javax.swing.*;

public class snakeJF{
    snakeJP s=new snakeJP();
    public snakeJF(){
        JFrame jf=new JFrame();
        jf.getContentPane().setBackground(Color.black);
        jf.setTitle("Snake");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setResizable(false);
        jf.add(s);
        jf.pack();
        jf.setLocationRelativeTo(null);
        jf.setVisible(true);
    }
}
