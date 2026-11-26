import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        Point3D[] wrld = {new Point3D(0, 50, 0, 0)};
        Point3D player = new Point3D();

        ExtPanel pnl = new ExtPanel(wrld, player);

        KeyboardFocusManager manager = KeyboardFocusManager.getCurrentKeyboardFocusManager();
        manager.addKeyEventDispatcher(pnl);

        JFrame frm = new JFrame();

        frm.add(pnl);
        frm.setSize(640, 640);
        pnl.setWH(frm.getWidth(), frm.getHeight());
        frm.setVisible(true);
        frm.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        while (true) {
            frm.repaint();
        }

    }
}
