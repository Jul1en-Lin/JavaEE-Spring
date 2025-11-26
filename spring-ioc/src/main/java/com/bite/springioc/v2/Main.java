package com.bite.springioc.v2;

public class Main {
    // 现在用框架组合的形式来组装
    public static void main2(String[] args) {
        Tire tire = new Tire(12);
        Bottom bottom = new Bottom(tire);
        Framework framework = new Framework(bottom);
        Car car = new Car(framework);
        car.run();
    }
}
