// Start:🕒 2025-09-29 Monday 22:20:36
// Owner:🔧 AOSpro
// Call: 📞 t.me/aospro
// matrix movie📌
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
public class NewMatrix implements ActionListener {
    private JFrame frame;
    private JPanel canvas;
    private JLabel[] labels;
    private JComboBox<String> fontBox;
    private JComboBox<Integer> sizeBox;
    private Timer timer;
    private String textPool = "";
    private Color fgColor = new Color(0, 255, 70); // Matrix green
    private int speed = 10; // default visible speed
    private final int labelCount;
    public static void main(String[] args) {
        SwingUtilities.invokeLater(NewMatrix::new);
    }
    public NewMatrix() {
        frame = new JFrame("The Matrix");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        labelCount = frame.getWidth() * 2 / 3; // number of falling characters
        labels = new JLabel[labelCount];
        canvas = new JPanel(null); // null layout → absolute positioning
        canvas.setBackground(Color.BLACK);
        frame.add(canvas);
        setupTextPool();   // fill textPool with ASCII characters
        setupLabels();     // create and place labels randomly
        setupMenuBar();    // add menus for customization
        frame.setVisible(true);
        startAnimation();  // begin falling text
    }
    private void setupTextPool() {
        for (char ch = 33; ch < 127; ch++)textPool += ch;
    }
    private void setupLabels() {
        Random rand = new Random();
        for (int i = 0; i < labelCount; i++) {
            JLabel label = new JLabel(".");
            label.setFont(new Font("Consolas", Font.PLAIN, 18));
            label.setForeground(fgColor);
            label.setBounds(rand.nextInt(frame.getWidth() - 20),
                    rand.nextInt(frame.getHeight() - 20),
                    20, 20);
            label.setOpaque(true);
            label.setBackground(Color.BLACK);
            labels[i] = label;
            canvas.add(label);
        }
    }
    private void setupMenuBar() {
        JMenuBar bar = new JMenuBar();
        // Speed menu
        JMenu speedMenu = new JMenu("Speed");
        for (int s : new int[]{5, 10, 20, 30}) {
            JMenuItem item = new JMenuItem("+" + s);
            item.addActionListener(e -> speed = s);
            speedMenu.add(item);
        }
        // Color menu
        JMenu colorMenu = new JMenu("Color");
        addColorItem(colorMenu, "Red", Color.RED);
        addColorItem(colorMenu, "Green", new Color(0, 255, 70));
        addColorItem(colorMenu, "Blue", Color.CYAN);
        JMenuItem customColor = new JMenuItem("Custom");
        customColor.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(null, "Choose Color", fgColor);
            if (chosen != null) fgColor = chosen;
        });
        colorMenu.add(customColor);
        // Text menu
        JMenu textMenu = new JMenu("Text");
        JMenuItem inputText = new JMenuItem("Input");
        inputText.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter text:");
            if (input != null && !input.isEmpty()) textPool = input;
        });
        textMenu.add(inputText);
        // Font selector
        fontBox = new JComboBox<>(GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames());
        fontBox.addActionListener(this);
        // Size selector
        sizeBox = new JComboBox<>();
        for (int i = 8; i <= 30; i++) sizeBox.addItem(i);
        sizeBox.setSelectedItem(18);
        sizeBox.addActionListener(this);
        bar.add(speedMenu);
        bar.add(colorMenu);
        bar.add(textMenu);
        bar.add(fontBox);
        bar.add(sizeBox);
        frame.setJMenuBar(bar);
    }
    private void addColorItem(JMenu menu, String name, Color color) {
        JMenuItem item = new JMenuItem(name);
        item.addActionListener(e -> fgColor = color);
        menu.add(item);
    }
    private void startAnimation() {
        timer = new Timer(100, e -> { //Runs every 50 ms.
            Random rand = new Random();
            for (JLabel label : labels) {
                int y = label.getY() + speed;
                if (y > frame.getHeight()) y = 0;
                label.setLocation(label.getX(), y);
                label.setText(String.valueOf(textPool.charAt(rand.nextInt(textPool.length()))));
                label.setForeground(fgColor);
            }
        });
        timer.start();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        for (JLabel label : labels) {
            label.setFont(new Font((String) fontBox.getSelectedItem(),
                        Font.PLAIN,
                        (int) sizeBox.getSelectedItem()));
        }
    }
}
