//CadenK
//demonstrate using static methods
import java.util.*;
public class Java32 {

    public static void hello(String n){
        System.out.println("Hello and welcome to Mars " + n);

    }

    public static int findSquare(int num){
        int n2 = num * num;
        return n2;
    }

    public static void main(String [] args){
        String name;
        int num, n2;

        Scanner scOBJ = new Scanner(System.in);

        System.out.println("enter your name ");
        name = scOBJ.nextLine();

        hello(name);

        System.out.println("enter a number to square ");
        num = scOBJ.nextInt();

        n2 = findSquare(num);
        System.out.println("the number square is : " + n2);


    }

}
