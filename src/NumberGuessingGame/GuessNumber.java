package NumberGuessingGame;
import javax.swing.plaf.synth.SynthTextAreaUI;
import java.util.Scanner;

public class GuessNumber {
    public static void guessNumber(){
        Scanner sc = new Scanner(System.in);

        int orgNum = 1 + (int)(100*Math.random());
        int attempts = 5;
        System.out.println("Guess a number between 1 and 100. ");

        while(attempts>0){
            System.out.print("Enter the Guess Number. You have " + attempts +" Attempts: ");

            int userNum = sc.nextInt();

            if(userNum>100 || userNum<0){
                System.out.println("Invalid Number!");
                attempts--;
            }
            if(userNum==orgNum){
                System.out.println("You Won the Game");
                return;
            }
            if(attempts==1){
                break;
            }
            if(userNum>orgNum){

                System.out.println("Guess Lower Number than" + userNum);
                attempts--;
            }
            else{
                System.out.println("Guess Higher Number than" + userNum);
                attempts--;
            }
        }

        System.out.println("You loss the game!! The Original Number is: "+ orgNum);

    }
    public static void main(String[] args){
        guessNumber();
    }
}
