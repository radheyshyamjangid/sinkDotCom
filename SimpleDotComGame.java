import java.util.Random;
import java.util.Scanner;

class SimpleDotComGame{
    public static void main(String[] args) {
        GameHelper helper = new GameHelper();

        SimpleDotCom dot = new SimpleDotCom();
        int numOfGuesses = 0;
        int randNum = (int) Math.random()*5;//Random.nextInt(5);

        int[] locationsCells = {randNum, randNum+1, randNum+2};
        dot.setLocationCells(locationsCells);

        boolean isAlive = true;

        while(isAlive==true){
            //System.out.println("Guess a Number: ");
            //String userGuess = sc.nextLine();
            String userGuess = helper.getUserInput("Enter a number: ");
            String result = dot.checkYourself(userGuess);
            numOfGuesses++;
            if(result.equals("kill")){
                isAlive = false;
                System.out.println("You took " + numOfGuesses + " guesses.");
            }

        }
        //sc.close();
    }
}