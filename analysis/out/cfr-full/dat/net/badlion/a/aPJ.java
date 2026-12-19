/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Ys;
import net.badlion.a.ais;
import net.badlion.a.ajW;
import net.badlion.a.apI;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class apJ
extends apI {
    public apJ() {
        super("SkyblockRiftTimeBar", ajW.BAR);
    }

    @Override
    public MutableBoolean aVg() {
        return db.getInstance().getActiveModProfile().getSkyblockAddons().enableRiftTimerBar;
    }

    @Override
    public Ys getParentMod() {
        return db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    protected float getValue() {
        int n2 = this.aVf();
        if (n2 == 0) {
            return 1.0f;
        }
        int n3 = this.aVe();
        return XG.v((float)n3 / (float)n2, 0.0f, 1.0f);
    }

    @Override
    protected WY g(ais ais2) {
        return db.getInstance().getActiveModProfile().getSkyblockAddons().riftTimerBarColor;
    }
}

