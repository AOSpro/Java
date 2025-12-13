// Start:🕒 2025-09-27 Saturday 23:47:13
// Owner:🔧 AOSpro
// Call: 📞 t.me/aospro
//connect 4 game logic📌
/*old date
Start: 2024-02-25 Sunday 00:18:14
Owner: AOSpro
Call: t.me/aospro
*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
public class Match {
    private final JLabel[][] jl;
    private final int s;
    private int lastI;
    public Match(JLabel[][] lbl, int size, Color fg, Color bg, MouseListener ml, JPanel jp) {
        jl = lbl;
        s = size;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                jl[i][j] = new JLabel(" ");
                jl[i][j].setForeground(fg);
                jl[i][j].setBackground(bg);
                jl[i][j].setOpaque(true);
                jl[i][j].addMouseListener(ml);
                jl[i][j].setFont(new Font("Consolas", Font.PLAIN, 20));
                jp.add(jl[i][j]);
            }
        }
    }
    // Reset board
    public void again(Color fg, Color bg) {
        for (int i = 0; i < s; i++) {
            for (int j = 0; j < s; j++) {
                JLabel cell = jl[i][j];
                cell.setText(" ");
                cell.setForeground(fg);
                cell.setBackground(bg);
            }
        }
    }
    // Get clicked cell coordinates
    public String click(MouseEvent e) {
        Object src = e.getSource();
        for (int i = 0; i < s; i++) {
            for (int j = 0; j < s; j++) {
                if (src == jl[i][j]) {
                    return i + "," + j;
                }
            }
        }
        return "";
    }
    public int lastI() {
        return lastI;
    }
    // Drop piece in column j
    public void down(int j, Color bg, Color p) {
        for (int row = s - 1; row >= 0; row--) {
            if (jl[row][j].getBackground().equals(bg)) {
                jl[row][j].setBackground(p);
                lastI = row;
                return;
            }
        }
    }
    // Alternate between two colors
    public Color swap(Color p, Color p1, Color p2, Color bg, int j) {
        if (!jl[0][j].getBackground().equals(bg)) return bg;
        return p.equals(p1) ? p2 : p1;
    }
    // Utility setters/getters
    public void setBG(int i, int j, Color c) { jl[i][j].setBackground(c); }
    public void setFG(int i, int j, Color c) { jl[i][j].setForeground(c); }
    public boolean isBG(int i, int j, Color c) { return jl[i][j].getBackground().equals(c); }
    public boolean isFG(int i, int j, Color c) { return jl[i][j].getForeground().equals(c); }
    // Core line checker
    private boolean checkLine(int row, int col, int dRow, int dCol) {
        int count = 0;
        int[][] pos = new int[4][2];
        Color target = jl[row][col].getBackground();
        for (int i = row, j = col; i >= 0 && i < s && j >= 0 && j < s; i += dRow, j += dCol) {
            if (jl[i][j].getBackground().equals(target)) {
                if (count < 4) {
                    pos[count][0] = i;
                    pos[count][1] = j;
                }
                if (++count == 4) {
                    for (int k = 0; k < 4; k++) {
                        jl[pos[k][0]][pos[k][1]].setText("Win");
                        jl[pos[k][0]][pos[k][1]].setForeground(Color.GREEN);
                    }
                    return true;
                }
            } else {
                count = 0;
            }
        }
        return false;
    }
    // Main diagonal ↘ and ↖
    public boolean inMain(int row, int col) {
        return checkLine(row, col, -1, -1) || checkLine(row, col, +1, +1);
    }
    // Secondary diagonal ↗ and ↙
    public boolean inSec(int row, int col) {
        return checkLine(row, col, -1, +1) || checkLine(row, col, +1, -1);
    }
    // Horizontal
    public boolean inLine(int row, int col) {
        return checkLine(row, col, 0, +1) || checkLine(row, col, 0, -1);
    }
    // Vertical
    public boolean inRow(int row, int col) {
        return checkLine(row, col, +1, 0) || checkLine(row, col, -1, 0);
    }
    // Combined win check
    public boolean inDiam(int row, int col) {
        return inMain(row, col) || inSec(row, col) || inLine(row, col) || inRow(row, col);
    }
}
