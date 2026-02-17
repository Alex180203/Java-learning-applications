package isp.lab2.Exercise1RandomArray;

import java.util.Random;

public class Exercise1RandomArray {

    public static int[] getArrayOfRandomNumbers(int n) {
        int[] array = new int[n];
        Random random = new Random();

        for(int i=0;i<array.length;i++){
            array[i]= random.nextInt(91)+10;
        }
        return array;
    }

    public static int[] findMinAndMax(int[] array) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;

        for(int i=0; i<array.length; i++){
            if(array[i]>=max)
                max=array[i];
            if(array[i]<=min)
                min=array[i];
        }

         int[] valori= new int [] {min,max};
        return valori;
    }

    public static void main(String[] args) {

        Random random = new Random();

        //genereaza numar random intre 10 si 100
        int size = random.nextInt(91) + 10;
        int[] a = getArrayOfRandomNumbers(size);
        int[] mm = findMinAndMax(a);


        System.out.println("Min is: " + mm[0] + " Max is: " + mm[1] );
    }
}
