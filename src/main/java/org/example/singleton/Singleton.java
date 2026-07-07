package org.example.singleton;

public class Singleton {

    private int a = 0;
    private static Singleton INSTANCE = null;

    private Singleton(int a){
        this.a =  a;
    }

    public static Singleton getInstance() {
        if(INSTANCE == null) {
            INSTANCE = new Singleton(1);
        }
        return INSTANCE;
    }

}
