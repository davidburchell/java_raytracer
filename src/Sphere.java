public class Sphere extends Hittable{

    private Vector center;
    private double radius;

    public Sphere(Vector center, double radius){
        this.center = center;
        this.radius = radius;
    }

    public boolean hit(Ray r, Interval ray_t, HitRecord record){
        Vector oc = center - r.getOrigin();
        double a = r.getDirection().length_squared();
        double h = VectorUtility.dot(r.getDirection(), oc);
        double c = oc.length_squared() - radius * radius;
        double discriminant = h * h - a * c;

        if(discriminant < 0){
            return false;
        }

        double sqrtd = Math.sqrt(discriminant);

        double root = (h - sqrtd) / a;
        if (!ray_t.surrounds(root)) {
            root = (h + sqrtd) / a;
            if (!ray_t.surrounds(root))
                return false;
        }

        record.t = root;
        record.point = r.at(record.t);
        Vector outward_normal = (record.point - center) / radius;
        record.set_face_normal(r, outward_normal);

        return true;
    }
}
