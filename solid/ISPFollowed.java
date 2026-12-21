import java.util.*;

public class ISPFollowed{
    public static void main(String arg[]){
       TwoDimensionShape s=new Square(12);
       TwoDimensionShape r=new Rectangle(6,3);
       ThreeDimensionShape c=new Cube(4);

        System.out.println("Square Area: "    + s.Area());
        System.out.println("Rectangle Area: " + r.Area());
        System.out.println("Cube Area: "      + c.Area());
        System.out.println("Cube Volume: "    + c.Volume());
    }
}

// 3D Shape and 2D Shape -> Rectangle, Square, Cube 
// Area() and volume()

interface  ThreeDimensionShape{
    double Volume ();
    double Area();

}
interface  TwoDimensionShape{
     double Area();

}
class Rectangle implements TwoDimensionShape {
    private double length,width;

    Rectangle(double length,double width){
        this.length=length;
        this.width=width;

    }
    @Override
    public double Area(){
        return length*width;
    }

}
class Square implements TwoDimensionShape{
   private double side;

   Square(double s){
    this.side=s;
   }

   @Override
   public double Area(){
          return side*side;
   }

}
class Cube implements  ThreeDimensionShape{
    private double side;

    Cube(double side){
        this.side=side;
    }
    @Override
    public double Area(){
        return 6*side*side;
    }
    @Override
    public double Volume(){
        return side*side*side;
    }

}

