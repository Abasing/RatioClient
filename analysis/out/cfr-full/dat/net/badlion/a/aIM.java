/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.NoSuchElementException;

public class aim<T> {
    public T value;

    public static <T> aim<T> aCm() {
        return new aim<Object>(null);
    }

    public static <T> aim<T> F(T t2) {
        if (t2 == null) {
            throw new NoSuchElementException("Value is null");
        }
        return new aim<T>(t2);
    }

    public aim(T t2) {
        this.value = t2;
    }

    public boolean isPresent() {
        return this.value != null;
    }

    public T get() {
        if (this.value == null) {
            throw new NoSuchElementException("Value is null");
        }
        return this.value;
    }

    public T orElse(T t2) {
        return this.value != null ? this.value : t2;
    }
}

