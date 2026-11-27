import java.awt.*;
import javax.swing.*;

public class DrawShapes extends JPanel {
    Font font;
    Color darkGrayColor;
    Color lightGrayColor;
    Color backgroundColor;

    public DrawShapes() {
        font = new Font("Arial", Font.ITALIC, 18);
        darkGrayColor = Color.DARK_GRAY;
        backgroundColor = Color.LIGHT_GRAY;
        lightGrayColor = new Color(160, 160, 160); // abu-abu sedang
        setBackground(backgroundColor);
    }

    @Override
    protected void paintComponent(Graphics graph) {
        super.paintComponent(graph);
        graph.setFont(font);
        graph.setColor(Color.BLACK);
        graph.drawString("Draw Shapes", 90, 20);

        graph.setColor(darkGrayColor);
        graph.drawRect(120, 120, 120, 120);
        graph.fillRect(115, 115, 90, 90);

        graph.setColor(Color.BLACK);
        graph.fillArc(110, 110, 50, 50, 0, 360);

        graph.setColor(Color.WHITE);
        graph.drawRect(50, 50, 50, 50);
        graph.fillRect(50, 50, 60, 60);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Draw Shapes - Hitam Putih Abu-abu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(320, 320);
        frame.add(new DrawShapes());
        frame.setVisible(true);
    }
}