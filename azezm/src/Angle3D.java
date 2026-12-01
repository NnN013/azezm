/**
 * Created by kiselevti.28 on 23.11.2026.
 */
public class Angle3D {

    double a;           //угол от плоскости XOZ
    double b;           //угол от плоскости YOX

    public Angle3D(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public Angle3D() {
        this.a = 0;
        this.b = 0;
    }

    public void translate(double a, double b) {
        this.a += a;
        this.b += b;
    }

    public void translate(Angle3D angle) { translate(angle.a, angle.b); }

    public void invert() { a = -a; b = -b; }

    @Override
    public String toString() {
        return "Angle3D{" +
                "a=" + Math.toDegrees(a) +
                ", b=" + Math.toDegrees(b) +
                '}';
    }
}
