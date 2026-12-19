/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WY;
import net.badlion.a.ZT;
import net.badlion.clientcommon.mods.render.I;

public class aaf
implements ZT<WY> {
    public WY g(Object[] objectArray) {
        if (objectArray.length == 0) {
            return WY.WHITE;
        }
        if (!(objectArray[0] instanceof I.e)) {
            return WY.WHITE;
        }
        return WY.valueOf(((I.e)((Object)objectArray[0])).name());
    }

    @Override
    public /* synthetic */ Object e(Object[] objectArray) {
        return this.g(objectArray);
    }
}

