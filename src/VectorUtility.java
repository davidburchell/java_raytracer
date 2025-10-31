
public class VectorUtility {

    public static Vector add(Vector u, Vector v){
        return u + v;
    }

    public static Vector minus(Vector u, Vector v){
        return u - v;
    }

    public static Vector vectorMultiply(Vector u, Vector v){
        return u * v;
    }

    public static Vector scalarMultiply(double t, Vector v){
        return v * t;
    }

    public static Vector scalarMultiply(Vector v, double t){
        return v * t;
    }

    public static double dot(Vector u, Vector v){
        return u.getX() * v.getX() + u.getY() * v.getY() + u.getZ() * v.getZ();
    }

    public static Vector cross(Vector u, Vector v){
        return new Vector(u.getY() * v.getZ() - u.getZ() * v.getY(),
                u.getZ() * v.getX() - u.getX() * v.getZ(),
                u.getX() * v.getY() - u.getY() * v.getX());
    }

    public static Vector unitVector(Vector v){
        return v / (v.length());
    }

    public static Vector randomUnitVector(){
        while(true){
            Vector p = Vector.random(-1, 1);
            double lensqrd = p.length_squared();
            if(1e-160 < lensqrd && lensqrd <= 1){
                return p / Math.sqrt(lensqrd);
            }
        }
    }

    public static Vector randomOnHemisphere(Vector normal){
        Vector onUnitSphere = randomUnitVector();
        if(VectorUtility.dot(onUnitSphere, normal) > 0.0){
            return onUnitSphere;
        } else {
            return -onUnitSphere;
        }
    }
}
