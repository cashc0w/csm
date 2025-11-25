/**
 * Noah Pouliot 2332606
 */
public class BicycleDemo {
    public static void main(String[] args) {
        RaceBike raceBike=new RaceBike();
        raceBike.showSafetyInfo();
        raceBike.printStates();
        raceBike.speedUp(3);
        raceBike.changeGear(3);
        raceBike.applyBrakes(1);
        raceBike.accelerate();
        raceBike.printStates();

        System.out.println();
        MountainBike mountainBike=new MountainBike();
        mountainBike.showSafetyInfo();
        mountainBike.speedUp(3);
        mountainBike.changeGear(2);
        mountainBike.printStates();
        mountainBike.goUphill();
        raceBike.applyBrakes(1);
        mountainBike.goDownhill();
        mountainBike.printStates();
    }
}