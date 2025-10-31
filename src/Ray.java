public class Ray {

    private Vector origin;
    private Vector direction;

    public Ray() {
        origin = new Vector();
        direction = new Vector();
    }

    public Ray(Vector origin, Vector direction){
        this.origin = origin;
        this.direction = direction;
    }

    public Vector at(double t){
        return origin + (direction * t);
    }

    public Vector getOrigin() {
        return origin;
    }

    public void setOrigin(Vector origin) {
        this.origin = origin;
    }

    public Vector getDirection() {
        return direction;
    }

    public void setDirection(Vector direction) {
        this.direction = direction;
    }
}
