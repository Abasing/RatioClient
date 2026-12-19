/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public class cv<L, M, R> {
    private final L left;
    private final M middle;
    private final R right;

    private cv(L l2, M m2, R r2) {
        this.left = l2;
        this.middle = m2;
        this.right = r2;
    }

    public L getLeft() {
        return this.left;
    }

    public M getMiddle() {
        return this.middle;
    }

    public R getRight() {
        return this.right;
    }

    public static <L, M, R> cv<L, M, R> b(L l2, M m2, R r2) {
        return new cv<L, M, R>(l2, m2, r2);
    }
}

