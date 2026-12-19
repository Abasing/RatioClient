/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.manager.buffer;

import net.badlion.clientcommon.manager.buffer.h;

public final class e {
    public final int id;
    public final h asU;

    public e(int n2, h h2) {
        this.id = n2;
        this.asU = h2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        e e2 = (e)object;
        if (this.id != e2.id) {
            return false;
        }
        return this.asU.equals(e2.asU);
    }

    public int hashCode() {
        int n2 = this.id;
        n2 = 31 * n2 + this.asU.hashCode();
        return n2;
    }
}

