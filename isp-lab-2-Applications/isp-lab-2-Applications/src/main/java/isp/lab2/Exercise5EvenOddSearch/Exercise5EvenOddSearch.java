package isp.lab2.Exercise5EvenOddSearch;

public class Exercise5EvenOddSearch {

    public static int[] findEvenOdd(String input) {

        String[] string_split = input.split(",");
        int[] vec=new int[string_split.length];

        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int poz_max=0;
        int poz_min=0;

        for(int i=0; i< string_split.length;i++){
            int number = Integer.parseInt(string_split[i]);
            if (number%2==0) {
                if(number >= max){
                    max=number;
                    poz_max=i;
                }
            }
            else {
                if(number<=min){
                    min=number;
                    poz_min=i;
                }
            }
        }

        int[] val = new int[]{max,poz_max,min,poz_min};
        return val;
    }

    public static void main(String[] args) {
        String input = "1,2,3,4,5,6,7,8,9,10";
        int[] result = findEvenOdd(input);
        for (int i : result) {
            System.out.println(i);
        }
    }
}
