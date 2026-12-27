package OOPsRevision;

import java.util.Scanner;

class Guesser{
    int number;

    int guessingNumber(){
        System.out.println("Guesser ! guess the number between 1 to 10");
        Scanner scanner  = new Scanner(System.in);
        number = scanner.nextInt();
        return number;
    }

}

class Player{
    int number;

    int guessingNumber(){
        System.out.println("Player ! guess the number between 1 to 10");
        Scanner scanner  = new Scanner(System.in);
        number = scanner.nextInt();
        return number;
    }

}

class Umpire{
    int numberFromGuesser;
    int numberFromPlayer1;
    int numberFromPlayer2;
    int numberFromPlayer3;

    void numFromPlayer(){
        Player player1 = new Player();
        numberFromPlayer1 = player1.guessingNumber();

        Player player2 = new Player();
        numberFromPlayer2 = player2.guessingNumber();

        Player player3 = new Player();
        numberFromPlayer3 = player3.guessingNumber();
    }

    void numFromGuesser(){
        Guesser guesser = new Guesser();
        numberFromGuesser = guesser.guessingNumber();
    }

    void verify(){
        if (numberFromGuesser == numberFromPlayer1){
            if (numberFromGuesser == numberFromPlayer2 && numberFromGuesser == numberFromPlayer3){
                System.out.println("All 3 Player won the Game and Game Tied");
            } else if (numberFromGuesser == numberFromPlayer2) {
                System.out.println("Player1 and Player2 won the Game ");
            } else if (numberFromGuesser == numberFromPlayer3) {
                System.out.println("Player1 and Player3 won the Game ");
            }
            else {
                System.out.println("Player1 won the Game");
            }
        } else if (numberFromGuesser == numberFromPlayer2) {
            if (numberFromGuesser == numberFromPlayer3){
                System.out.println("Player2 and Player3 won the Game ");
            }
            else {
                System.out.println("Player2 won the Game ");
            }
        }
        else if (numberFromGuesser == numberFromPlayer3) {
            System.out.println("Player3 won the Game ");
        }
        else {
            System.out.println("Game lost ! play again");
        }
    }


}

public class PracticeGame  {
    static void main(String[] args) {
        System.out.println("Welcome to Number Guessing Game ");
        Umpire umpire = new Umpire();
        umpire.numFromGuesser();
        umpire.numFromPlayer();
        umpire.verify();

    }
}