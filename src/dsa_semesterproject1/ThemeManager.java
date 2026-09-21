
package dsa_semesterproject1;

import java.awt.Color;
import java.awt.Window;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import com.formdev.flatlaf.FlatDarkLaf;

public class ThemeManager{
    public static Color background = new Color(22, 0, 37);
    public static Color accent = new Color(202, 95, 249);
    
    public static void applyTheme(Color bg, Color accent) {

    ThemeManager.background = bg;
    ThemeManager.accent = accent;
    
    UIManager.put("TextField.background", bg);
    UIManager.put("TextField.foreground", accent);
    UIManager.put("TextField.caretForeground", accent);
    UIManager.put("TextField.selectionBackground", accent);
    UIManager.put("TextField.selectionForeground", bg);
    UIManager.put("TextField.borderColor", accent);
    UIManager.put("TextField.focusedBorderColor", accent);
    UIManager.put("Button.arc", 999);
    UIManager.put("Button.background", bg);
    UIManager.put("Button.foreground", accent);
    UIManager.put("Button.hoverBackground", accent);
    UIManager.put("Button.hoverForeground", bg);
    UIManager.put("Button.borderColor", bg);
    UIManager.put("Panel.background", accent);   
    UIManager.put("Label.foreground", bg);
    UIManager.put("Label.background", accent);
    UIManager.put("Button.hoverBorderColor",bg);
    //UIManager.put("Button.focusedBorderColor", bg);

try {
        UIManager.setLookAndFeel(new FlatDarkLaf());
    } catch (Exception e) {
        e.printStackTrace();
    }

    for (Window w : Window.getWindows()) {
        SwingUtilities.updateComponentTreeUI(w);
        w.revalidate();
        w.repaint();
    }
}
    
}

