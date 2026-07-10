package org.example.day5;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class prob3 {

    public static void main(String[] args) {

        List<String> stringList = new ArrayList<>();
        stringList.add("apple");
        stringList.add("banana");
        stringList.add("cherry");
        stringList.add("avocado");


        List<String> ansList = stringList.stream()
                .filter(x->x.startsWith("a"))
                .collect(Collectors.toUnmodifiableList());

        System.out.println(ansList);

    }
}
