/**
 * Noah Pouliot 2332606
 */
public class RaceBike implements Bicycle{
    int speed = 0;
    int gear = 0;

    public void changeGear(int newValue) {
        gear = newValue;
    }
    public void speedUp(int increment) {
        speed += increment;
    }
    public void applyBrakes(int decrement) {
        speed -= decrement;
    }
    public void accelerate(){
        this.changeGear(gear+2);
        this.speedUp(5);
    }
    void printStates() {
        System.out.println("Current state: Speed= " + speed + ", Gear= " + gear);
    }

    @Override
    public void showSafetyInfo() {
        System.out.println("Please where protective helmet and be aware of speed.");
    }

}
