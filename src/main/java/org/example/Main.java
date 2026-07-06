package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        //System.out.print("Hello and welcome!");

        Car c1 = new Car("1111","XYZ","Red");
        Employee e1 = new Employee("abc",001,c1);
        Employee e2 = new Employee("abc",001,c1);

        if(e1.equals(e2)){
            System.out.println("equal values diff memeory refercen");
        }
        //e1.print();


    }
}