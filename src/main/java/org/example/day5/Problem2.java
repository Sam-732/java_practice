package org.example.day5;

import lombok.Builder;
import lombok.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Problem2 {

    public static String transformString(@NonNull EmployeeProb2 e){
        return e.name + " earns " + e.salary ;
    }

    public static void main(String[] args) {


        EmployeeProb2 alice = EmployeeProb2.builder().name("Alice").salary(10000).build();
        EmployeeProb2 bob = EmployeeProb2.builder().name("Bob").salary(25000).build();
        EmployeeProb2 charlie = EmployeeProb2.builder().name("Charlie").salary(8000).build();
        EmployeeProb2 diana = EmployeeProb2.builder().name("Diana").salary(31000).build();

        ArrayList<EmployeeProb2> arrayListProbtwo = new ArrayList<>();
        arrayListProbtwo.add(alice);
        arrayListProbtwo.add(bob);
        arrayListProbtwo.add(charlie);
        arrayListProbtwo.add(diana);

        Predicate<EmployeeProb2> higherSalary = x ->x.getSalary()>15000;

        Consumer<EmployeeProb2> consumeEmployee = x-> transformString(x);

        List<String> arrayListEmployee = arrayListProbtwo.stream()
                .filter(higherSalary)
                .map(x ->transformString(x))
                .collect(Collectors.toUnmodifiableList());

        System.out.println(arrayListEmployee);

    }
}
