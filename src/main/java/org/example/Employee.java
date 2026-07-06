package org.example;

import lombok.Data;
import lombok.NonNull;
@Data
public class Employee {

    @NonNull
    String name;
    int eid;
    @NonNull
    private  Gender gender;
    private Car car;

    Employee(){}

    void print(){
        System.out.println("employee name is " + this.name + " employee id is "+ this.eid+"car "+ this.car);
    }

    public Employee(final String name ,final int eid, final Car car){
        this.name = name;
        this.eid = eid;
    }

}
