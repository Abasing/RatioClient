/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.LC;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fr;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.cb;

public class s
extends ait {
    private transient int app = -1;

    public s() {
        this("DungeonMap", 0.0f);
    }

    public s(String string, float f2) {
        super(string, "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.0f, f2, 191.0f, 191.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.MOUSE_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            if (this.isEnabled()) {
                if (this.box.getHeight() != this.box.getWidth()) {
                    this.bfz();
                }
                double d2 = -1.0;
                double d3 = -1.0;
                if (db.minecraft.US() != null && db.minecraft.US().afU()) {
                    d2 = (double)db.minecraft.kY() / (double)cb.bCT();
                    d3 = (double)db.minecraft.UK() - (double)db.minecraft.kZ() / (double)cb.bCT();
                }
                ais.bhD.a(this.box.getX() / (float)cb.bCT(), this.box.getY() / (float)cb.bCT(), this.box.getWidth() / (float)cb.bCT(), d2, d3, this.aTl());
            }
        } else if (event instanceof fr) {
            if (db.minecraft.US() != null && db.minecraft.US().afU()) {
                int n2 = -1;
                if (db.minecraft.cG(2)) {
                    n2 = 2;
                } else if (db.minecraft.cG(1)) {
                    n2 = 1;
                } else if (db.minecraft.cG(0)) {
                    n2 = 0;
                }
                if (n2 != -1 && this.app == -1) {
                    ais.bhD.a(this.box.getX() / (float)cb.bCT(), this.box.getY() / (float)cb.bCT(), this.box.getWidth() / (float)cb.bCT(), (double)db.minecraft.kY() / (double)cb.bCT(), (double)db.minecraft.UK() - (double)db.minecraft.kZ() / (double)cb.bCT(), n2, this.aTl());
                }
                this.app = n2;
            } else {
                this.app = -1;
            }
        }
        super.onEvent(event);
    }

    protected int aTl() {
        return 0;
    }

    @Override
    public boolean isEnabled() {
        if (db.minecraft.kA() == null || db.minecraft.UT().afv().isOpen()) {
            return false;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.aCJ().fx((int)this.aTl()).renderMap.getValue() != false && asw.isOnSkyblock() && asw.isInDungeon();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.aCJ().fx((int)this.aTl()).renderMap.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Dungeon Map", new Object[0]);
    }

    @Override
    public int ayf() {
        return (int)this.defaultBox.getHeight();
    }

    @Override
    public int ayg() {
        return (int)this.defaultBox.getWidth();
    }
}

