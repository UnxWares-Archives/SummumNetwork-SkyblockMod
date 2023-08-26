package fr.summumnetwork.skyblockmod.server.utils;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import java.util.Collection;

public interface IRepository<T> {
    Collection<T> loadAll();
    T load();
    void save(T t);
    void delete(T t);
}
