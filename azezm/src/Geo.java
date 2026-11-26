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

    static Point AxisHomoTranslation(double x, double y, double k, int w, int h) {
        return new Point((int)((x - w/2) *k + w/2), (int)((y - h/2) * k + h/2));
    }

}
