package com.solid.isp;

// Robot worker only implements Workable (doesn't eat or sleep)
public class RobotWorker implements Workable {
    @Override
    public void work() {
        System.out.println("Robot worker is working");
    }
}