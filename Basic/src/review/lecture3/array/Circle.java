package review.lecture3.array;
import java.lang.Math;
public class Circle{
    private double radius;
    public Circle(){}
    public Circle(double radius){
        this.radius = radius;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }
    public double getRadius(){
        return radius;
    }
    public double getAreas(){
        return Math.PI * radius * radius;
    }
}
