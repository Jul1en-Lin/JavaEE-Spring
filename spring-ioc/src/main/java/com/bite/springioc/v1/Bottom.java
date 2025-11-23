package com.bite.springioc.v1;

public class Bottom {

    Tire tire;
    public Bottom(Integer size) {
        this.tire = new Tire(size);
        System.out.println("tire already");
    }
}
