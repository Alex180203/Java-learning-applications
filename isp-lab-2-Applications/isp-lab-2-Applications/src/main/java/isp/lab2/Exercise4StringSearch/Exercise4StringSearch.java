package isp.lab2.Exercise4StringSearch;

import java.util.Scanner;


public class Exercise4StringSearch {
    /**
     * This method should return an array of strings that contain the substring.
     * @param input
     * @param substring what to search for
     * @return
     */
    public static String[] searchSubstrings(String input, String substring) {
        String[] splitInput = input.split(",");
        String[] matchSub = new String[splitInput.length];

        int count=0,count1=0;

        for(String string_find:splitInput){
            if(string_find.contains(substring)){
                matchSub[count++]=string_find;
            }
        }

        int k=0;
        String[] matchSub1= new String[count];
        for(int j=0;j<count;j++){
            matchSub1[k++]=matchSub[j];
        }
        ///System.arraycopy(matchSub,0,matchSub1,0,count);
        return matchSub1;
    }

    public static String readFromConsoleInt() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter line: ");
        return scanner.nextLine();
    }

    public static void main(String[] args) {
        String input = "apples,computer,bread,tea,car";
        String substring = "te";
        String[] result = searchSubstrings(input, substring);
        for (String string : result) {
            System.out.println(string);
        }
    }
}
