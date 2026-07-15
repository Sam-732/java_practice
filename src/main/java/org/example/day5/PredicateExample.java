package org.example.day5;

import lombok.extern.slf4j.Slf4j;

import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Predicate;

@Slf4j

public class PredicateExample  {

    public static void main(String[] args) {

        Predicate<String> isEvenString = (x) -> x.length() % 2 == 0;
        //Predicate<String> isEvenString1 = new isEvenString();
        System.out.println(isEvenString.test("iejsovsvnos"));

        BiPredicate<String,Integer> isGreater = (x,y) -> x.length() > y;
        System.out.println(isGreater.test("iejsovsvnos",5));

        Consumer<String> logging = x  -> log.info(x);
        logging.accept("abc");

        BiConsumer<String,Consumer<String>> nameConsumer = Employee::getFullName;
        nameConsumer.accept("xyz",logging);

        Tripredicate<String, String,Integer> tripredicate = (a,b,c) -> a.contains(b) && a.length()==c;

    }

}
