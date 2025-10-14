package com.solid.o.good;
import com.solid.o.good.Client_I;

public class GoodClient implements Client_I {

    @Override
    public void doSomething() {
        System.out.println("I am a good client");
    }
}
