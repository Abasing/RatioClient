/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.render.schematica;

import java.util.List;
import net.badlion.a.UP;
import net.badlion.a.Xe;
import net.badlion.a.Yc;
import net.badlion.a.aBP;
import net.badlion.a.aOu;
import net.badlion.a.aQG;
import net.badlion.a.aZ;
import net.badlion.a.awC;
import net.badlion.a.awD;
import net.badlion.a.awF;
import net.badlion.a.awI;
import net.badlion.a.awO;
import net.badlion.a.awP;
import net.badlion.a.bF;
import net.badlion.a.bX;
import net.badlion.a.ca;
import net.badlion.a.cc;
import net.badlion.a.ce;

@aBP
public class SchematicaImpl
implements awD {
    private final bX blockList = new bX();

    @Override
    public awP createWorld(awF awF2) {
        return new ce(awF2);
    }

    @Override
    public awC getRenderSchematic() {
        return bF.INSTANCE;
    }

    @Override
    public awI getPrinter() {
        return aZ.fq;
    }

    @Override
    public boolean flip(awP awP2, Xe xe2, boolean bl2) {
        return ca.gH.a(awP2, cq.n[xe2.ordinal()], bl2);
    }

    @Override
    public boolean rotate(awP awP2, Xe xe2, boolean bl2) {
        return cc.gI.b(awP2, cq.n[xe2.ordinal()], bl2);
    }

    @Override
    public List<awO> getMaterials(UP uP2, awP awP2, Yc yc2) {
        return this.blockList.a(((aOu)uP2).bJf(), (ce)awP2, ((aQG)yc2).bJN());
    }
}

