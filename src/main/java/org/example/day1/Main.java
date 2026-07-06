package org.example.day1;


public class Main {

    static Student studentBuilder(final String name, final Integer id){
        return Student.builder()
        .id(id)
        .name(name)
        .build();
    }

    static Student studentBuilder(final String name, final Integer id,final String address){
        return Student.builder()
        .id(id)
        .name(name)
        .address(address)
        .build();
    }


    public static void main(String[] args) {


        Student s1 = studentBuilder("abc",001);
        Student s2 = studentBuilder("def",002,"home2");

    }

}
