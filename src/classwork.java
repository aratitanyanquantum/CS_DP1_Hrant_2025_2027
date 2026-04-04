//COMMENT
  class cylinder{
    private double height;
    private double radius;

    public final static double PI = 3.14;
    private static int count = 0;
    {count++;}


    public cylinder(){
        this(10,9);
    }
    public cylinder(double height, double radius){
        this.radius = radius;
        this.height = height;
    }

    private double sidearea(){
        return 2*PI*radius*radius;
    }
    private double fullarea(){
        return 2*radius*radius + sidearea();
    }
    private double Volume(){
        return PI*radius*radius *height;
    }

    private double getsidearea(){
        return sidearea();
    }
    private double getfullarea(){
        return fullarea();
    }
    private double getVolume(){
        return Volume();
    }


    public void setHeight(double height){ this.height = height;}

    public void setRadius(double radius){this.radius = radius;}


    public int getcount(){ return count; }
    public double getHeight(){ return height; }
    public double getRadius(){ return radius; }



}
public class classwork {

    cylinder blackperson67 = new cylinder();

}
