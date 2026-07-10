package org.example.day5;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class prob2 {

    public static void main(String[] args) {

        List<List<Integer>> intList = new ArrayList<>(List.of(List.of(1,2,3), List.of(4,5,6), List.of(7,8,9)));

        List<Integer> ans = intList.stream()
                .flatMap(x->x.stream())
                .collect(Collectors.toUnmodifiableList());

        System.out.println(ans.stream().reduce(Integer::max));


    }

}
