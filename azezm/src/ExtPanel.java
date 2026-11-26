import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

/**
 * Created by kiselevti.28 on 20.11.2026.
 */
public class ExtPanel extends JPanel implements KeyEventDispatcher {

    Point3D[] world;
    //Point3D player;
    int w;
    int h;

    //PLAYER PARAMS
    Point3D player;
    Vector3D playerSpd = new Vector3D();
    double pSpd = 0.1;
    //Angle3D playerAngle = new Angle3D();


    int keyCode = 0;

    double sense = Math.PI/3600;        // 0.1* в градусах
    double FOV = Math.PI/12;            // 30* в градусах

    public ExtPanel(Point3D[] world, Point3D player) {

        this.world = world;
        this.player = player;

        for (Point3D p: world) { p.translate(player ,1); }          //Смещаем все точки на стартовую позицию игрока (т.к. дальнеший просчёт будет строиться на относительном перемещении)

    }

    public void setWH(int w, int h) {
        this.w = w;
        this.h = h;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.fillRect(0 ,0, w, h);

        //System.out.println(keyCode);

        Angle3D plAngChange = new Angle3D();

        switch (keyCode) {

            case 37: { plAngChange.translate(0, -sense); break; }            //LEFT
            case 38: { plAngChange.translate(sense, 0); break; }           //UP
            case 39: { plAngChange.translate(0, sense); break; }            //RIGHT
            case 40: { plAngChange.translate(-sense, 0); break; }           //DOWN

            case 87: { playerSpd.x = pSpd; break; }            //W
            case 83: { playerSpd.x = -pSpd; break; }           //S
            case 65: { playerSpd.z = -pSpd; break; }            //A
            case 68: { playerSpd.z = pSpd; break; }           //D
            case 81: { playerSpd.y = -pSpd; break; }            //Q
            case 69: { playerSpd.y = pSpd; break; }           //E
            case 0: { playerSpd.set(0, 0, 0); break; }

        }

        //playerAngle.translate(plAngChange);

        //System.out.println(playerSpd.toString());

        for (Point3D p: world) {
            p.translate(playerSpd, -1); p.sphereTranslation(plAngChange); p.paint(g, FOV, w); //System.out.println(p.toString());
        }



    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent e) {


        if (e.getID() == KeyEvent.KEY_PRESSED) {
            keyCode = e.getKeyCode();
        }else if (e.getID() == KeyEvent.KEY_RELEASED) { keyCode = 0; }

        return false;
    }
}
