class Distance{

    private int feet;
    private int inches;

    Distance(int feet, int inches) {    //parameterized constructor
        this.feet = feet;
        this.inches = inches;
    }

    Distance() {      //no-argument constructor`
        this.feet = 0;
        this.inches = 0;
    }

    int getFeet() {
        return feet;
    }

    int getInches() {
        return inches;
    }

    void setFeet(int feet) {
        this.feet = feet;
    }

    void setInches(int inches) {
        this.inches = inches;
    }

    int addDistance(Distance d) {
        this.feet += d.getFeet();
        this.inches += d.getInches();

        if(this.inches >= 12){
            this.feet++;
            this.inches -=12;  //inches =inches-12
        }
        return 0;
    }

    int subtractDistance(Distance d) {
        this.feet-=d.getFeet();
        if((this.inches -= d.getInches())<0) {
        this.feet -=1;
        this.inches +=12;
        }
        return 0;
    }

    int displayDistance() {
        System.out.println("Distance: " + feet + " feet " + inches + " inches");
        return 0;
    }

}

public class MyDistance {
    public static void main(String[] args) {
        System.out.println("This code is compiled by Safal Maharjan");
        Distance dist1 = new Distance(7, 3);
        Distance dist2 = new Distance(3, 11);
        dist1.addDistance(dist2);
        dist1.displayDistance();

        dist1.subtractDistance(dist2);
        dist1.displayDistance();
    }
}