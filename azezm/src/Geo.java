import java.awt.*;

/**
 * Created by kiselevti.28 on 21.11.2026.
 */
public class Geo {

//    static double angleKoeff(double x) {
//        if (x == 0) { return 0; }
//        else if (x == 180) {return 0;}
//        return Math.sin(Math.toRadians(x));
//    }

    public static Point AxisHomoTranslation(double z, double y, double k, int w, int h) {
        if (k < 0) return new Point(-1000, -1000);              //если точка ЗА камерой - не рисуем
        return new Point((int)(w/2 + z*k), (int)(h/2 - y*k));
    }

    public static double signum (double d) {
        if (d == 0) return 1;
        return Math.signum(d);
    }

    public static double signum (double x, double z) {
        if (x == 0) return signum(z);
        return signum(x);
    }

}
