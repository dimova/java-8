package com.learnJava.functionalInterfaces;

import java.util.Comparator;
import java.util.function.BinaryOperator;

public class BinaryOperatorExample {

   static Comparator<Integer> comparator = Integer::compareTo;
   static Comparator<String> stringComparator = String::compareTo;

    public static void main(String[] args) {

        BinaryOperator<Integer> binaryOperator = (a,b) -> a*b;
        BinaryOperator<String> stringBinaryOperator = (a,b) -> a.concat(b);

        System.out.println(binaryOperator.apply(3,4));
        System.out.println(stringBinaryOperator.apply("Hello, ", "World!"));

        BinaryOperator<Integer> maxBy = BinaryOperator.maxBy(comparator);
        System.out.println("Result of maxBy: " + maxBy.apply(5, 6));

        BinaryOperator<String> stringMaxBy = BinaryOperator.maxBy(stringComparator);
        System.out.println("Result of maxBy: " + stringMaxBy.apply("apple", "banana"));

        BinaryOperator<Integer> minBy = BinaryOperator.minBy(comparator);
        System.out.println("Result of minBy: " + minBy.apply(5, 6));

        BinaryOperator<String> stringMinBy = BinaryOperator.minBy(stringComparator);
        System.out.println("Result of minBy: " + stringMinBy.apply("apple", "banana"));

    }
}
