package org.example.day2;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
//@AllArgsConstructor

public class Dept {

    String name;
    int noOfStudents;
    Prof deptHead;



}
