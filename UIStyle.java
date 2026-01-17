
import javax.swing.*;
import java.awt.*;

public class UIStyle {

    public static final Color BG_COLOR = new Color(245, 248, 250);
    public static final Color BUTTON_COLOR = new Color(100, 149, 237);
    public static final Color BUTTON_TEXT_COLOR = Color.WHITE;


    public static void styleFrame(JFrame frame) {
        frame.getContentPane().setBackground(BG_COLOR);
    }

    public static void styleButton(JButton button) {
        button.setBackground(BUTTON_COLOR);
        button.setForeground(BUTTON_TEXT_COLOR);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }

    public static void stylePanel(JPanel panel) {
        panel.setBackground(BG_COLOR);
    }
}
