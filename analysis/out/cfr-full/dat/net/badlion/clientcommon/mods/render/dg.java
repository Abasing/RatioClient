/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.Map;
import net.badlion.a.AY;
import net.badlion.a.Aw;
import net.badlion.a.FH;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Wh;
import net.badlion.a.YJ;
import net.badlion.a.Yc;
import net.badlion.a.Ys;
import net.badlion.a.Yt;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eX;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.I;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class dg
extends Ys
implements Yt {
    public static boolean ceP = false;
    @aBP
    @Deprecated
    private I.e textColor = I.e.WHITE;
    @aBP
    private aCN tagTextColor = new aCN(-1);
    @aBP
    private MutableBoolean dynamicMode = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.6")
    private MutableBoolean allowModApi = new MutableBoolean(true);
    @aBP
    private MutableBoolean roundedCorners = new MutableBoolean();
    @aBP
    @aBX(bpW="4.4.4")
    private MutableBoolean showBackgroundColor = new MutableBoolean(true);
    private transient int ceQ;
    private transient long ceR;
    private transient boolean ceS;
    private transient HashSet<Integer> ceT = new HashSet();
    private final transient aCN ceU = new aCN(-5636096);
    private final transient aCN ceV = new aCN(-43691);
    private final transient aCN ceW = new aCN(-171);
    private final transient aCN ceX = new aCN(-11141291);
    private transient int ceY = 0;

    public dg() {
        super(LC.cW("TNT Time"), LC.cW("Shows the remaining time before tnt detonates."), false, Yv.HYPIXEL);
        this.iconDimension = new aU(100, 100);
        this.names.add("Hypixel");
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.WORLD_RENDER);
        this.registerEvent(a.ENTITY_DEATH);
    }

    @Override
    public void reset() {
        this.tagTextColor.setColor(-1);
        this.tagTextColor.d(aCN.a.STATIC);
        this.dynamicMode.setValue(false);
        this.allowModApi.setValue(true);
        this.roundedCorners.setValue(false);
        this.showBackgroundColor.setTrue();
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        Map<String, Map<zu<?>, String>> map = super.getSettings(iR2, f2);
        Map<zu<?>, String> map2 = Ys.addOrSetCategory(map, YJ.GENERAL);
        String string = LC.b("Text Color", new Object[0]);
        map2.put(new FH(f2, string, new AY(this.tagTextColor)), string);
        String string2 = LC.b("Dynamic Color", new Object[0]);
        map2.put(new FH(f2, string2, new Aw(this.dynamicMode)), string2);
        String string3 = LC.b("Allow Mod API", new Object[0]);
        String string4 = LC.b("Allow for other servers to hook into this mod to make it more accurate.", new Object[0]);
        map2.put(new FH(f2, string3, string4, this, "allowModApi", new Aw(this.allowModApi)), string3);
        String string5 = LC.b("Rounded Corners", new Object[0]);
        map2.put(new FH(f2, string5, new Aw(this.roundedCorners)), string5);
        String string6 = LC.b("Show Background", new Object[0]);
        map2.put(new FH(f2, string6, LC.b("If this is turned off, no background is rendered,{0}otherwise the setting in nametags mod (if enabled){0}is used.", "\n"), new Aw(this.showBackgroundColor)), string6);
        return map;
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fT) {
            this.KO();
        } else if (event instanceof fY) {
            this.tagTextColor.awq();
            try {
                ceP = true;
                this.dw(db.minecraft.UR().ake());
            }
            finally {
                ceP = false;
            }
        } else if (event instanceof eX) {
            eX eX2 = (eX)event;
            int n2 = eX2.kw().Wy();
            this.ceT.remove(n2);
        }
        super.onEvent(event);
    }

    private void KO() {
        UP uP2 = db.minecraft.UP();
        if (uP2 != null) {
            Vg vg2 = uP2.YE();
            if (vg2.isEmpty() || vg2.kC() == null) {
                return;
            }
            if (!vg2.aaG()) {
                return;
            }
            String string = vg2.getDisplayName();
            if (string.contains("Superboom TNT") && this.ceS) {
                if (vg2.getStackSize() != this.ceQ) {
                    this.ceS = false;
                    this.ceR = System.currentTimeMillis();
                } else {
                    this.ceQ = vg2.getStackSize();
                }
            }
        }
        if (this.ceR > 250L) {
            this.ceS = true;
        }
    }

    private void dw(float f2) {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return;
        }
        for (UI uI2 : yc2.getEntities()) {
            if (uI2.Xx() == -1) continue;
            if (uI2.Xx() == 80 && !this.ceS) {
                this.ceT.add(uI2.Wy());
            }
            aCN aCN2 = this.bD(uI2.Xx(), uI2.Wy());
            String string = this.O((float)(uI2.Xx() + this.getOffset(uI2.Wy())) / 20.0f);
            if (db.kG.a(null) && !this.roundedCorners.getValue().booleanValue()) {
                double d2 = db.minecraft.getRenderManager().acs();
                double d3 = db.minecraft.getRenderManager().act();
                double d4 = db.minecraft.getRenderManager().acu();
                double d5 = uI2.Xu() + (uI2.lO() - uI2.Xu()) * (double)f2;
                double d6 = uI2.Xv() + (uI2.lP() - uI2.Xv()) * (double)f2;
                double d7 = uI2.Xw() + (uI2.lQ() - uI2.Xw()) * (double)f2;
                if (db.getInstance().fr() != aBS.v1_7) {
                    d6 += 0.5;
                }
                db.kG.a(uI2.WI(), uI2.XF().aBu, ab.mp(string), d5 - d2, d6 - d3 + (double)uI2.getHeight(), d7 - d4, aCN2.brc(), false, this.tagTextColor.brj());
                continue;
            }
            aF.glPushMatrix();
            Wh.k(uI2);
            int n2 = db.minecraft.getRenderManager().i(uI2);
            aCN aCN3 = db.getInstance().getWrapper().getActiveModProfile().getNameTags().Ic();
            if (this.showBackgroundColor.isFalse()) {
                aCN3 = aCN.csq;
            }
            Wh.a(ab.mp(string), 0, 0, false, aCN2.brc(), aCN2.brc(), n2, this.roundedCorners.isTrue() ? 1.0f : 0.0f, false, aCN3);
            aF.glPopMatrix();
        }
    }

    private aCN bD(int n2, int n3) {
        if (this.dynamicMode.isFalse()) {
            return this.tagTextColor;
        }
        if (n2 < 10) {
            return this.ceU;
        }
        int n4 = 80 + this.getOffset(n3);
        double d2 = (double)n2 / (double)n4;
        if (d2 < 0.33) {
            return this.ceV;
        }
        if (d2 < 0.66) {
            return this.ceW;
        }
        return this.ceX;
    }

    private int getOffset(int n2) {
        aKv.b b2;
        if (this.ceY != 0) {
            return this.ceY;
        }
        UP uP2 = db.minecraft.UP();
        aKv aKv2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        if (uP2 != null && aKv2.atA() && (b2 = aKv2.bEb()) != null) {
            if (b2.bEk() != null) {
                if (b2.bEk().equalsIgnoreCase("BEDWARS") && !db.getInstance().fr().is1_8AndUp()) {
                    return -29;
                }
                if (b2.bEk().equalsIgnoreCase("SKYBLOCK") && this.ceT.contains(n2)) {
                    return -38;
                }
            }
            if (b2.getMode() != null && b2.getMode().equalsIgnoreCase("PVP_CTW")) {
                return -38;
            }
        }
        return 0;
    }

    private String O(double d2) {
        long l2 = (int)Math.round(d2 * 100.0);
        long l3 = l2 % 100L;
        if (l3 == 0L) {
            return l2 / 100L + ".00";
        }
        if (l3 % 10L == 0L) {
            return l2 / 100L + "." + l3;
        }
        StringBuilder stringBuilder = new StringBuilder(l2 / 100L + ".");
        if (l3 < 10L) {
            stringBuilder.append("0").append(l3);
        } else {
            stringBuilder.append(l3);
        }
        return stringBuilder.toString();
    }

    @Override
    public void h(JsonObject jsonObject) {
        if (this.allowModApi.isTrue()) {
            this.ceY = jsonObject.get("fuseOffset").getAsInt();
        }
    }

    @Override
    public void anD() {
        this.ceY = 0;
    }

    public MutableBoolean bgt() {
        return this.showBackgroundColor;
    }

    public static dg bgu() {
        return db.getInstance().getWrapper().getActiveModProfile().getTntTime();
    }
}

