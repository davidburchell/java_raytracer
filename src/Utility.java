public class Utility {

    public static double degrees_to_radians(double degrees){
        return degrees * Math.PI / 180.0;
    }

    public static double random_double(){
        return Math.random();
    }
    public static double random_double(double min, double max){
        return min + (max - min) * random_double();
    }
}
