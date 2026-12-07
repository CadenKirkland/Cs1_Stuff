import java.util.Random;

//Caden Kirkland
//demonstrate creating and using a static method
import java.util.Random;

public class Java33staticrandomnum {

    static int genRandom(){
        Random rObj = new Random();
        int rNum = rObj.nextInt(9999);

        return rNum;
    }



    public static void main(String[] args){
        for(int x = 0; x < 5; x++){
            System.out.println("the random number is : " + genRandom());
            double num = genRandom();

            if(num % 2 ==0){
                System.out.println(" the random number  is even");
            }
            else{
                System.out.println("The random number is uneven");
            }
        }
    }


}
