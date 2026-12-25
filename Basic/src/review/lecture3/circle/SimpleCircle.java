package review.lecture3.circle;

public class SimpleCircle{
    private double radius;
    public SimpleCircle(){
    }
    public SimpleCircle(double radius){
        this.radius = radius;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }
    public double getRadius(){
        return radius;
    }
    public double getAreas(){
        return 3.14 * radius * radius;
    }
    public double getPerimeter(){
        return 2 * 3.14 * radius;
    }
}
