class glan{
    private double height;
    private double radius;
    private static double pi = 3.14;
    static  int count =0;
    glan(double height, double radius){
        this.height = height;
        this.radius = radius;
        count++;
    }
    double sidearea(){
        return 2*pi*radius*height;
    }
    double fullarea(){
        return ((this.sidearea())+(2*pi*radius*radius));
    }
    double volume(){
        return pi*radius*radius*height;
    }

    static boolean equality(glan one,glan two){
        if (one.height == two.height && one.radius == two.radius){
            return true;
        }
        return false;
    }
}
public class homework {
    static void main(String[] args) {
    }
}
