/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2d
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.XG;
import net.badlion.a.Xk;
import net.badlion.a.ais;
import net.badlion.a.anu;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.ft;
import net.badlion.clientcommon.util.U;
import org.joml.Vector2d;

public class ans
extends anu {
    private transient HashMap<Xk, Long> bBm = new HashMap();
    private transient int adj = 0;

    public ans() {
        super(new Vector2d(1.0, 1.0), false);
    }

    @Override
    protected U aPR() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.endNodeColor.Ay();
    }

    @Override
    protected boolean aPS() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.highlightEnderNodes.isTrue();
    }

    @Override
    protected void KO() {
        ++this.adj;
        if (this.adj > 20) {
            this.adj = 0;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Xk, Long> entry : this.bBm.entrySet()) {
                if (entry.getValue() >= System.currentTimeMillis() - 2000L) continue;
                arrayList.add(entry.getKey());
            }
            for (Map.Entry<Xk, Long> entry : arrayList) {
                this.bBm.remove(entry);
            }
        }
        if (this.adj % 5 == 0) {
            super.KO();
        }
    }

    @Override
    protected void b(ft ft2) {
        if (asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInEnd()) {
            return;
        }
        Xk xk2 = null;
        if (XG.F(ft2.ll() % 1.0, 0.25, 0.01) && XG.F(Math.abs(ft2.lk() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(ft2.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            xk2 = db.minecraft.Vr().T((int)Math.floor(ft2.lk()), (int)Math.floor(ft2.ll() - 1.0), (int)Math.floor(ft2.lm()));
        }
        if (XG.F(ft2.ll() % 1.0, 0.75, 0.01) && XG.F(Math.abs(ft2.lk() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(ft2.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            xk2 = db.minecraft.Vr().T((int)Math.floor(ft2.lk()), (int)Math.floor(ft2.ll() + 1.0), (int)Math.floor(ft2.lm()));
        }
        if (XG.F(Math.abs(ft2.lk()) % 1.0, 0.25, 0.01) && XG.F(Math.abs(ft2.ll() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(ft2.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            xk2 = db.minecraft.Vr().T((int)Math.floor(ft2.lk() + 1.0), (int)Math.floor(ft2.ll()), (int)Math.floor(ft2.lm()));
        }
        if (XG.F(Math.abs(ft2.lk()) % 1.0, 0.75, 0.01) && XG.F(Math.abs(ft2.ll() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(ft2.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            xk2 = db.minecraft.Vr().T((int)Math.floor(ft2.lk() - 1.0), (int)Math.floor(ft2.ll()), (int)Math.floor(ft2.lm()));
        }
        if (XG.F(Math.abs(ft2.lm()) % 1.0, 0.25, 0.01) && XG.F(Math.abs(ft2.lk() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(ft2.ll() - 0.5) % 1.0, 0.0, 0.2)) {
            xk2 = db.minecraft.Vr().T((int)Math.floor(ft2.lk()), (int)Math.floor(ft2.ll()), (int)Math.floor(ft2.lm() + 1.0));
        }
        if (XG.F(Math.abs(ft2.lm()) % 1.0, 0.75, 0.01) && XG.F(Math.abs(ft2.lk() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(ft2.ll() - 0.5) % 1.0, 0.0, 0.2)) {
            xk2 = db.minecraft.Vr().T((int)Math.floor(ft2.lk()), (int)Math.floor(ft2.ll()), (int)Math.floor(ft2.lm() - 1.0));
        }
        if (xk2 != null) {
            if (!db.minecraft.kA().k(xk2).alW().alh()) {
                return;
            }
            if (this.bBm.get(xk2) != null && this.bBm.get(xk2) > System.currentTimeMillis() - 2000L) {
                this.A(xk2);
            }
            this.bBm.put(xk2, System.currentTimeMillis());
        }
    }

    @Override
    protected boolean z(Xk xk2) {
        if (asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInEnd()) {
            return false;
        }
        if (db.minecraft.UP().a(xk2) > 2500.0) {
            return false;
        }
        if (!db.minecraft.kA().k(xk2).alW().alh()) {
            return false;
        }
        return this.bBm.get(xk2) != null && this.bBm.get(xk2) > System.currentTimeMillis() - 2000L;
    }
}

