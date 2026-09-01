import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/** A first Java 2D exercise: draw a square at the centre of a panel. */
public final class Square extends JPanel {
    private static final int PANEL_WIDTH = 600;
    private static final int PANEL_HEIGHT = 500;
    private static final int SIDE_LENGTH = 120;

    public Square() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        int x = (getWidth() - SIDE_LENGTH) / 2;
        int y = (getHeight() - SIDE_LENGTH) / 2;
        graphics.setColor(new Color(35, 99, 176));
        graphics.fillRect(x, y, SIDE_LENGTH, SIDE_LENGTH);
        graphics.setColor(Color.BLACK);
        graphics.drawRect(x, y, SIDE_LENGTH, SIDE_LENGTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("CSC360 — Centred Square");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setContentPane(new Square());
            window.pack();
            window.setLocationByPlatform(true);
            window.setVisible(true);
        });
    }
}
