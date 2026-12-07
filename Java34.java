// demonstrate use of a Static Method to calculate the kinetic energy of an object
//CadenK
import java.util.Scanner;

public class Java34 {

    static double FindKE(double m, double v){    // standAlone static method
        double KE;
        KE = (0.5 * m) * (Math.pow(v, 2));
        return KE;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double kineticEnergy;
        double mass;
        double velocity;
        boolean active = true;

        while (active) {

            System.out.print("Enter mass in kilograms: ");
            mass = scan.nextDouble();

            System.out.print("Enter velocity in meters per second: ");
            velocity = scan.nextDouble();

            kineticEnergy = FindKE(mass, velocity);

            System.out.println("The Kinetic Energy for object with mass of " + mass + " kg");
            System.out.println("and a velocity of " + velocity + " m/s is: ");
            System.out.println(kineticEnergy + " Joules");

        }
    }
}