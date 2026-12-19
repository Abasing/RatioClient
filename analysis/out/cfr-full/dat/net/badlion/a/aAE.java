/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.ZT;
import net.badlion.a.aCN;

public class aae
implements ZT<aCN> {
    public aCN f(Object[] objectArray) {
        if (objectArray.length == 0) {
            return new aCN();
        }
        if (!(objectArray[0] instanceof Integer)) {
            return new aCN();
        }
        return new aCN((Integer)objectArray[0]);
    }

    @Override
    public /* synthetic */ Object e(Object[] objectArray) {
        return this.f(objectArray);
    }
}

