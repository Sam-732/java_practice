package org.example.day5;

@FunctionalInterface
public interface Tripredicate<T,U,V> {

        boolean test(T t, U u, V v);

}
