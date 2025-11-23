package com.bite.springioc.v1;

public class Tire {
    private Integer size;

    public Tire(Integer size) {
        this.size = size;
        System.out.println("TierSize: " + size);
    }
}
