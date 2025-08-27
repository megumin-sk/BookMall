package com.woniu.util;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Counter implements Runnable {
    // Using a smaller starting count to make the output easy to read.
    private int count = 10;
    private final Lock lock = new ReentrantLock();

    @Override
    public void run() {
        // 1. Add a loop to continue selling until tickets are gone.
        while (true) {
            // Using lock() is often simpler. It will wait if the lock is unavailable.
            lock.lock();
            try {
                // 2. Check if there are tickets left INSIDE the locked section.
                if (count > 0) {
                    System.out.println(Thread.currentThread().getName() + "抢到了第" + count + "张票");
                    count--;
                } else {
                    // If no tickets are left, break the loop.
                    System.out.println(Thread.currentThread().getName() + "发现票已售罄。");
                    break;
                }
            } finally {
                // 3. The unlock is in a finally block, ensuring it's always released by the owner.
                lock.unlock();
            }

            // Optional: A small sleep makes the thread interleaving more visible in the output.
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Counter counter = new Counter();
        // Start multiple threads to properly test the concurrent ticket selling.
        new Thread(counter, "窗口A").start();
        new Thread(counter, "窗口B").start();
        new Thread(counter, "窗口C").start();
    }
}