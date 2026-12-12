package com.learnJava.numericstreams;

import com.learnJava.data.StudentDataBase;

import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class NumericStreamAggregateExample {

    public static void main(String[] args) {


        int sum = IntStream.rangeClosed(1,50).sum();
        System.out.println("Sum : "+ sum);

        OptionalInt max = IntStream.rangeClosed(1,50).max();
        if(max.isPresent()){
            System.out.println("Maximum is : " + max.getAsInt());
        }

        OptionalLong min = LongStream.rangeClosed(1,50).min();
        if(min.isPresent()){
            System.out.println("Minimum is : " + min.getAsLong());
        }

        OptionalDouble avg = IntStream.rangeClosed(1,50).average();
        if(avg.isPresent()){
            System.out.println("Average is : " + avg.getAsDouble());
        }


    }
}
