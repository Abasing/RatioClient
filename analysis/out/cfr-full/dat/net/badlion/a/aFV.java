/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.aBN;

@aBN
public class aFV {
    private String filter;
    private Collection<String> versions;
    private Collection<String> tags;
    private int page;

    public aFV(String string, Collection<String> collection, Collection<String> collection2, int n2) {
        this.filter = string;
        this.versions = collection;
        this.tags = collection2;
        this.page = n2;
    }
}

