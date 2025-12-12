import java.util.Random;
import java.util.Scanner;

public class Paperrockandscissorsgame {
    public static void main(String[]args) {

    //moves in the game
    String[] moves = {"rock", "paper", "scissors"};
    //Scanner for user input
    Scanner sc = new Scanner(System.in);
    //loop to keep playing the game until the user quits
    while(true) {
        System.out.println("Enter your moves(rock,paper,scissors),or'quit'to exit:");
        String playerMove = sc.nextLine().toLowerCase();

        //Exit if player types 'quit'
        if(playerMove.equals("quit")) {
            System.out.println("Thanks for playing!");
            break;
        }

        //check if the input is valid 
        if(!playerMove.equals("rock") && !playerMove.equals("paper") && !playerMove.equals("scissors")){
            System.out.println("Invalid move!please choose rock,paper or scissors.");
            continue;
        }

        //Generate random computer move
        Random rand = new Random();
        int computerIndex = rand.nextInt(3); // 0,1 or 2
        String computerMove = moves[computerIndex];
        System.out.println("Computer chose:" + computerMove);
    

        //compare player and computer moves to decide the winner
        if(playerMove.equals(computerMove)){
            System.out.println("its a tie!");
        }

        else if ((playerMove.equals("rock") &&
        computerMove.equals("scissors")) ||
                 (playerMove.equals("scissors") &&
        computerMove.equals("paper")) ||
                 (playerMove.equals("paper") &&
        computerMove.equals("rock"))) {
                    System.out.println("You win!");
                 }
                 else{
                    System.out.println("computer wins!");
                 }

           }


                 // close the scanner
                sc.close();
    
                }
            }
    
