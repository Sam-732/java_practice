package org.example.Ecom;


import lombok.Builder;
import lombok.Data;

@Builder
@Data

public class Table extends Product{

    private int tcount =0;
    int t_id;
    boolean height_adj;
    String size;


    public int price(){

        int tPrice = 1000;

        if (height_adj){
            tPrice += 300;
        }
        if(size .equals("medium") ){
            tPrice += 500;
        }
        if(size .equals("large") ){
            tPrice += 700;
        }

        return tPrice;

    }

    boolean inStock(){
        return true;
    }



}
