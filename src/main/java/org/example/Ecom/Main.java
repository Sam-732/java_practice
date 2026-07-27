package org.example.Ecom;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        boolean exit = false;
        Scanner sc = new Scanner(System.in);

        //coollection element of some sort which keeps a track fo the multiple orders

        //List<Integer> pricesOfProd = new ArrayList<>();
        Cart cart = new Cart();

        while (!exit) {

            Product product = null;

            System.out.println("welcome to the store ! what would you like to buy ? ");
            System.out.println("1.chair 2.sofa 3.table");
            int ord = sc.nextInt();

            if (ord == 1) {

                System.out.println("what accessories would you like on your chair? ");
                System.out.println("1.height adjusting ");
                boolean height_adj = sc.nextBoolean();
                sc.nextLine();
                System.out.println("2.revolving ");
                boolean revolving = sc.nextBoolean();
                sc.nextLine();
                System.out.println("3.reclining ");
                boolean reclining = sc.nextBoolean();
                sc.nextLine();

                product = Chair.builder()
                        .height_adj(height_adj)
                        .revolving(revolving)
                        .reclining(reclining)
                        .build();

                cart.add(product);
                System.out.println("Add another item? (yes/no)");
                if(sc.nextLine().equals("no")) {
                    System.out.println("Total: " + cart.getTotal());
                    System.out.println("goodbye!");
                    break;
                }

            } else if (ord == 2) {

                System.out.println("what accessories would you like on your sofa? ");
                System.out.println("1.noOfSeat ");
                int noOfSeat = sc.nextInt();
                sc.nextLine();
                System.out.println("2.material (leather/cotton)");
                String material = sc.nextLine();
                System.out.println("3.reclining ");
                boolean reclining = sc.nextBoolean();
                sc.nextLine();

                product = Sofa.builder()
                        .noOfSeat(noOfSeat)
                        .material(material)
                        .reclining(reclining)
                        .build();

                cart.add(product);
                System.out.println("Add another item? (yes/no)");
                if(sc.nextLine().equals("no")) {
                    System.out.println("Total: " + cart.getTotal());
                    System.out.println("goodbye!");
                    break;
                }

            } else if (ord == 3) {

                System.out.println("what accessories would you like on your table? ");
                System.out.println("1.height adjusting ");
                boolean height_adj = sc.nextBoolean();
                sc.nextLine();
                System.out.println("2.size? (small/medium/large)");
                String size = sc.nextLine();

                product = Table.builder()
                        .height_adj(height_adj)
                        .size(size)
                        .build();

                cart.add(product);
                System.out.println("Add another item? (yes/no)");
                if(sc.nextLine().equals("no")) {
                    System.out.println("Total: " + cart.getTotal());
                    System.out.println("goodbye!");
                    break;
                }

            } else {
                System.out.println("Add another item? (yes/no)");
                if(sc.nextLine().equals("no")) {
                    System.out.println("Total: " + cart.getTotal());
                    System.out.println("goodbye!");
                    break;
                }

            }



        }

//        System.out.println("Total: " + cart.getTotal());
    }


}
