//CadenK
//demonstrating usage of the switch control-block
import java.util.Scanner;
public class Java29Switch {

    public static void main(String[] args) {
        Scanner scObj = new Scanner(System.in);
        boolean active = true;

        while (active) {
            System.out.println("what element will you choose?");
            String element = scObj.nextLine();

            switch (element) {
                case ("Aluminum"):
                    System.out.println(" Al, Aluminum #13 ");
                    break;
                case ("Gold"):
                    System.out.println("Au, Gold #79 ");
                    break;
                case ("Tin"):
                    System.out.println(" Sn, Tin #50 ");
                    break;
                case ("Uranium"):
                    System.out.println(" U, Uranium #92 ");
                    break;
                case ("Boron"):
                    System.out.println(" B, Boron #5 ");
                    break;
                case ("Oxygen"):
                    System.out.println(" O, Oxygen #8 ");
                    break;
                case ("bromine"):
                    System.out.println("Br, Bromine #35 ");
                    break;
                case ("im Done"):
                    active = false;
                    System.out.println("Thank you for viewing");
                    break;
                default:
                    System.out.println("Invalid Element");
                    break;
            }
        }
    }
}

