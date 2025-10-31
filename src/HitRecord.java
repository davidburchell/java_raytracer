public class HitRecord {
    public Vector point;
    public Vector normal;
    public double t;
    public boolean front_face;

    public void set_face_normal(Ray r, Vector outward_normal){
        // outward_normal should have normal length

        front_face = VectorUtility.dot(r.getDirection(), outward_normal) < 0;
        normal = front_face ? outward_normal : -outward_normal;
    }
}
