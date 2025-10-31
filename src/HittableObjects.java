import java.util.ArrayList;
import java.util.List;

public class HittableObjects extends Hittable{

    private List<Hittable> hittableList;

    public HittableObjects(){
        hittableList = new ArrayList<>();
    }
    public HittableObjects(Hittable hittableObject){
        hittableList = new ArrayList<>();
        hittableList.add(hittableObject);
    }

    public void addToList(Hittable hittableObject){
        hittableList.add(hittableObject);
    }
    public void clear(){
        hittableList.clear();
    }

    public boolean hit(Ray r, Interval ray_t, HitRecord record){
        HitRecord temprecord = new HitRecord();
        boolean hit_anything = false;
        double closest_so_far = ray_t.getMax();

        for(Hittable object : hittableList){
            if(object.hit(r, new Interval(ray_t.min, closest_so_far), temprecord)){
                hit_anything = true;
                closest_so_far = temprecord.t;

                record.normal = temprecord.normal;
                record.point = temprecord.point;
                record.front_face = temprecord.front_face;
                record.t = temprecord.t;
            }
        }

        return hit_anything;
    }
}
