/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public class an {
    private static final Object UNSET = new Object();
    public Object cER;
    private Object cES = UNSET;
    private Object cET = UNSET;

    public boolean a(Object object, Object object2, Object object3) {
        if (this.cER != object || this.cES != object2 || this.cET != object3) {
            this.cER = object;
            this.cES = object2;
            this.cET = object3;
            return true;
        }
        return false;
    }

    public void invalidate() {
        this.cES = UNSET;
    }
}

