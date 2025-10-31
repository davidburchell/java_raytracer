import java.io.IOException;

public class appmain {

    public static void main(String [] args) throws IOException {

        HittableObjects world = new HittableObjects();

        world.addToList(new Sphere(new Vector(0, -100.5, -1), 100));
        world.addToList(new Sphere(new Vector(0, 0, -1), 0.5));

        System.out.println("running ...");

        Camera cam = new Camera();
        cam.aspect_ratio = 16.0 / 9.0;
        cam.imagewidth = 400;
        cam.sample_per_pixel = 10;
        cam.max_depth = 50;

        cam.render(world, "picture3.ppm");
    }
}
