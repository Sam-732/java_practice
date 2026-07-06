package org.example.day1;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Student {

    private String name;
    private Integer id;
    private String address;


}
