package org.example.day5;

import java.util.function.Consumer;

public class Employee {

    public static void getFullName(String firstname, Consumer<String> consumer){
        consumer.accept(firstname  );
    }

}
