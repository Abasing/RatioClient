/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aQS;
import net.badlion.a.ais;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C;

public class anq
implements aQS {
    @Override
    public double getPrice(String string) {
        C.a a2 = ais.bhx.aGk().get(string);
        if (a2 == null) {
            return 0.0;
        }
        return a2.lowestBin;
    }
}

