/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.Vt;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Xy;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.aCX;
import net.badlion.a.aEI;
import net.badlion.a.afa;
import net.badlion.a.ais;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.fY;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.I;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.bd;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cm;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class bc
extends bF {
    @aBP
    private final MutableBoolean showSelf = new MutableBoolean(true);
    @aBP
    private String displayValue = "Level";
    @aBP
    private final List<String> displayValues = new ArrayList<String>();
    @aBP
    private final aCN prefixModColor = new aCN(-11141121);
    @aBP
    private final aCN suffixModColor = new aCN(-171);
    @aBP
    @Deprecated
    private final I.e prefixColor = I.e.AQUA;
    @aBP
    @Deprecated
    private final I.e suffixColor = I.e.YELLOW;
    private final transient aCN backgroundColor = new aCN(0x40000000);

    public bc() {
        super(LC.cW("LevelHead"), LC.cW("Display Hypixel player levels above their heads"), false, Yv.HYPIXEL);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991279-LevelHead-Mod");
        this.names.add("Hypixel");
        this.addModCredits(new Yu(LC.cW("Created by Sk1er")).a(Yu.a.TWITTER, "https://twitter.com/Sk1er_").a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCupmKYprhkHcb5DJyRgA3zw"));
        this.iconDimension = new aU(66, 80);
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        if (!this.displayValues.contains("Level")) {
            this.displayValues.add("Level");
        }
        this.registerEvent(a.WORLD_RENDER);
        super.init();
    }

    @Override
    public void reset() {
        this.showSelf.setValue(true);
        this.displayValue = "Level";
        this.prefixModColor.setColor(-11141121);
        this.prefixModColor.d(aCN.a.STATIC);
        this.suffixModColor.setColor(-171);
        this.suffixModColor.d(aCN.a.STATIC);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Show in F5", new Object[0]), this.showSelf), db.eX() ? null : new Zh(LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), new Ze<String>(LC.b("Value", new Object[0]), this.displayValue, new String[]{"Level", "Bedwars Level", "Karma", "Achievement Points", "Friends", "Quests", "Wins", "Total Coins", "Total Kills", "Guild", "Guild Level"}, new bd(this)));
        yO2.a(YJ.COLOR).a(new Zj(LC.b("Prefix Color", new Object[0]), this.prefixModColor).aoK(), new Zj(LC.b("Suffix Color", new Object[0]), this.suffixModColor).aoK());
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fY) {
            this.suffixModColor.awq();
            this.prefixModColor.awq();
        }
        super.onEvent(event);
    }

    public boolean beX() {
        return db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA();
    }

    private Pair<String, String> C(UUID uUID) {
        Object object;
        aCX aCX2 = db.getInstance().eY();
        JsonObject jsonObject = aCX2.bsb().get(uUID);
        if (jsonObject == null) {
            db.getInstance().fH().LQ().addPlayer(uUID);
            return null;
        }
        String string = this.displayValue;
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null) {
            string = "Level";
            jsonElement = jsonObject.get(string);
        }
        if (jsonElement == null) {
            return null;
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (jsonPrimitive.isString()) {
                object = jsonPrimitive.getAsString();
            } else if (jsonPrimitive.isBoolean()) {
                object = jsonPrimitive.getAsBoolean() ? "True" : "False";
            } else if (jsonPrimitive.isNumber()) {
                double d2;
                object = jsonPrimitive.getAsNumber();
                if (string.equals("Guild Level") && (d2 = jsonPrimitive.getAsDouble()) != (double)((long)d2)) {
                    return Pair.of(string, cm.format(d2));
                }
            } else {
                object = "ERROR";
            }
        } else {
            object = jsonElement.isJsonNull() ? "NONE" : "ERROR";
        }
        return Pair.of(string, String.valueOf(object));
    }

    public void a(UP uP2, float f2) {
        this.a(uP2, f2, aF.cGd.y << 16 | aF.cGd.x);
    }

    public void a(UP uP2, float f2, int n2) {
        if (db.minecraft.getGameSettings().isHideGUI()) {
            return;
        }
        Pair<String, String> pair = this.s(uP2);
        Pair<String, String> pair2 = afa.awV().i(uP2);
        if (pair == null && pair2 == null) {
            return;
        }
        if (!uP2.dA(true) || !uP2.YT() || uP2.lL()) {
            return;
        }
        for (Xy xy2 : uP2.YJ()) {
            if (xy2.ajY() != 14) continue;
            return;
        }
        double d2 = uP2.Xu() + (uP2.lO() - uP2.Xu()) * (double)f2 - db.minecraft.getRenderManager().acs();
        double d3 = uP2.Xv() + (uP2.lP() - uP2.Xv()) * (double)f2 - db.minecraft.getRenderManager().act();
        double d4 = uP2.Xw() + (uP2.lQ() - uP2.Xw()) * (double)f2 - db.minecraft.getRenderManager().acu();
        double d5 = uP2.f(db.minecraft.Vj());
        if (d5 < 4096.0) {
            boolean bl2;
            float f3 = 1.0f;
            if (ais.s(uP2)) {
                f3 = ais.t(uP2);
            }
            double d6 = (double)(uP2.getHeight() * f3) + 0.5 + 0.3;
            Wy wy2 = uP2.YV();
            Wx wx2 = wy2.dr(2);
            boolean bl3 = bl2 = wx2 != null && d5 < 100.0;
            if (bl2) {
                d6 += 0.25;
            }
            d6 += db.getInstance().eY().ai(uP2);
            afa afa2 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
            boolean bl4 = uP2.WI().equals(db.minecraft.lT().getPlayerUUID());
            if (bl4 && !afa2.awE()) {
                d6 -= 0.29;
                if (bl2) {
                    d6 -= 0.25;
                }
                d6 -= aEI.a(uP2, 0.0);
            }
            if (pair != null) {
                bc.a(pair.getA() + ": ", pair.getB(), d2, d3 + d6, d4, this.prefixModColor, this.suffixModColor, afa2.isEnabled() ? afa2.Ic() : this.backgroundColor, this.graphicModeSettings.iG().getValue(), afa2.awH(), n2);
                d6 += 0.25;
            }
            if (pair2 != null) {
                bc.a(pair2.getA(), pair2.getB(), d2, d3 + d6, d4, afa2.awS(), aCN.afV, afa2.Ic(), afa2.isBadlionFont(), afa2.awH(), n2);
            }
        }
    }

    private Pair<String, String> s(UP uP2) {
        if (!this.isEnabled() || !this.beX()) {
            return null;
        }
        if (uP2.WI().equals(db.minecraft.lT().getPlayerUUID()) && !this.showSelf.isTrue()) {
            return null;
        }
        return this.C(uP2.WI());
    }

    private static void a(String string, String string2, double d2, double d3, double d4, aCN aCN2, aCN aCN3, aCN aCN4, boolean bl2, boolean bl3, int n2) {
        Vt vt2 = db.minecraft.UO();
        db.iW.aes();
        aBS aBS2 = db.getInstance().fr();
        aEI.a(d2, d3, d4, aBS2);
        db.iW.adW();
        db.iW.dM(false);
        db.iW.adX();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        String string3 = string2;
        string2 = string + string3;
        int n3 = vt2.cq(string2) / 2;
        if (bl2) {
            bc.a(aCN4, aCN2, aCN3, string, string3, bl3, n2);
        } else {
            db.iY.a(-n3 - 1, -1, n3 + 1, 8, aCN4);
            bc.a(vt2, string, -n3, aCN2, bl3, n2);
            bc.a(vt2, string3, -(n3 - vt2.cq(string)), aCN3, bl3, n2);
        }
        if (!db.getInstance().fr().is1_16()) {
            db.iW.adV();
        }
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aet();
    }

    private static void a(aCN aCN2, aCN aCN3, aCN aCN4, String string, String string2, boolean bl2, int n2) {
        float f2 = 10.0f;
        float f3 = 8.0f * f2;
        float f4 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f3, string) / f2;
        float f5 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f3, string2) / f2;
        float f6 = f4 + f5;
        int n3 = (int)f6 / 2;
        db.iY.a(-n3 - 2, -1, n3 + 1, 8, aCN2);
        float f7 = f6 + 2.0f;
        float f8 = f6 / 2.0f;
        float f9 = f7 / 2.0f;
        float f10 = (f7 - (float)((int)f7)) / 2.0f;
        db.iW.s(f10 - f9 - 1.0f, -1.0f, 0.0f);
        float f11 = f9 - f8;
        db.iW.s(f11 - f10, 0.0f, 0.0f);
        db.iW.r(1.0f / f2, 1.0f / f2, 1.0f);
        Vt vt2 = db.minecraft.UO();
        vt2.dD(true);
        db.iW.adY();
        db.iW.dM(true);
        db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, f3, string, aCN3, bl2);
        db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)((int)f4 * (int)f2), 0.0f, f3, string2, aCN4, bl2);
        vt2.dD(false);
    }

    private static void a(Vt vt2, String string, int n2, aCN aCN2, boolean bl2, int n3) {
        db.iW.adY();
        db.iW.dM(true);
        vt2.dD(true);
        vt2.a(string, (float)n2, 0.0f, aCN2.brc(), bl2, n3);
        vt2.dD(false);
    }

    public boolean beY() {
        return this.isEnabled() && this.showSelf.booleanValue();
    }

    static /* synthetic */ String a(bc bc2, String string) {
        bc2.displayValue = string;
        return bc2.displayValue;
    }
}

