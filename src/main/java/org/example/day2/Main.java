package org.example.day2;

public class Main {

    public static void main(String[] args) {

        Prof p1 =  profBuilder(10000,"profone",001,"CSE");
        Prof p2 =  profBuilder(10000,"proftwo",002,"ME");
        Prof p3 =  profBuilder(10000,"profthree",003,"CE");
        Prof p4 =  profBuilder(10000,"profthree");
        Prof p5 =  profBuilder("PE",004);

        Dept d1 = deptBuilder("compsci",50,p1);
        Dept d2 = deptBuilder("mechanical",50,p2);
        Dept d3 = deptBuilder("compsci",50,p1);

        if(d1 == d2){
            System.out.println("first " + (d1 == d2));
        }

        System.out.println("");

        if(d1.equals(d3)){
            System.out.println( (d1.equals(d3)) + "second" );
        }

//      System.out.println(p2);
//      System.out.println(d1);

        PrintDeptDetails(d1);
        PrintDeptDetails(d2);


    }

    public static Prof profBuilder(final int salary, final String name, final int pid, final String dname) {
        return Prof.builder()
                .pName(name)
                .pSalary(salary)
                .deptName(dname)
                .pId(pid)
                .build();
    }

    public static Prof profBuilder(final int salary, final String name) {
        return Prof.builder()
                .pName(name)
                .pSalary(salary)
                .build();
    }

    public static Prof profBuilder( final String dname,final int pid) {
        return Prof.builder()
                .deptName(dname)
                .pId(pid)
                .build();
    }


    public static Dept deptBuilder(final String deptName, final int noStudents, final Prof deptHead) {
        return Dept.builder()
                .name(deptName)
                .noOfStudents(noStudents)
                .deptHead(deptHead)
                .build();
    }

    public static void PrintDeptDetails(Dept d){
        System.out.println("dept name: " + d.name + "No of students: " + d.noOfStudents + "Dept head: " + d.deptHead);
    }

}
