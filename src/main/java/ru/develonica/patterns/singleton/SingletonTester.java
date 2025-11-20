package ru.develonica.patterns.singleton;

import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CountDownLatch;

public class SingletonTester {

    public static <T> void testSingleton(String name, InstanceSupplier<T> supplier) throws InterruptedException {
        Set<Integer> identities = new ConcurrentSkipListSet<>();
        CountDownLatch latch = new CountDownLatch(10);

        System.out.println("=== Testing: " + name + " ===");

        for (int i = 0; i < 10; i++) {
            new Thread(() -> {
                T instance = supplier.get();
                identities.add(System.identityHashCode(instance));
                latch.countDown();
            }).start();
        }

        latch.await();

        System.out.println("Unique instances count = " + identities.size());
        System.out.println("Instance IDs: " + identities);
        System.out.println();
    }

    @FunctionalInterface
    public interface InstanceSupplier<T> {

        T get();

    }

}

