public class car {
    int noOfWheels;
    String color;
    String carname;
    int CurrentFuel;
    int noOfSeat =6;
    int age;
    static int agee = 18;
    public void drive() {
        System.out.println("Hello World");

    }
    public car(String carname) {
        this.carname = carname;
        System.out.println("Hello World");
        

    }
    @Override
    public String toString() {
        return "car name =" + carname;
    }

    public static void main(String[] args) {
        car carr = new car("Swift");
        carr.noOfSeat = 4;
        System.out.println(carr.noOfSeat);
        // System.out.println(age); // Non Static member don't have Himmat
        System.out.println(agee);
        carr.drive();
        System.out.println(carr.toString());
        System.out.println(carr);
        
    }
    
}
