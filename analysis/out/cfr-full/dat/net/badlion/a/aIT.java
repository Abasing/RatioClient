/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.Xl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.aiu;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.bF;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class ait
extends bF
implements aiu {
    public ait(String string, String string2, boolean bl2, Yv ... yvArray) {
        super(string, string2, bl2, yvArray);
    }

    @Override
    public Ys getParentMod() {
        return db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    protected float a(MutableInt mutableInt, float f2, float f3, String string, aCN aCN2) {
        return super.a(mutableInt, f2, f3, string, db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue(), aCN2);
    }

    @Override
    protected float a(MutableInt mutableInt, float f2, float f3, Xl xl2, aCN aCN2) {
        return this.a(mutableInt, f2, f3, xl2, db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue(), aCN2);
    }

    @Override
    public boolean Lk() {
        return db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
    }
}

