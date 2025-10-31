public abstract class Hittable {
    public boolean hit(Ray r, Interval ray_t, HitRecord record){
        return true;
    }
}

