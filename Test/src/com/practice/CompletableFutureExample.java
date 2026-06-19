package com.practice;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {
    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();
        CompletableFuture<String> paymentFuture = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
                System.out.println("Payment Processing Thread By: " + Thread.currentThread().getName());
                return "PAYMENT SUCCESS";
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        CompletableFuture<String> inventoryFuture = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
                System.out.println("Inventory Process Run By : " + Thread.currentThread().getName());
                return "INVENTORY IS SUCCESS";
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        CompletableFuture<Void> allTasks = CompletableFuture.allOf(paymentFuture, inventoryFuture);
//        allTasks.join();
        allTasks.thenRun(() -> {
            System.out.println(paymentFuture.join() + ":::::" + inventoryFuture.join());
        }).join();
        long endTime = System.currentTimeMillis();
        System.out.println("TOTAL TIME TAKEN: " + (endTime - startTime));

//        Chaining: thenApply vs thenAccept vs thenRun
        CompletableFuture.supplyAsync(() -> "Order_123")
                .thenApply(orderId -> "Processed: " + orderId) // Transform
                .thenAccept(System.out::println) // Log it
                .thenRun(() -> System.out.println("Workflow Finished")); // Cleanup

//        Combining: thenCompose vs thenCombine
        // thenCombine: Independent tasks
        CompletableFuture<Double> weightFuture = CompletableFuture.supplyAsync(() -> 68.0);
        CompletableFuture<Double> heightFuture = CompletableFuture.supplyAsync(() -> 1.64);

        CompletableFuture<Double> bmiFuture = weightFuture.thenCombine(heightFuture, (w, h) -> w / (h * h));
        System.out.println("BMI:::::"+bmiFuture.join());

//        Exception Handling: handle vs exceptionally
        CompletableFuture.supplyAsync(() -> {
                    if (true) throw new RuntimeException("DB Error");
                    return "Success";
                })
                .exceptionally(throwable -> {
                    System.out.println("EXCEPTIONALLY : "+throwable.getMessage());
                    return "fail";
                })
                .handle((res, ex) -> {
                    if (ex != null) {
                        System.out.println("FINALLY BLOCK");
                        return "Fallback Data";
                    } // Recover from error
                    System.out.println("FINALLY BLOCK");
                    return res;
                });
    }
}
