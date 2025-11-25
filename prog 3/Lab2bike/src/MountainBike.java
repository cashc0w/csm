/**
 * Noah Pouliot 2332606
 */
public class MountainBike implements Bicycle {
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
    public void goUphill(){
        this.changeGear(gear-1);
        speed/=2;
    }
    public void goDownhill(){
        this.changeGear(gear+1);
        speed*=2;
    }
    void printStates() {
        System.out.println("Current state: Speed= " + speed + ", Gear= " + gear);
    }

    @Override
    public void showSafetyInfo() {
        System.out.println("Please wear appropriate gear. Test brakes before using.");
    }
}
