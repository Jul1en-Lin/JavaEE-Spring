package com.bite.springioc.v2;

public class Tire {
    private Integer size;

    public Tire(Integer size) {
        this.size = size;
        System.out.println("TierSize: " + size);
    }
}
