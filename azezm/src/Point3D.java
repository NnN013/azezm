import javafx.scene.paint.*;

import java.awt.*;
import java.awt.Color;

/**
 * Created by kiselevti.28 on 20.11.2026.
 */
public class Point3D {

    int id = -1;

    double x;
    double y;
    double z;

    final int R = 10;            //РУДИМЕНТ

    public Point3D(int id, double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;

        this.id = id;
    }

    public Point3D() {              //ДЛЯ ИГРОКА / БАЗОВОЙ ТОЧКИ
        x = 0;
        y = 0;
        z = 0;
    }

    public void translate(double x, double y, double z, double k) {
        this.x += x*k;
        this.y += y*k;
        this.z += z*k;
    }

    public void translate(Point3D p, double k) { translate(p.x, p.y, p.z, k); }
    public void translate(Vector3D v, double k) { translate(v.x, v.y, v.z, k);}


    public double dist() {
        return Math.sqrt(x*x + y*y + z*z);
    }

    static double dist(Point3D p) {
        return Math.sqrt(p.x*p.x + p.y*p.y + p.z*p.z);
    }

    static double dist(Point3D p1, Point3D p2) {
        p1.translate(p2, -1);
        return dist(p1);
    }

    public void sphereTranslation(Angle3D angle) {

        //Выражаем расположение точки относительно сферы через углы a и b
        double d = dist();
        double a = Math.asin(y/d);
        double b = Math.asin(z/(d*Math.cos(a)));

        angle.translate(a, b);

        x = d * Math.cos(angle.a) * Math.cos(angle.b);
        y = d * Math.sin(angle.a);
        z = d * Math.cos(angle.a) * Math.sin(angle.b);
    }

    public void paint(Graphics g, double FOV, int w) {

        double side = 2 * Math.tan(FOV) * x;
        double koeff = w/side;

        //System.out.println(w + " " + koeff);

        Point homo = Geo.AxisHomoTranslation(z + w/2, y + w/2, koeff, w, w);

        System.out.println(homo.toString());

        g.setColor(Color.WHITE);

        g.fillOval(homo.x - R, homo.y - R, R*2, R*2);

    }

    @Override
    public String toString() {
        return "Point3D{" +
                "id=" + id +
                ", x=" + x +
                ", y=" + y +
                ", z=" + z +
                '}';
    }
}
