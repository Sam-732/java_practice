package org.example.Ecom;

import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.Locale.filter;

@Builder
@Data

public class Sofa extends Product{

    private int scount =0;
    int s_id;
    int noOfSeat;
    String material;
    boolean reclining;

    @Override
    public int price(){

        int sPrice=5000;

        List<Integer> sl = new ArrayList<>();

        if(material.equals("leather")){
            sPrice += 1000;
        }
        if(material.equals("cotton")){
            sPrice += 1000;
        }
        if(reclining){
            sPrice += 500;
        }
        if(noOfSeat > 3){
            sPrice += (noOfSeat - 4)*500;
        }

        return sPrice;

    }

    boolean inStock(){
        return true;
    }


}
