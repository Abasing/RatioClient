/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.UY;
import net.badlion.a.Vg;
import net.badlion.a.Vj;
import net.badlion.a.Xy;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.gb;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.cI;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class cH
extends bF {
    @aBP
    @aBX(bpW="4.4")
    private MutableBoolean alwaysShow = new MutableBoolean(false);
    protected final transient Map<UY, String> cel = new HashMap<UY, String>();
    private final transient auh aUF = new auh(this);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient int cem = -1;
    private transient int cen = 0;

    public cH() {
        super(LC.cW("Item Info"), LC.cW("Display enchants briefly when picking up an item"), false, new Yv[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931220-Item-Info-Mod");
        this.iconDimension = new aU(78, 78);
        this.setShowInModslist(true);
        this.a(gb.GRAPHICS);
        this.h(new b(l.BOTTOM_RIGHT, 1.0f, 0.42777777f, 300.0f, 28.0f, 1920, 1080));
        this.ccW = true;
    }

    @Override
    public void init() {
        this.cel.put(UY.PROTECTION, "P");
        this.cel.put(UY.FIRE_PROTECTION, "FP");
        this.cel.put(UY.FEATHER_FALLING, "FF");
        this.cel.put(UY.BLAST_PROTECTION, "BP");
        this.cel.put(UY.PROJECTILE_PROTECTION, "PP");
        this.cel.put(UY.RESPIRATION, "R");
        this.cel.put(UY.AQUA_AFFINITY, "AA");
        this.cel.put(UY.THORNS, "T");
        this.cel.put(UY.DEPTH_STRIDER, "DS");
        this.cel.put(UY.FROST_WALKER, "FW");
        this.cel.put(UY.BINDING_CURSE, "CoB");
        this.cel.put(UY.SOUL_SPEED, "SS");
        this.cel.put(UY.SWIFT_SNEAK, "SwS");
        this.cel.put(UY.SHARPNESS, "SH");
        this.cel.put(UY.SMITE, "SM");
        this.cel.put(UY.BANE_OF_ARTHROPODS, "BoA");
        this.cel.put(UY.KNOCKBACK, "KB");
        this.cel.put(UY.FIRE_ASPECT, "FA");
        this.cel.put(UY.LOOTING, "L");
        this.cel.put(UY.SWEEPING, "SW");
        this.cel.put(UY.SWEEPING_EDGE, "SW");
        this.cel.put(UY.EFFICIENCY, "EFF");
        this.cel.put(UY.SILK_TOUCH, "ST");
        this.cel.put(UY.UNBREAKING, "UNB");
        this.cel.put(UY.FORTUNE, "F");
        this.cel.put(UY.POWER, "POW");
        this.cel.put(UY.PUNCH, "PUN");
        this.cel.put(UY.FLAME, "FLA");
        this.cel.put(UY.INFINITY, "INF");
        this.cel.put(UY.LUCK_OF_THE_SEA, "LoS");
        this.cel.put(UY.LURE, "LU");
        this.cel.put(UY.LOYALTY, "LOY");
        this.cel.put(UY.IMPALING, "IMP");
        this.cel.put(UY.RIPTIDE, "RT");
        this.cel.put(UY.CHANNELING, "CH");
        this.cel.put(UY.MULTISHOT, "MS");
        this.cel.put(UY.QUICK_CHARGE, "QC");
        this.cel.put(UY.PIERCING, "PC");
        this.cel.put(UY.MENDING, "MEN");
        this.cel.put(UY.VANISHING_CURSE, "CoV");
        this.cel.put(UY.BREACH, "Br");
        this.cel.put(UY.WIND_BURST, "WB");
        this.cel.put(UY.DENSITY, "DEN");
        this.customModText.b(this);
        auf.registerCallback(this, auf.ENCHANT_LIST, new cI(this));
        this.registerEvent(a.TICK_EVENT);
        super.init();
        this.customModText.bhM().a(auf.ENCHANT_LIST, this.graphicModeSettings.ji().bBe());
    }

    @Override
    public void reset() {
        this.getGraphicModeSettings().ji().bBf();
        this.getGraphicModeSettings().jg().bBf();
        this.customModText.bhU();
        this.defaultBox.setSize(300.0f, 28.0f);
        this.alwaysShow.setFalse();
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        super.a(yO2, f2, true);
        yO2.a(YJ.GENERAL).a((YN<?, ?>)new Zh(LC.b("Always show HUD", new Object[0]), this.alwaysShow).ff("alwaysShow"));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT) {
            UP uP2;
            if (this.alwaysShow.isFalse() && this.cen > 0) {
                --this.cen;
            }
            if ((uP2 = db.minecraft.UP()) == null) {
                return;
            }
            if (this.alwaysShow.isTrue()) {
                this.cen = 0;
            } else {
                int n2 = uP2.YF().abn();
                if (this.cem != n2) {
                    this.cen = 40;
                    this.cem = n2;
                }
            }
        }
        if (event instanceof fC) {
            this.getGraphicModeSettings().ji().awq();
            this.getGraphicModeSettings().jg().awq();
            if (!this.getText().isEmpty()) {
                this.customModText.bhQ();
            }
        }
        super.onEvent(event);
    }

    private String getText() {
        if (this.customModText.bia() && !this.customModText.bie()) {
            return "KB 1 BoA 2 FA 1";
        }
        if (db.getInstance().fD().isOpen()) {
            return "KB 1 BoA 2 FA 1";
        }
        if (db.minecraft.UP() == null || db.minecraft.UP().YD().isEmpty()) {
            return "";
        }
        if (db.minecraft.UP().YD().kC().aab()) {
            return this.bgg();
        }
        return this.bgh();
    }

    private String bgg() {
        StringBuilder stringBuilder = new StringBuilder();
        List<Xy> list = db.minecraft.UP().YD().kC().f(db.minecraft.UP().YD());
        if (list != null) {
            for (Xy xy2 : list) {
                if (xy2 == null) continue;
                Vj vj2 = db.minecraft.Ve().cV(xy2.ajY());
                String string = db.minecraft.d(vj2.getName(), new Object[0]);
                string = string + " " + (xy2.ajZ() + 1);
                stringBuilder.append(string).append(" ");
                if (xy2.ke() / 20 <= 0) continue;
                stringBuilder.append("(").append(xy2.ke() / 20 / 60).append(":").append(String.format(Locale.ROOT, "%02d", xy2.ke() / 20 % 60)).append(")").append(" ");
            }
        }
        return stringBuilder.toString().trim();
    }

    public String bgh() {
        StringBuilder stringBuilder = new StringBuilder();
        UP uP2 = db.minecraft.UP();
        Vg vg2 = uP2.YD();
        int n2 = db.getInstance().fr().ordinal();
        int n3 = 0;
        for (UY uY2 : UY.values()) {
            String string;
            int n4;
            if (uY2.version.ordinal() > n2 || (n4 = vg2.b(uY2)) == 0 || (string = this.cel.get((Object)uY2)) == null) continue;
            if (n3++ != 0) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(string).append(" ").append(n4);
        }
        return stringBuilder.toString();
    }

    @Override
    protected void eF(boolean bl2) {
        String string;
        if (!this.isEnabled()) {
            return;
        }
        if ((this.alwaysShow.isTrue() || this.cen > 0) && !(string = this.getText()).isEmpty()) {
            boolean bl3;
            boolean bl4 = bl3 = this.graphicModeSettings.iG().getValue() != false || !db.jn.Mm() || bl2;
            if (bl3) {
                float f2 = this.alwaysShow.isTrue() ? 255.0f : (float)this.cen / 255.0f;
                db.iW.color(1.0f, 1.0f, 1.0f, f2);
            }
            if (this.customModText.bia()) {
                this.customModText.bhR();
                this.c(this.customModText.bhT(), this.customModText.bhS(), bl3);
                this.customModText.a(this.aUF, bl2);
                this.fe(bl3);
            } else {
                int n2;
                if (!this.getGraphicModeSettings().iG().booleanValue()) {
                    n2 = db.minecraft.UO().cq(string);
                } else {
                    float f3 = 2.0f * (float)this.getScaleY();
                    n2 = (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f * f3, string) / f3);
                }
                int n3 = Math.max(this.ayg(), (n2 += 10) * 2);
                this.c((int)((double)n3 * (this.getScaleY() / this.getScaleX())), this.ayf(), bl3);
                this.aUF.c(0.0f, 0.0f, n3, this.ayf(), this.graphicModeSettings.jg());
                this.a(0, 0, (int)((double)n3 * this.getScaleX()), this.getHeight(), new cq(this.renderStringId, string));
                this.fe(bl3);
            }
        }
    }

    static /* synthetic */ String a(cH cH2) {
        return cH2.getText();
    }
}

