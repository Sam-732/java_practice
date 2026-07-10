package org.example.day5;
import java.util.*;
import java.util.stream.Collectors;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
//import static java.util.stream.Nodes.collect;


public class Example {

    //int add(int x, int y) {
      //  return x + y;
    //}

    //BiFunction<Integer, Integer, Integer> add = (x, y) -> x + y;


    public static void main(String args[]){

//        Collection<Integer> integerList = new LinkedList<>();
//        integerList.stream()
//        .filter(x->x >2)
//        .collect(Collectors.toUnmodifiableList());
//
//        final List<Integer> output = integerList.stream()
//                .map(x- >x*2)
//                .collect(Collectors.toUnmodifiableList());

//        int [][] arr = {{1,2},{3,4}};
//        List<Integer> flattenedList = Arrays.stream()
//                .flatMapToInt(Arrays.stream(x)
//
           List<List<Integer>> twoDList = new ArrayList<>();
                        twoDList.add(List.of(1,2));
                        twoDList.add(List.of(3,4));

//                        twoDList.stream()
//                                .flatMap(x->x.stream() )
//                                .collect(Collectors.toUnmodifiableList());

           List<Integer> oneDlist =  twoDList.stream()
                   .flatMap(x->x.stream())
                   .collect(Collectors.toUnmodifiableList());


        System.out.println(oneDlist .stream().reduce(0,Integer::sum));
        System.out.println(oneDlist .stream().reduce(Integer::min));

    }


}