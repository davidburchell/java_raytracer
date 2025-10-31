public class Interval {

    private double min;
    private double max;

    public Interval(){
        this.min = Integer.MIN_VALUE;
        this.max = Integer.MAX_VALUE;
    }
    public Interval(double min, double max){
        this.min = min;
        this.max = max;
    }

    public double size(){
        return this.max - this.min;
    }

    public boolean contains(double x){
        return this.min <= x && x <= this.max;
    }
    public boolean surrounds(double x){
        return this.min < x && x < this.max;
    }
    public double clamp(double x){
        if(x < min){
            return min;
        }
        else if(x > max){
            return max;
        }
        return x;
    }

    public double getMin(){
        return this.min;
    }
    public double getMax(){
        return this.max;
    }
}
