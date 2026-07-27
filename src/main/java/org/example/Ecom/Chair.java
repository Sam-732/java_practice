package org.example.Ecom;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Chair extends Product {

    private int ccount =0;
    String c_id;
    boolean height_adj;
    boolean revolving;
    boolean reclining;


    public int price(){
        int cPrice = 1000;

        if(height_adj){
            cPrice += 100;
        }

        if(revolving){
            cPrice += 200;
        }

        if(reclining){
            cPrice += 100;
        }

        return cPrice; // how do i put this into the cart stream ?

    }

    boolean inStock(){
        return true;
    }

}
