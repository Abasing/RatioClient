/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.util.cm;

public enum alu {
    LEGAL_MAP,
    HYPIXEL,
    CUSTOM;


    public String toString() {
        return cm.toTitleCase(this.name().replace("_", " "));
    }
}

