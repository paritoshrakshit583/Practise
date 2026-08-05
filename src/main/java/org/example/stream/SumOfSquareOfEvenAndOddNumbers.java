package org.example.stream;

import java.util.Arrays;
import java.util.List;

public class SumOfSquareOfEvenAndOddNumbers {
    void main () {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6);

        // Even numbers
        int sumOfEvenSquares = list.stream().filter(n -> n%2 == 0)
                .mapToInt(n -> n*n)
                .sum();

        //Odd numbers
        int sumOfOddSquares = list.stream().filter(n -> n%2 != 0)
                .mapToInt(n -> n*n)
                .sum();

        System.out.println(sumOfEvenSquares);
        System.out.println(sumOfOddSquares);


    }
}
