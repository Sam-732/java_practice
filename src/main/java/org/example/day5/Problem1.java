package org.example.day5;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;



public class Problem1 {

    public static void main(String[] args) {

        List<String> test = new ArrayList<>();
        test.add("apple");
        test.add("ant");
        test.add("avocado");
        test.add("banana");
        test.add("a");

        Predicate<String> isLong = x->x.length() >5;
        System.out.println(isLong.test("svelihvl"));

        Predicate<String> startWithA = x->x.charAt(0) == 'a';
        System.out.println(startWithA.test("Avocado"));

        List<String> ansList = new ArrayList<>();

                ansList = test.stream()
                .filter(isLong)
                .filter(startWithA)
                .collect(Collectors.toUnmodifiableList());

                System.out.println(ansList);


    }
}
