/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.IR;
import net.badlion.a.Kc;
import net.badlion.a.Kd;
import net.badlion.a.UP;
import net.badlion.a.UU;
import net.badlion.a.Vg;
import net.badlion.a.WJ;
import net.badlion.a.WN;
import net.badlion.a.Wa;
import net.badlion.a.Wb;
import net.badlion.a.aBe;
import net.badlion.a.aDC;
import net.badlion.a.db;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.b;

public class In
extends zu<In> {
    private static final Map<UU, Wa.a> akH = new EnumMap<UU, Wa.a>(UU.class);
    private static final List<Integer> akI = Arrays.asList(2, 3, 1, 0);
    public static boolean akJ = false;
    private final Wa Xf;
    private final Wa akK;
    private final Wa akL;
    private final Wa akM;
    private final aBe akN;
    private Vg[] akO;
    private UUID uuid;
    private long akP;
    private float afx;
    private boolean cx;
    private boolean afy;
    private int afz;
    private long akQ;
    private boolean akR;
    private int adj;

    public In(Vg[] vgArray, UUID uUID, String string) {
        if (vgArray.length != 4) {
            throw new IllegalArgumentException("Invalid armor size: " + vgArray.length);
        }
        this.akO = vgArray;
        this.uuid = uUID;
        this.Xf = db.jd.g(0.0f, false);
        this.akK = db.jd.g(0.0f, true);
        this.akL = db.jd.cg(0.5f);
        this.akM = db.jd.cg(1.0f);
        this.akN = new aBe(this.Xf, this.akK);
        this.akP = System.currentTimeMillis();
        this.afx = 0.0f;
        this.a(Kc.RENDER, Kc.MOUSE_ACTION, Kc.MOUSE_MOVE, Kc.TICK);
        db.getInstance().fo().l(uUID, string);
    }

    @Override
    public void a(IR iR2) {
        this.Ev();
        WJ wJ2 = db.getInstance().fa().G(this.uuid);
        if (wJ2 == null) {
            wJ2 = db.getInstance().fo().Q(this.uuid);
        }
        this.a(wJ2, this.x, this.y, this.width, this.height);
    }

    @Override
    public boolean a(int n2, int n3, int n4, Kd.a a2) {
        if (a2 != Kd.a.PRESS) {
            return false;
        }
        if ((float)n2 >= this.x && (float)n2 < this.x + this.width && (float)n3 >= this.y && (float)n3 < this.y + this.height) {
            this.afy = true;
            this.afz = n2;
            this.akR = !this.cx;
            this.cx = true;
            this.akQ = System.currentTimeMillis();
            return true;
        }
        return false;
    }

    @Override
    public void G(int n2, int n3) {
        if (this.afy) {
            if (db.minecraft.cG(0)) {
                int n4 = this.afz - n2;
                if (n4 != 0) {
                    this.akR = true;
                }
                this.afz = n2;
                this.afx += (float)n4;
                this.afx %= 360.0f;
                if (this.afx < 0.0f) {
                    this.afx = 360.0f + this.afx;
                }
            } else {
                if (!this.akR && System.currentTimeMillis() - this.akQ < 500L) {
                    this.cx = false;
                }
                this.afy = false;
            }
        }
    }

    @Override
    public void tick() {
        ++this.adj;
    }

    private void Ev() {
        if (!this.cx) {
            float f2 = 10000.0f;
            long l2 = System.currentTimeMillis();
            float f3 = (float)(l2 - this.akP) / f2;
            this.afx += f3 * 360.0f;
            if (this.afx >= 360.0f) {
                this.afx %= 360.0f;
            }
            this.akP = l2;
        } else {
            this.akP = System.currentTimeMillis();
        }
    }

    private void a(WJ wJ2, float f2, float f3, float f4, float f5) {
        Object object;
        aDC.cvx = true;
        akJ = true;
        boolean bl2 = true;
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aes();
        db.iW.s(f2, f3, 0.0f);
        db.iW.adX();
        db.iW.adY();
        db.iW.dM(true);
        db.iW.dd(518);
        db.iW.aei();
        float f6 = (float)bl2 / 0.0625f;
        float f7 = 32.0f;
        float f8 = f5 / 32.0f;
        float f9 = 8.0f;
        db.iW.r(f6 *= f8, f6, 1.0f);
        db.iW.s(f4 / 2.0f * (1.0f / f8) * 0.0625f, f9 * 0.0625f, -10.0f);
        db.iW.A(this.afx % 360.0f, 0.0f, 1.0f, 0.0f);
        b b2 = db.getInstance().fo();
        Set<UU> set = db.minecraft.getGameSettings().ahE();
        String string = b2.R(this.uuid);
        boolean bl3 = "slim".equals(string);
        WJ wJ3 = wJ2 == null ? b2.Q(this.uuid) : wJ2;
        if (wJ3 != null) {
            db.minecraft.UM().q(wJ3);
            this.akN.w(wJ3);
        } else {
            object = db.jl.eN();
            db.minecraft.UM().q((WJ)object);
            this.akN.w((WJ)object);
            set = EnumSet.allOf(UU.class);
        }
        this.a(bl3 ? this.akK : this.Xf, 0.0625f, set);
        db.getInstance().fc().a((UP)this.akN, bl3, 655360, 0xF000F0, true);
        db.iW.dd(518);
        db.iW.adT();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        object = akI.iterator();
        while (object.hasNext()) {
            int n2 = (Integer)object.next();
            Vg vg2 = this.akO[n2];
            if (vg2.isEmpty()) continue;
            boolean bl4 = n2 == 2;
            Wa wa2 = bl4 ? this.akL : this.akM;
            String string2 = vg2.kC().i(vg2);
            if (string2 == null) {
                if (n2 != 0) continue;
                db.minecraft.UV().a(vg2, wa2.a(Wa.a.BIPED_HEAD));
                continue;
            }
            db.minecraft.UM().q(db.minecraft.UV().a(vg2, n2, null));
            if (string2.contains("leather")) {
                int n3 = vg2.kC().j(vg2);
                float f10 = (float)(n3 >> 16 & 0xFF) / 255.0f;
                float f11 = (float)(n3 >> 8 & 0xFF) / 255.0f;
                float f12 = (float)(n3 & 0xFF) / 255.0f;
                db.iW.color(f10, f11, f12, 1.0f);
                this.a(wa2, n2);
                db.minecraft.UM().q(db.minecraft.UV().a(vg2, n2, "overlay"));
            }
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.a(wa2, n2);
            if (vg2.aaR() && db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().isDisableAllGlints()) continue;
        }
        db.iW.adW();
        db.iW.dd(515);
        db.iW.aeq();
        db.iW.aet();
        aDC.cvx = false;
        akJ = false;
    }

    private void a(Wa wa2, float f2, Set<UU> set) {
        wa2.a(Wa.a.BIPED_HEAD).d(f2, false);
        wa2.a(Wa.a.BIPED_BODY).d(f2, false);
        wa2.a(Wa.a.BIPED_RIGHT_ARM).d(f2, false);
        wa2.a(Wa.a.BIPED_LEFT_ARM).d(f2, false);
        wa2.a(Wa.a.BIPED_RIGHT_LEG).d(f2, false);
        wa2.a(Wa.a.BIPED_LEFT_LEG).d(f2, false);
        for (UU uU2 : set) {
            Wb wb2 = wa2.a(akH.get((Object)uU2));
            if (wb2 == null) continue;
            wb2.d(f2, false);
        }
    }

    private void a(Wa wa2, int n2) {
        switch (n2) {
            case 0: {
                wa2.a(Wa.a.BIPED_HEAD).d(0.0625f, false);
                wa2.a(Wa.a.BIPED_HEADWEAR).d(0.0625f, false);
                break;
            }
            case 1: {
                wa2.a(Wa.a.BIPED_BODY).d(0.0625f, false);
                wa2.a(Wa.a.BIPED_RIGHT_ARM).d(0.0625f, false);
                wa2.a(Wa.a.BIPED_LEFT_ARM).d(0.0625f, false);
                break;
            }
            case 2: {
                wa2.a(Wa.a.BIPED_BODY).d(0.0625f, false);
                wa2.a(Wa.a.BIPED_RIGHT_LEG).d(0.0625f, false);
                wa2.a(Wa.a.BIPED_LEFT_LEG).d(0.0625f, false);
                break;
            }
            case 3: {
                wa2.a(Wa.a.BIPED_RIGHT_LEG).d(0.0625f, false);
                wa2.a(Wa.a.BIPED_LEFT_LEG).d(0.0625f, false);
                break;
            }
        }
    }

    private void a(Wa wa2, int n2, float f2) {
        float f3 = (float)this.adj + f2;
        db.minecraft.UM().q(WN.aMz);
        aF.glPushMatrix();
        db.iW.adZ();
        db.iW.dd(514);
        db.iW.dM(false);
        float f4 = 0.5f;
        db.iW.color(f4, f4, f4, 1.0f);
        for (int i2 = 0; i2 < 2; ++i2) {
            db.iW.adW();
            db.iW.aW(768, 1);
            int n3 = db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().getGlintColor(null).brc();
            float f5 = (float)(n3 >> 16 & 0xFF) / 255.0f;
            float f6 = (float)(n3 >> 8 & 0xFF) / 255.0f;
            float f7 = (float)(n3 & 0xFF) / 255.0f;
            db.iW.color(f5, f6, f7, 1.0f);
            db.iW.matrixMode(5890);
            aF.identity();
            float f8 = 0.33333334f;
            db.iW.r(f8, f8, f8);
            db.iW.A(30.0f - (float)i2 * 60.0f, 0.0f, 0.0f, 1.0f);
            db.iW.s(0.0f, f3 * (0.001f + (float)i2 * 0.003f) * 20.0f, 0.0f);
            db.iW.matrixMode(5888);
            this.a(wa2, n2);
        }
        db.iW.matrixMode(5890);
        aF.identity();
        db.iW.matrixMode(5888);
        db.iW.dM(true);
        db.iW.dd(518);
        db.iW.aea();
        aF.glPopMatrix();
    }

    public void f(UUID uUID, String string) {
        this.uuid = uUID;
        db.getInstance().fo().l(this.uuid, string);
    }

    public void a(Vg[] vgArray) {
        this.akO = vgArray;
    }

    static {
        akH.put(UU.HAT, Wa.a.BIPED_HEADWEAR);
        akH.put(UU.JACKET, Wa.a.PLAYER_BODY_WEAR);
        akH.put(UU.LEFT_SLEEVE, Wa.a.PLAYER_LEFT_ARMWEAR);
        akH.put(UU.RIGHT_SLEEVE, Wa.a.PLAYER_RIGHT_ARMWEAR);
        akH.put(UU.LEFT_PANTS_LEG, Wa.a.PLAYER_LEFT_LEGWEAR);
        akH.put(UU.RIGHT_PANTS_LEG, Wa.a.PLAYER_RIGHT_LEGWEAR);
        akH.put(UU.CAPE, Wa.a.PLAYER_CLOAK);
    }
}

