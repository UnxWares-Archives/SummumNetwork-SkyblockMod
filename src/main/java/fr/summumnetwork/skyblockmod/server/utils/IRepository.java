package fr.summumnetwork.skyblockmod.server.utils;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import java.util.concurrent.CompletableFuture;

public interface IRepository<T> {

    CompletableFuture<Void> loadAll();
    CompletableFuture<T> create(T t);
    CompletableFuture<T> update(T t);
    CompletableFuture<T> delete(T t);

    String getEndpoint();
}
