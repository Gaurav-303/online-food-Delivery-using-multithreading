package multithreading_simulation;

import java.util.concurrent.CompletableFuture;

public class AsyncTasks {
    public static void runAsyncTasks() {
        CompletableFuture<String> user = CompletableFuture.supplyAsync(() -> "UserData");
        CompletableFuture<String> menu = CompletableFuture.supplyAsync(() -> "MenuData");
        CompletableFuture<String> payment = CompletableFuture.supplyAsync(() -> "PaymentData");

        CompletableFuture<Void> all = CompletableFuture.allOf(user, menu, payment);
        all.thenRun(() -> System.out.println("All async tasks completed."));
    }
}

