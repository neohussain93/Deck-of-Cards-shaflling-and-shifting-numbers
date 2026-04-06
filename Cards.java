import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;

public class Cards {
    public static void main(String[] args) {


        double [] myList ={1,2,3,4,5,6};

        // Shuffling numbers -----------------------------------------------------
        /*
        // solved by Hussain Dad Jafari
        for(int i =myList.length-1;i>=0;i-- ){

            // Generating a random number j that 0<= j <=i
             int j = (int)(Math.random()*(i+1)); // it generates an index for next array

             //swap myList[i] with myList[j]
            double temp = myList[i];
            myList[i] = myList[j];
            myList[j] = temp;

        }
        for(int i=0;i<myList.length;i++){
            System.out.println(myList[i]);
        }

         */

        /*
        // Shifting numbers ---------------------------------------------------------

        double temp = myList[0]; // retain the first element

        // move elements right
        for( int i=1; i<myList.length; i++){
            myList[i-1]  = myList[i];

        }

         myList[myList.length-1] = temp; // move the first value to the last index or
                                        // assign the last index value the first one

        for(int i=0; i<myList.length; i++){
            System.out.println(myList[i]);
        }

        // end of Shifting numbers ------------------------------------------------------

         */
        int[] Cards = new int[52];
        for (int i = 0; i < Cards.length; i++) {
            Cards[i] = i;
        }

        System.out.println();
        Random rand = new Random();
        Scanner input = new Scanner(System.in);

        int [] PeckCards = new int [4];


        /*
        System.out.print("these are the PICKED NUMBERS : ");
        for(int i=0;i<4;i++){
            PeckCards[i] = rand.nextInt(52);
            System.out.print(PeckCards[i]+" ");
        }

         */

        // Use Scanner instead of Random
        for(int i=0;i<4;i++) {
            System.out.print("Enter a Number: ");
            PeckCards[i] = input.nextInt();
        }

        //  0 { 0-12 spades }
        // 1 { 13-25 hearts }
        // 2 { 26-38 diamonds }
        // 3 { 39-51 clubs }
        String [] suits = {"Spades", "Hearts", "Diamonds", "Clubs"};
        String [] ranks = {"Ace", "Two", "Three", "Four", "Five", "Six", "Seven","Eight", "Nine", "Ten", "Jack", "Queen", "King"};

        System.out.println();
        for( int card : PeckCards){
            String rank = ranks[card % 13 ];
            String suit = suits[card / 13];
            System.out.printf("%-5s%s\n",rank+" of ",suit+" ");
        }
    }
}