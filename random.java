import java.util.Scanner;
public class random {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int myNum = (int)(Math.random() * 100);
        int userNum = 0;
    
    do{
        System.out.println("Guess a number between 0 and 100: ");
        userNum = sc.nextInt();
        if(userNum > myNum){
            System.out.println("Too high, try again.");
        } else if (userNum < myNum){
            System.out.println("Too low, try again.");
        } else {
            System.out.println("Congratulations! You guessed the number!");
        }
    } while (userNum >= 0);

    System.out.print("The number was: ");
    System.out.println(myNum);


    }
}
