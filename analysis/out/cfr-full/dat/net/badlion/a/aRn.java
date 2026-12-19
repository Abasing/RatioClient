/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aiG;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class arn
extends aiP {
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);
    @aiG
    private final transient ajZ.a bMQ = new ajZ.a().aHW().hq("> Your bottle of thunder has fully charged!").a((aka2, matcher) -> ais.bha.a(u.a.THUNDER_BOTTLE_FULL, System.currentTimeMillis()));

    public arn() {
        super(aiO.FISHING_OTHER);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Full Thunder Bottle Alert", new Object[0]), this.enabled);
    }
}

