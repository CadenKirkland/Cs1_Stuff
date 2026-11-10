import java.util.Scanner;

//CadenK
//sets up a carwash program that obtains user choice, process them with switch-case control system
public class Java30switch {
    public static void main(String[] args){

        double total = 0, Bcosts =7.00, Dcost = 10, Pcost = 13, Ucost=18;
        Scanner scObj = new Scanner(System.in);
        boolean active = true;

        while (active) {
            System.out.println("Welcome to Star Carwash ");
            System.out.println("Which Carwash option would you like? ");
            String Carwash = scObj.nextLine();

            switch (Carwash) {
                case ("B"):
                    System.out.println(" Thank you for selecting basic carwash");
                    System.out.println("Basic carwash is " + Bcosts);
                    total = total + Bcosts;
                    System.out.println("Your total is " + total);
                    total = total - Bcosts;
                    System.out.println("");
                    break;
                case ("D"):
                    System.out.println(" Thank you for selecting deluxe carwash");
                    System.out.println("Deluxe car wash is " + Dcost);
                    total = total + Dcost;
                    System.out.println("Your total is " + total);
                    total = total - Dcost;
                    System.out.println("");
                    break;
                case ("P"):
                    System.out.println(" Thank you for selecting premium carwash");
                    System.out.println("Premium car wash is " + Pcost);
                    total = total + Pcost;
                    System.out.println("Your total is " + total);
                    total = total - Pcost;
                    System.out.println("");
                    break;
                case ("U"):
                    System.out.println(" Thank you for selecting ultimate carwash");
                    System.out.println("Basic car wash is " + Ucost);
                    total = total + Ucost;
                    System.out.println("Your total is " + total);
                    total = total - Ucost;
                    System.out.println("");
                    break;
                case ("im Done"):
                    active = false;
                    System.out.println("Thank you for coming to star Carwash");
                    System.out.println("");
                    break;
                default:
                    System.out.println("No car wash selected; please make a selection");
                    total= total - total;
                    System.out.println("");
                    break;
            }
        }
    }
}