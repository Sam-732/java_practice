package org.example.Ecom;

import java.util.ArrayList;
import java.util.List;

public class Cart {

        List<Product> cartList = new ArrayList<>();

        void add(Product prod){
                cartList.add(prod);
        }

        int getTotal() {
                int sum = cartList.stream()
                        .map(product -> product.price())
                        .reduce(0,Integer::sum);

                         return sum;
        }

}
