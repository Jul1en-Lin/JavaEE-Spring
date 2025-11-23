package com.bite.springioc.v2;

public class Car {
    private Framework framework;

    public Car(Framework framework) {
        this.framework = framework;
        System.out.println("car already");
    }

    public void run() {
        System.out.println("car run");
    }
}
