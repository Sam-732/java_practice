package org.example.day5;

import java.util.function.BiPredicate;

public class Bipredex implements BiPredicate<String,Integer > {

    public boolean test(String t, Integer u){

            return t.length() > u;

    }
}
