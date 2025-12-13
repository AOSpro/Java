// Start:🕒 2025-09-27 Saturday 23:47:13
// Owner:🔧 AOSpro
// Call: 📞 t.me/aospro
//connect 4 game📌
/*old date
// Start: 2024-02-24 Saturday 14:47:30
// Owner: AOSpro
// Call: t.me/aospro
*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Connect4 implements MouseListener {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Connect4::new);
    }
    private final Color bgP = Color.GRAY, bgB = Color.BLACK, fg = Color.WHITE;
    private final Color p1 = Color.BLUE, p2 = Color.YELLOW;
    private Color current = p2, last;
    private final JFrame jf;
    private final JPanel jp;
    private final JLabel[][] jl = new JLabel[7][7];
    private final Match m;
    public Connect4() {
        jf = new JFrame("Connect 4");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setSize(500, 500);
        jf.setLocationRelativeTo(null);
        jp = new JPanel();
        jp.setBackground(bgP);
        jp.setLayout(new GridLayout(7, 7, 2, 2));
        jf.add(jp);
        m = new Match(jl, 7, fg, bgB, this, jp);
        jf.setVisible(true);
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        if (jf.getTitle().equals("Connect 4")) {
            String coords = m.click(e);
            if (coords.isEmpty()) return;
            int row = coords.charAt(0) - '0';
            int col = coords.charAt(2) - '0';
            current = m.swap(current, p1, p2, bgB, col);
            if (!current.equals(bgB)) {
                last = current;
                jp.setBackground(current);
                m.down(col, bgB, current);
                win(m.lastI(), col);
            } else {
                current = last;
            }
        } else {
            jf.setTitle("Connect 4");
            m.again(fg, bgB);
        }
    }
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    private void win(int i, int j) {
        if (m.inDiam(i, j)) {
            String winner = (current == p1) ? "p1" : "p2";
            jf.setTitle(winner + " won! click to play again");
            return;
        }
        int filled = 0;
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (!jl[r][c].getBackground().equals(bgB)) {
                    filled++;
                }
            }
        }
        if (filled == 49) {
            jf.setTitle("draw! click to play again");
        }
    }
}
