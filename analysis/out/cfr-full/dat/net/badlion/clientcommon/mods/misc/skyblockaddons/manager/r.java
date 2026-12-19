/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.Map;
import java.util.Objects;
import net.badlion.a.VZ;
import net.badlion.a.Va;
import net.badlion.a.Vk;
import net.badlion.a.WJ;
import net.badlion.a.Wr;
import net.badlion.a.aBS;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fe;
import org.lwjgl.opengl.GL11;

public class r
extends aiP {
    public static final WJ blm = db.jd.n("skyblockaddons", "lock.png");
    private int bln = -1;
    private int blo = -1;
    private boolean blp;
    private int blq = -1;
    private int blr = -1;

    public boolean aEZ() {
        return this.blp;
    }

    public void fg(boolean bl2) {
        Va va2 = db.minecraft.UP().Zb();
        this.blp = va2 == null || !va2.ZT() ? false : bl2;
        if (!this.blp) {
            this.blo = -1;
        }
    }

    public int aFa() {
        return this.blo;
    }

    public int aFb() {
        return this.bln;
    }

    public void fn(int n2) {
        this.bln = n2;
    }

    public void a(Vk vk2) {
        Va va2 = db.minecraft.UP().Zb();
        if (this.blo != -1) {
            vk2 = va2.cK(this.blo);
        }
        this.blq = vk2 != null ? vk2.getX() + 8 : -1;
        this.blr = vk2 != null ? vk2.getY() + 8 : -1;
    }

    public Integer a(int n2, ais ais2) {
        if (!r.aFc()) {
            return null;
        }
        return ais2.aDB().get(n2);
    }

    public void b(int n2, ais ais2) {
        if (!(ais2.aCF() && asw.isOnSkyblock() && r.aFc())) {
            return;
        }
        if (this.a(n2, ais2) != null) {
            Vk vk2 = db.minecraft.UP().Zb().cK(n2);
            if (vk2 == null) {
                return;
            }
            float f2 = vk2.getX();
            float f3 = vk2.getY();
            float f4 = f2 + 16.0f;
            float f5 = f3 + 16.0f;
            db.iW.aes();
            db.iW.aea();
            db.iW.aen();
            db.iW.adW();
            GL11.glEnable((int)2848);
            VZ vZ2 = db.jb;
            vZ2.p(1.5);
            vZ2.m(1, false);
            vZ2.a(f2, f3, 0.0f, f4, f3, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
            vZ2.a(f4, f3, 0.0f, f4, f5, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
            vZ2.a(f4, f5, 0.0f, f2, f5, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
            vZ2.a(f2, f5, 0.0f, f2, f3, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
            vZ2.RH();
            vZ2.p(1.0);
            GL11.glDisable((int)2848);
            db.iW.adV();
            db.iW.aem();
            db.iW.adZ();
            db.iW.aet();
        }
    }

    @aiG
    private void a(fe fe2) {
        if (!r.aFc()) {
            return;
        }
        if (this.bln == -1 || this.blq == -1 || this.blr == -1) {
            return;
        }
        Va va2 = db.minecraft.UP().Zb();
        if (aiP.getSkyblockAddons().aCF()) {
            Vk vk2;
            boolean bl2;
            Integer n2 = this.a(this.bln, aiP.getSkyblockAddons());
            boolean bl3 = n2 != null;
            boolean bl4 = bl2 = this.blo != -1 && this.blp;
            if (!bl3 && !bl2) {
                return;
            }
            Vk vk3 = bl3 ? va2.cK(this.bln) : null;
            Vk vk4 = vk2 = bl3 ? va2.cK(n2 - va2.ZU()) : null;
            if (bl3 && vk2 != null && vk3 != null || bl2) {
                float f2;
                float f3;
                Wr wr2 = db.minecraft.US();
                float f4 = this.blq;
                float f5 = this.blr;
                if (bl3 && (!this.blp || this.blo == -1)) {
                    f3 = vk2.getX() + 8;
                    f2 = vk2.getY() + 8;
                } else {
                    int n3 = db.minecraft.kY() * db.minecraft.UJ() / db.minecraft.UH();
                    int n4 = db.minecraft.UK() - db.minecraft.kZ() * db.minecraft.UK() / db.minecraft.UI() - 1;
                    f3 = n3 - wr2.getGuiLeft();
                    f2 = n4 - wr2.afT();
                }
                db.iW.aes();
                if (db.getInstance().fr().is1_16()) {
                    db.iW.s(-wr2.getGuiLeft(), -wr2.afT(), 0.0f);
                } else if (db.getInstance().fr() != aBS.v1_12) {
                    db.iW.s(wr2.getGuiLeft(), wr2.afT(), 0.0f);
                }
                db.iW.adX();
                db.iW.aen();
                GL11.glEnable((int)2848);
                VZ vZ2 = db.jb;
                vZ2.p(2.5);
                vZ2.m(1, false);
                if (bl3 && this.aEZ()) {
                    vZ2.a(f4, f5, 0.0f, f3, f2, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f);
                } else {
                    vZ2.a(f4, f5, 0.0f, f3, f2, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
                }
                vZ2.RH();
                vZ2.p(1.0);
                GL11.glDisable((int)2848);
                db.iW.aem();
                db.iW.adY();
                db.iW.aet();
            }
        }
    }

    public void a(ais ais2) {
        if (!asw.isOnSkyblock() || !r.aFc()) {
            return;
        }
        if (ais2.aCD() && ais2.aDA().contains(this.bln)) {
            return;
        }
        if (this.blo == -1 && this.a(this.bln, ais2) != null) {
            this.c(this.bln, ais2);
        } else if (this.blo == -1) {
            this.blo = this.bln;
        } else {
            if (this.blo != this.bln) {
                boolean bl2 = this.blo - 36 >= 0;
                boolean bl3 = this.bln - 36 >= 0;
                int n2 = bl2 ? this.bln : this.blo;
                int n3 = (bl2 ? this.blo : this.bln) - 36;
                if (this.a(n2, ais2) == null && (bl2 || bl3)) {
                    this.a(n2, n3, ais2);
                }
            }
            this.blo = -1;
        }
    }

    private void a(int n2, int n3, ais ais2) {
        int n4 = n3 + 36;
        ais2.aDB().put(n2, n4);
        ais2.aDB().put(n4, n2);
    }

    private void c(int n2, ais ais2) {
        Integer n3 = ais2.aDB().remove(n2);
        if (n3 != null) {
            ais2.aDB().remove(n3);
            for (Map.Entry<Integer, Integer> entry : ais2.aDB().entrySet()) {
                if (!Objects.equals(entry.getValue(), n3)) continue;
                ais2.aDB().put(entry.getValue(), entry.getKey());
                return;
            }
        }
    }

    private static boolean aFc() {
        Va va2 = db.minecraft.UP().Zb();
        return va2 != null && va2.ZT();
    }
}

