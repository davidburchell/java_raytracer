public class Vector {

    private double x;
    private double y;
    private double z;

    public Vector() {
        this.x = 0;
        this.y = 0;
        this.z = 0;
    }

    public Vector(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector plus(Vector v){
//        x += v.getX();
//        y += v.getY();
//        z += v.getZ();
//        return this;
        return new Vector (x + v.getX(), y + v.getY(), z + v.getZ());
    }

    public Vector minus(Vector v){
//        x -= v.getX();
//        y -= v.getY();
//        z -= v.getZ();
//        return this;
        return new Vector (x - v.getX(), y - v.getY(), z - v.getZ());
    }

    public Vector times(double t){
//        x *= t;
//        y *= t;
//        z *= t;
//        return this;
        return new Vector (x * t, y * t, z * t);
    }

    public Vector times(Vector v){
//        x *= v.getX();
//        y *= v.getY();
//        z *= v.getZ();
//        return this;
        return new Vector (x * v.getX(), y * v.getY(), z * v.getZ());
    }

    public Vector div(double t) {
//        x /= t;
//        y /= t;
//        z /= t;
//        return this;
        return new Vector (x * ( 1 / t), y * ( 1 / t), z * ( 1 / t));
    }

    public Vector unaryMinus(){
        return new Vector(-this.x, -this.y, -this.z);
    }

    public double length(){
        return Math.sqrt(length_squared());
    }

    public double length_squared() {
        return x*x + y*y + z*z;
    }

    public static Vector random(){
        return new Vector(Utility.random_double(), Utility.random_double(), Utility.random_double());
    }
    public static Vector random(double min, double max){
        return new Vector(Utility.random_double(min, max), Utility.random_double(min, max), Utility.random_double(min, max));
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getZ() {
        return z;
    }

    public void setZ(double z) {
        this.z = z;
    }

    public void setX(double x) {
        this.x = x;
    }
}
