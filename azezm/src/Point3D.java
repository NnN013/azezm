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

        angle.invert();             //Из относительности расположения
        //Выражаем расположение точки относительно сферы через углы a и b (вертим точку вокруг сферы с центром O)
        double r = dist();          //r = радиус сферы
        double arcA = Math.asin(Math.abs(y)/r);
        //double a = arcA + Math.signum(y) * (1 - Math.signum(x)) * (Math.PI / 4 - arcA);
        //double b = arcB + Math.signum(y) * (1 - Math.signum(z)) * (Math.PI / 4 - arcB);
        double a = Math.signum(y) * (arcA + (1 - Geo.signum(x, z)) * (Math.PI / 2 - arcA));
        double arcB = Math.asin(Math.abs(z)/(r*Math.cos(a)));
        double b = Math.signum(z) * (arcB + (1 - Geo.signum(x)) * (Math.PI / 2 - arcB));

        //System.out.println(x + " " + Math.toDegrees(arcA) + " " + Math.toDegrees(arcA + Geo.signum(y) * (1 - Geo.signum(x , z)) * (Math.PI / 2 - arcA)));

        //System.out.println(y);

        //System.out.println(Math.toDegrees(arcB) + " " + (Geo.signum(y) * (1 - Geo.signum(x , z)) / 2) + " " + " " + Math.toDegrees(a));     //Math.toDegrees(Math.PI / 2 - arcA) +

        System.out.println(Math.toDegrees(a) + " " + Math.toDegrees(b));

        //System.out.println(angle.toString());

        angle.translate(a, b);

        x = r * Math.cos(angle.a) * Math.cos(angle.b);
        y = r * Math.sin(angle.a);
        z = r * Math.cos(angle.a) * Math.sin(angle.b);
    }

    public void paint(Graphics g, double FOV, int w) {

        double side = 2 * Math.tan(FOV) * x;
        double koeff = w/side;

        //System.out.println(w + " " + side);

        Point homo = Geo.AxisHomoTranslation(z, y, koeff, w, w);

        //System.out.println(homo.toString());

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
