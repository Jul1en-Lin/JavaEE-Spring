package com.bite.springioc.v1;

public class Car {
    private Framework framework;

    public Car(Integer size) {
        this.framework = new Framework(size);
        System.out.println("car already");
    }

    public void run() {
        System.out.println("car run");
    }
}
