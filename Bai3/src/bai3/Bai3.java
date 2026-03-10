/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai3;

import java.util.concurrent.CompletableFuture;

public class Bai3 {

    public static void main(String[] args) {

        CompletableFuture<String> validate =
                CompletableFuture.supplyAsync(() -> {
                    try { Thread.sleep(2000); } catch (Exception e) {}
                    System.out.println("Customer validated");
                    return "Validated";
                });

        CompletableFuture<String> ticket =
                CompletableFuture.supplyAsync(() -> {
                    try { Thread.sleep(3000); } catch (Exception e) {}
                    System.out.println("Ticket issued");
                    return "Ticket";
                });

        CompletableFuture<String> result =
                validate.thenCombine(ticket,
                        (v, t) -> "Booking completed");

        System.out.println(result.join());
    }
}