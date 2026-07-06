package org.example.day2;

import lombok.Builder;
import lombok.Data;


@Data
@Builder

public class Prof {

    private int pId;
    private String pName;
    private int pSalary;
    private String deptName;


}
