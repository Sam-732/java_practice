package org.example.day5;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class prob1 {

    public static void main(String[] args) {

        List<Integer> intList = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        List<Integer> result = intList.stream()
                        .filter(x->x%2==0)
                        .map(x->x*3)
                        .collect(Collectors.toUnmodifiableList());

                System.out.println(result);


    }

}
