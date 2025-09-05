import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//        System.out.println("Please insert the word to be checked");
//        String word = in.nextLine();
//        checkWord(word);

        generateRandomArray();
    }

    private static void checkWord( String word) {
        String reversedWords = "";
        int count = 1;
            for(int z = word.length(); z>0; z-- ){
                System.out.println(word.charAt(z-1));
                reversedWords += word.charAt(z-1);
//                for(int i = 0; i < word.length(); i++){
//                   count++;
//                    System.out.println(word.charAt(i));
//                    break;
//                }
            }
        System.out.println("The reversed word: "+ reversedWords);
        if (reversedWords.equalsIgnoreCase(word)) {
            System.out.println("Perfect, Matches!");
        } else {
            System.out.println("Cannot Match!");
        }
    }

    private static void generateRandomArray () {
        int[] myRandomArray = new int [10];
        for (int i =0 ; i< myRandomArray.length; i++){
            myRandomArray[i] = (int)(Math.random() * 100);
        }
        System.out.print("The array numbers: ");
        for (int i =0 ; i< myRandomArray.length; i++){
            System.out.print(myRandomArray[i] + ", ");
        }
        sortBySelection(myRandomArray);
        sortByBubble(myRandomArray);
    }

    private static void sortBySelection(int[] myRandomArray) {
        for(int i = 0; i<myRandomArray.length-1 ; i++) {
            int minIndex = i;
            for(int z = i + 1; z<myRandomArray.length; z++){ // z = 1
                if(myRandomArray[z] < myRandomArray[minIndex]) {
                    minIndex = z;
                }
            }
             if (minIndex != i) {
                int temp = myRandomArray[i];
                myRandomArray[i] = myRandomArray[minIndex];
                myRandomArray[minIndex] = temp;
            }
        }
        System.out.print("\n The sorted array by selection: ");
        for (int i =0 ; i< myRandomArray.length; i++){
            System.out.print(myRandomArray[i] + ", ");
        }
    }

    private static void sortByBubble(int[] myRandomArray) {
        int n = myRandomArray.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (myRandomArray[j] > myRandomArray[j + 1]) {
                    int temp = myRandomArray[j];
                    myRandomArray[j] = myRandomArray[j + 1];
                    myRandomArray[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) break;
        }

        System.out.print("\n The sorted array (Bubble Sort): ");
        for (int i = 0; i < myRandomArray.length; i++) {
            System.out.print(myRandomArray[i] + ", ");
        }
    }
}