package programming;

import java.util.ArrayList;
import java.util.List;

public class FP01Structure {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(12,9,45,87,52,62,3,57,74,85,4,24,9,45);
        printAllNumberInListStructured(numbers);
        printEvenNumberInListStructured(numbers);
    }

    public static void printAllNumberInListStructured(List<Integer> numbers) {
        //How too loop the numbers?
        for(int number:numbers){
            System.out.print(number+",");
        }
    }

    public static void printEvenNumberInListStructured(List<Integer> numbers) {
        //How too loop the numbers?
        for(int number:numbers){
            if (number%2==0) {
                System.out.print(number + ",");
            }
        }
    }
}
