package com.practice;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureEvenOdd {
    private final int limit;
    private final ExecutorService oddExecutor = Executors.newSingleThreadExecutor();
    private final ExecutorService evenExecutor = Executors.newSingleThreadExecutor();

    public CompletableFutureEvenOdd(int limit) {
        this.limit = limit;
    }

    // Recursive method to chain the next print action asynchronously
    public CompletableFuture<Void> printNext(int current) {
        if (current > limit) {
            return CompletableFuture.completedFuture(null);
        }

        // Pick the exact executor thread pool based on odd or even target
        ExecutorService targetExecutor = (current % 2 != 0) ? oddExecutor : evenExecutor;

        final int numberToPrint = current;
        return CompletableFuture.runAsync(() -> {
            String threadType = (numberToPrint % 2 != 0) ? "Odd" : "Even";
            System.out.println(Thread.currentThread().getName() + " (" + threadType + "): " + numberToPrint);
        }, targetExecutor).thenCompose(v -> printNext(numberToPrint + 1)); // Chain the next number
    }

    public void start() {
        // Start the recursive chain at 1 and block until completion to cleanly shut down pools
        printNext(1).thenRun(() -> {
            oddExecutor.shutdown();
            evenExecutor.shutdown();
        }).join();
    }

    public static void main(String[] args) {
        new CompletableFutureEvenOdd(10).start();
    }
}

