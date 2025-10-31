import java.io.FileWriter;

public class Camera {

    public double aspect_ratio = 1.0;
    public int imagewidth = 100;
    public int sample_per_pixel = 10;
    public int max_depth = 10;

    private int imageheight;
    private double pixel_samples_scale;
    private Vector center;
    private Vector pixel00_loc;
    private Vector pixel_delta_u;
    private Vector pixel_delta_v;

    private Vector rayColor(Ray r, int depth, Hittable world, HitRecord hr){
        if(depth <= 0){
            return new Vector(0, 0, 0);
        }

        if(world.hit(r, new Interval(0.0001, Integer.MAX_VALUE), hr)){
            Vector direction = hr.normal + VectorUtility.randomUnitVector();
            return 0.5 * rayColor(new Ray(hr.point, direction), depth-1, world, hr);
        }

        Vector unitdirection = VectorUtility.unitVector(r.getDirection());
        double a = 0.5 * (unitdirection.getY() + 1.0);
        return (1.0-a) * new Vector(1.0, 1.0, 1.0) + a * new Vector(0.5, 0.7, 1.0);
    }

    private double linear_to_gamma(double linear_component){
        if(linear_component > 0){
            return Math.sqrt(linear_component);
        }
        return 0;
    }
    private void writeColor(FileWriter picture, Vector pixelColor){
        double r = pixelColor.getX();
        double g = pixelColor.getY();
        double b = pixelColor.getZ();

        r = linear_to_gamma(r);
        g = linear_to_gamma(g);
        b = linear_to_gamma(b);

        Interval intensity = new Interval(0.000, 0.999);
        int ir = (int) (256 * intensity.clamp(r));
        int ig = (int) (256 * intensity.clamp(g));
        int ib = (int) (256 * intensity.clamp(b));

        String towrite = ir + " " + ig + " " + ib + "\n";

        picture.write(towrite);
    }

    private Ray getRay(int i, int j){
        Vector offset = sample_square();
        Vector pixel_sample = pixel00_loc
                + ((i + offset.getX()) * pixel_delta_u)
                + ((j + offset.getY()) * pixel_delta_v);

        Vector rayOrigin = center;
        Vector rayDirection = pixel_sample - rayOrigin;
        return new Ray(rayOrigin, rayDirection);
    }

    private Vector sample_square(){
        return new Vector(Utility.random_double() - 0.5, Utility.random_double() - 0.5, 0.0);
    }

    private void initialize(){
        imageheight = (int) (imagewidth / aspect_ratio);
        imageheight = Math.max(imageheight, 1);

        pixel_samples_scale = 1.0 / sample_per_pixel;

        double focallength = 1.0;
        double viewportheight = 2.0;
        double viewportwidth = viewportheight * ((double)imagewidth / imageheight);
        center = new Vector(0, 0, 0);

        Vector viewport_u = new Vector(viewportwidth, 0, 0);
        Vector viewport_v = new Vector(0, -viewportheight, 0);
        pixel_delta_u =  viewport_u / imagewidth;
        pixel_delta_v = viewport_v / imageheight;

        Vector viewport_upper_left = center - (new Vector (0, 0, focallength)) - (viewport_u / 2) - (viewport_v / 2);
        pixel00_loc = viewport_upper_left + 0.5 * (pixel_delta_u * pixel_delta_v);
    }

    public void render(Hittable world, String filename){
        initialize();

        FileWriter picture = new FileWriter(filename);

        picture.write("P3\n" + imagewidth + ' ' + imageheight + "\n255\n");
        for (int j = 0; j < imageheight; j++) {
            for (int i = 0; i < imagewidth; i++) {

                Vector pixelColor = new Vector(0.0, 0.0, 0.0);
                HitRecord hr = new HitRecord();
                for(int lcv = 0; lcv < sample_per_pixel; lcv ++){
                    Ray r = getRay(i, j);
                    pixelColor += rayColor(r, max_depth, world, hr);
                }
                writeColor(picture, pixel_samples_scale * pixelColor);
            }
        }

        picture.close();
    }
}
