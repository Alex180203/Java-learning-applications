package isp.lab2.Exercise6WordGuess;

import java.util.Scanner;

public class Exercise6WordGuess {

    /**
     * This method will return the number of occurrences of a character in a word
     *
     * @param c
     * @param word
     * @return
     */
    public static int[] getOccurrencePositions(char c, char[] word) {
        int count=0,k=0;
        for(char ch:word){
        if(ch==c){
            count++;
        }
        }

        int []appearances = new int[count];
        for(int i=0;i< word.length;i++){
            if(word[i]==c)
            appearances[k++]=i;
        }
        return appearances;
    }

    public static void main(String[] args) {
        char[] word = "caine".toCharArray(); // replace with a word from a dictionary
        boolean solved = false;
        boolean [] letter_guesed = new boolean[word.length];

        Scanner scanner = new Scanner(System.in);

        int tries = 0;
        while (tries < 10 && !solved) {
            tries++;
            System.out.println("Enter a letter: ");
            String letter = scanner.nextLine();

            int[] occurrences = getOccurrencePositions(letter.charAt(0), word);
            int length=occurrences.length;
            if(length>0){
                System.out.println("Letter " + letter.charAt(0) + " has been found at positions : ");

                for(int i :occurrences){
                    letter_guesed[i]=true;
                    System.out.println(i + " ");
                }

            }
            else {
                System.out.println("Letter " + letter.charAt(0) + " has not been found");
            }

            solved=true;
            for(int i=0;i< word.length;i++){
                if(!letter_guesed[i]){
                    solved=false;
                    break;
                }
            }
        }
    }

}
