class Point{
    int x,y;
    Point (int x, int y){
        this.x = x;
        this.y = y;
    }
    void displayCoordnates() {
            System.out.println("(" + x + "," + y + ")" );
    }

    double getDistance(Point p) {
        //this.x   p.x
        //this.y   p.y

        return Math.sqrt(Math.pow(p.x - this.x,2) + Math.pow(p.y - this.y,2));
    }
}
public class DistanceCalculation {
    public static void main(String[] args){
        System.out.println("This Code is Compiled by saimon");
        Point p1 = new Point (0,0);
        Point p2 = new Point (2,3);
        System.out.print("Coordinates of p1 is : ");
        p1.displayCoordnates();
        System.out.print("Coordinates of p2 is : ");
        p2.displayCoordnates();


        System.out.println("The distance is : "+ p1.getDistance(p2));



    }
}
