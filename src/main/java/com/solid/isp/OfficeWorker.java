package com.solid.isp;

// Office worker implements all interfaces
public class OfficeWorker implements Workable, Eatable, Sleepable {
    @Override
    public void work() {
        System.out.println("Office worker is working");
    }

    @Override
    public void eat() {
        System.out.println("Office worker is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Office worker is sleeping");
    }
}