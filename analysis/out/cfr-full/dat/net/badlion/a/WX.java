/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.Aw;
import net.badlion.a.Dz;
import net.badlion.a.EN;
import net.badlion.a.Er;
import net.badlion.a.Fe;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Iq;
import net.badlion.a.Iw;
import net.badlion.a.KV;
import net.badlion.a.Kb;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.Mb;
import net.badlion.a.Mn;
import net.badlion.a.Mx;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.Nt;
import net.badlion.a.OG;
import net.badlion.a.Yl;
import net.badlion.a.Yq;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.aCU;
import net.badlion.a.aDg;
import net.badlion.a.aDi;
import net.badlion.a.aGd;
import net.badlion.a.aGe;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aHV;
import net.badlion.a.aJC;
import net.badlion.a.aJE;
import net.badlion.a.aKC;
import net.badlion.a.aKl;
import net.badlion.a.aNH;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.azX;
import net.badlion.a.dE;
import net.badlion.a.dF;
import net.badlion.a.dM;
import net.badlion.a.dQ;
import net.badlion.a.dS;
import net.badlion.a.dV;
import net.badlion.a.db;
import net.badlion.a.eb;
import net.badlion.a.gP;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.hL;
import net.badlion.a.hm;
import net.badlion.a.nd;
import net.badlion.a.nr;
import net.badlion.a.oK;
import net.badlion.a.oX;
import net.badlion.a.qk;
import net.badlion.a.wF;
import net.badlion.a.wG;
import net.badlion.a.yM;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.redirect.e;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.bs;
import net.badlion.clientcommon.util.by;
import net.badlion.clientcommon.util.co;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class wx
extends yM {
    protected static final Logger LOGGER = LogManager.getLogger(wx.class);
    private static wx QU = null;
    protected final Map<wF, List<zV.a>> QV = new HashMap<wF, List<zV.a>>();
    protected EN<?> BI;
    protected zV Ew;
    protected boolean QW = false;
    protected boolean QX = false;
    protected boolean QY = false;
    protected aDi QZ = null;
    protected boolean Ra = false;
    protected JsonObject Rb = null;
    protected boolean Rc = false;
    protected JsonObject Rd = null;
    protected boolean Re = false;
    protected JsonObject Rf = null;
    protected long Rg = 0L;
    protected boolean Rh = false;
    protected JsonObject Ri = null;
    protected long Rj = 0L;
    protected wF Rk;
    protected wF Rl;
    protected boolean Rm = false;
    protected final String ED;

    public wx(String string) {
        this.ED = string;
        this.aM(true);
        this.aN(db.minecraft.kA() == null);
        this.b(this.sO(), null);
        QU = this;
    }

    protected abstract wF sO();

    @Override
    public void tick() {
        super.tick();
        if (!this.QW && db.getInstance().eY().bsc() == null) {
            db.getInstance().eY().brV();
            this.QW = true;
        }
        if (!this.QX && db.getInstance().eY().bsc() != null) {
            this.QX = true;
            List<aCU> list = db.getInstance().eY().bsc().buK();
            for (aCU aCU2 : list) {
                switch (aCU2.brv()) {
                    case CAPE: {
                        if (this.QY) break;
                        this.QY = true;
                        try {
                            this.QZ = (aDi)db.iR.fromJson((JsonElement)aCU2.bry(), aDi.class);
                        }
                        catch (Exception exception) {
                            LOGGER.catching((Throwable)exception);
                        }
                        break;
                    }
                    case SHIELD: {
                        this.Ra = true;
                        this.Rb = aCU2.bry();
                        break;
                    }
                    case BOW: {
                        this.Rc = true;
                        this.Rd = aCU2.bry();
                        break;
                    }
                    case MASK: 
                    case NOSE: 
                    case EYES: {
                        this.Re = true;
                        this.Rf = aCU2.bry();
                        break;
                    }
                    case BANDANA: {
                        this.Rh = true;
                        this.Ri = aCU2.bry();
                    }
                }
            }
            this.qX();
        }
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.getInstance().getModProfileManager().aoe();
        QU = null;
    }

    public void a(wF wF2, zV.a ... aArray) {
        this.a(wF2, Arrays.asList(aArray));
    }

    public void a(wF wF2, List<zV.a> list) {
        List<zV.a> list2 = this.QV.get(wF2);
        if (list2 == null) {
            list2 = new ArrayList<zV.a>();
            this.QV.put(wF2, list2);
        }
        list2.addAll(list);
    }

    private void qX() {
        double d2;
        String string = wF.COSMETICS.getName();
        ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
        if (this.QY) {
            if (this.QZ == null) {
                this.QZ = new aDi();
            }
            arrayList.add(this.a(string, LC.b("Cloak Type", new Object[0]), this.QZ.bub(), dF.c.values(), (T c2) -> {
                this.QZ.c((dF.c)((Object)c2));
                db.getInstance().eY().a(aNH.CAPE, (JsonObject)db.iR.toJsonTree((Object)this.QZ));
            }));
            arrayList.add(this.a(string, LC.b("Cloak Shoulders", new Object[0]), LC.b("Disable/Enable the shoulder part on your cloak", new Object[0]), new MutableBoolean(this.QZ.buc()), (MutableBoolean mutableBoolean) -> {
                this.QZ.hj(mutableBoolean.booleanValue());
                db.getInstance().eY().a(aNH.CAPE, (JsonObject)db.iR.toJsonTree((Object)this.QZ));
            }));
        }
        if (this.Ra) {
            arrayList.add(this.a(string, LC.b("Shield Location", new Object[0]), aDg.fromGlobalData(this.Rb), aDg.values(), (T aDg2) -> {
                if (this.Rb == null) {
                    this.Rb = new JsonObject();
                }
                this.Rb.addProperty("location", aDg2.name());
                db.getInstance().eY().a(aNH.SHIELD, this.Rb);
            }));
        }
        if (this.Rc) {
            arrayList.add(this.a(string, LC.b("Bow Location", new Object[0]), aDg.fromGlobalData(this.Rd), aDg.values(), (T aDg2) -> {
                if (this.Rd == null) {
                    this.Rd = new JsonObject();
                }
                this.Rd.addProperty("location", aDg2.name());
                db.getInstance().eY().a(aNH.BOW, this.Rd);
            }));
        }
        if (this.Re) {
            d2 = 0.0;
            if (this.Rf != null && this.Rf.has("location")) {
                d2 = this.Rf.get("location").getAsDouble();
            }
            arrayList.add(this.a(string, LC.b("Face Cosmetic Location", new Object[0]), new DecimalFormat("0.0"), -1.0f, 1.0f, 0.1f, new MutableDouble(d2), (Iq<?> iq2, float f2) -> {
                if (System.currentTimeMillis() - 600L > this.Rg) {
                    this.Rg = System.currentTimeMillis();
                    db.jp.a(() -> {
                        if (this.Rf == null) {
                            this.Rf = new JsonObject();
                        }
                        this.Rf.addProperty("location", (Number)Float.valueOf(f2));
                        db.getInstance().eY().a(aNH.EYES, this.Rf);
                    }, 600L);
                }
            }));
        }
        if (this.Rh) {
            d2 = 0.0;
            if (this.Ri != null && this.Ri.has("location")) {
                d2 = this.Ri.get("location").getAsDouble();
            }
            arrayList.add(this.a(string, LC.b("Bandana Location", new Object[0]), new DecimalFormat("0.0"), -1.0f, 1.0f, 0.1f, new MutableDouble(d2), (Iq<?> iq2, float f2) -> {
                if (System.currentTimeMillis() - 600L > this.Rj) {
                    this.Rj = System.currentTimeMillis();
                    db.jp.a(() -> {
                        if (this.Ri == null) {
                            this.Ri = new JsonObject();
                        }
                        this.Ri.addProperty("location", (Number)Float.valueOf(f2));
                        db.getInstance().eY().a(aNH.BANDANA, this.Ri);
                    }, 600L);
                }
            }));
        }
        this.a(wF.COSMETICS, arrayList);
        if (this.Ew != null) {
            this.Ew.Bl();
        }
    }

    protected void bw(String string) {
        if (!this.Rm) {
            this.Rl = this.Rk;
            this.Rm = true;
            this.Ew.n(this.xw());
        }
        this.Ew.aK(string);
    }

    protected void xv() {
        this.Rm = false;
        this.b(this.Rl == null ? this.Rk : this.Rl, null);
    }

    protected List<zV.a> xw() {
        ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
        for (Map.Entry<wF, List<zV.a>> entry : this.QV.entrySet()) {
            if (entry.getKey() == null || entry.getKey().equals(wF.NONE)) continue;
            for (zV.a a2 : entry.getValue()) {
                if (a2 == null) continue;
                arrayList.add(a2);
            }
        }
        return arrayList;
    }

    public void b(wF wF2) {
        this.b(wF2, null);
    }

    protected void b(wF wF2, List<zV.a> list) {
        this.Rk = wF2;
        if (this.Ew != null) {
            if (list != null) {
                this.Ew.n(list);
            } else {
                this.Ew.n(this.c(wF2));
                if (this.Ew.isRegistered()) {
                    this.Ew.Bj().Bz().nF();
                    this.Ew.reset();
                }
            }
        }
        if (this.BI != null && !this.Rm) {
            this.BI.Eg().cf(null);
        }
    }

    public static wF xx() {
        if (QU == null) {
            return wF.NONE;
        }
        return wx.QU.Rk;
    }

    public void xy() {
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        dE dE2 = db.getInstance().fu();
        dF dF2 = yl2.getBetterframesConfig();
        KV kV2 = db.getInstance().eZ();
        dM dM2 = yl2.getFriendSettings();
        eb eb2 = yl2.getSlideoutSettings();
        OG oG2 = db.getInstance().fl();
        this.a(dF2);
        this.b(dF2);
        this.a(dE2, dF2);
        this.a(dE2, kV2, dM2, oG2, yl2.getLocalPartySettings(), yl2.getRemotePartySettings());
        this.a(dF2, dE2, eb2);
        this.d(dF2);
        this.e(dF2);
        this.xz();
    }

    private void a(dF dF2) {
        String string = wF.GENERAL.getName();
        zV.a[] aArray = new zV.a[7];
        aArray[0] = this.bx(string);
        aArray[1] = this.a(string, LC.b("Gui Debug", new Object[0]), LC.b("Enable / Disable Debug on GUI editor {0}Helps the developers to investigate any GUI issues", "\n"), dF2.getGuiDebug(), (MutableBoolean mutableBoolean) -> dF2.getGuiDebug().setValue(mutableBoolean.getValue()));
        aArray[2] = this.a(string, LC.b("Smart Disconnect", new Object[0]), LC.b("Shows a popup making sure you want to disconnect from a world / server.", new Object[0]), dF2.getSmartDisconnect(), (MutableBoolean mutableBoolean) -> dF2.getSmartDisconnect().setValue(mutableBoolean.getValue()));
        aArray[3] = this.a(string, LC.b("Auto Reconnect", new Object[0]), LC.b("Automatically reconnect to servers when you get disconnected.", new Object[0]), dF2.getAutoReconnect(), (MutableBoolean mutableBoolean) -> dF2.getAutoReconnect().setValue(mutableBoolean.getValue()));
        aArray[4] = this.a(string, LC.b("Badlion Logo Location", new Object[0]), dF2.getWatermarkLocation(), dF.h.values(), dF2::setWatermarkLocation);
        aArray[5] = this.a(string, LC.b("Auto Reconnect Seconds", new Object[0]), new DecimalFormat("0"), 3.0f, 15.0f, 1.0f, dF2.getAutoReconnectSeconds(), null);
        aArray[6] = db.getInstance().fr().is1_16AndUp() && db.minecraft.Vt() ? this.a(string, LC.b("BLC Menu's", new Object[0]), LC.b("Data Pack Editor", new Object[0]), db.getInstance().fu().iw()) : null;
        this.a(wF.GENERAL, aArray);
        if (db.eX()) {
            this.a(wF.GENERAL, this.bx(LC.b("Mods", new Object[0])), this.a(string, LC.b("Mod Text Shadow", new Object[0]), LC.b("Enable / Disable Text Shadow on mods", new Object[0]), dF2.getLiteTextShadow(), (MutableBoolean mutableBoolean) -> db.jn.clearCache()), this.a(string, LC.b("Mod Badlion Font", new Object[0]), LC.b("Enable / Disable Badlion font on mods", new Object[0]), dF2.getLiteFancyFont(), (MutableBoolean mutableBoolean) -> {
                db.jn.clearCache();
                for (Yq yq2 : db.getInstance().getActiveModProfile().getAllMods()) {
                    if (!(yq2 instanceof bF)) continue;
                    ((bF)yq2).aqW();
                }
            }), this.a(string, LC.b("Mod Vanilla Font", new Object[0]), LC.b("Enable / Disable Vanilla font on mods", new Object[0]), dF2.getLiteVanillaFont(), (MutableBoolean mutableBoolean) -> db.jn.clearCache()), this.a(string, LC.b("Hide Mods in F3", new Object[0]), LC.b("Hides mods in the debug screen that have support for it", new Object[0]), dF2.getLiteHideInF3(), (MutableBoolean mutableBoolean) -> dF2.getLiteHideInF3().setValue(mutableBoolean.getValue())));
        }
        if (SystemUtils.IS_OS_WINDOWS && !db.getInstance().fr().is1_14AndUp()) {
            this.a(wF.GENERAL, this.a(string, LC.b("Use Raw Mouse Input", new Object[0]), dF2.getUseRawInput(), (MutableBoolean mutableBoolean) -> bs.hB(mutableBoolean.isTrue())));
        }
        this.a(wF.GENERAL, this.a(string, LC.b("Disable Scroll Wheel", new Object[0]), LC.b("Disable scrolling in the hotbar", new Object[0]), dF2.getDisableScroll(), null));
    }

    private void b(dF dF2) {
        boolean bl2;
        String string = wF.GRAPHICS.getName();
        String string2 = LC.b("Render Options", new Object[0]);
        this.a(wF.GRAPHICS, this.bx(string), this.a(string, LC.b("Modern Keybind Handling", new Object[0]), LC.b("Enable / Disable not having to press movement keys again after closing inventory or other GUIs.", new Object[0]), dF2.getPersistMovement(), null).d(LC.b("Persist", new Object[0]), LC.b("Movement", new Object[0])), this.a(string, LC.b("Scrollable Tooltips", new Object[0]), LC.b("Enable / Disable scrollable tooltips", new Object[0]), dF2.getScrollableTooltip(), null), this.a(string, LC.b("Scrollable Size Limit", new Object[0]), LC.b("Enable / Disable height limit for scrollables", new Object[0]), dF2.getScrollableSizeLimit(), null), this.a(string, LC.b("Scrollable Max Height", new Object[0]), new DecimalFormat("0"), 0.0f, 50.0f, 1.0f, dF2.getScrollableMaxHeight(), null));
        if (dF2.getScrollableTooltip().isTrue()) {
            this.a(wF.GRAPHICS, this.a(string, LC.b("Scrollable Tooltips Smooth Mode", new Object[0]), LC.b("Move the tooltip rendering up and down instead of removing the first lines", new Object[0]), dF2.getScrollableTooltipSmooth(), null));
        }
        this.a(wF.GRAPHICS, this.bx(string2), this.a(string2, LC.b("Fix Item Stitching", new Object[0]), LC.b("Removes pixel cracks in items", new Object[0]), dF2.getItemStitching(), (MutableBoolean mutableBoolean) -> db.jg.cT()), this.a(string2, LC.b("Weather", new Object[0]), LC.b("Enable / Disable the weather", new Object[0]), dF2.isWeather(), null), this.a(string2, LC.b("Dirt Screen", new Object[0]), LC.b("Turn on/off the dirt screen you see when you change worlds.", new Object[0]), dF2.isWorldSwitchDirtScreen(), null), !db.getInstance().fr().is1_18AndUp() ? this.a(string2, LC.b("Centered Potion Inventory", new Object[0]), LC.b("Always keep your inventory center when you have potion effects.", new Object[0]), dF2.getCenteredPotionInventory(), null) : null, this.a(string2, LC.b("Borderless Fullscreen", new Object[0]), dF2.getBorderlessWindow(), (MutableBoolean mutableBoolean) -> {
            if (db.minecraft.UC()) {
                try {
                    db.getInstance().getWrapper().handleFullScreen();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }), this.a(string2, LC.b("Block Harvest Particles", new Object[0]), dF2.getBlockHarvestParticles(), null), this.a(string2, LC.b("Model Bobbing Only", new Object[0]), LC.b("Eliminate the world bobbing, if view bobbing is enabled.", new Object[0]), dF2.getModelBobbingOnly(), null), this.a(string2, LC.b("Disable Achievements", new Object[0]), LC.b("Disable in-game achievement notifications.", new Object[0]), dF2.isDisableAcheievements(), null), this.a(string2, LC.b("Crosshair in F5", new Object[0]), LC.b("Disable / enable the crosshair in F5.", new Object[0]), dF2.getCrosshairInF5(), (MutableBoolean mutableBoolean) -> db.getInstance().getActiveModProfile().getCrosshair().bej().setValue(mutableBoolean.getValue())), db.getInstance().fr().is1_12AndUp() ? this.a(string2, LC.b("Hide Vanilla PotionStatus", new Object[0]), LC.b("Turn on/off the vanilla minecraft potionstatus hud.", new Object[0]), dF2.getRemoveVanillaPotionHud(), null) : null);
        boolean bl3 = bl2 = aKC.bEy() && db.getInstance().fr().is1_19AndUp();
        if (!db.getInstance().ft() && !bl2) {
            this.a(wF.GRAPHICS, this.a(string2, LC.b("No Fog", new Object[0]), LC.b("Disables Fog", new Object[0]), dF2.getNoFog(), null));
        }
    }

    private void a(dE dE2, dF dF2) {
        String string2 = LC.b("FPS Boost", new Object[0]);
        String string3 = LC.b("Visuals", new Object[0]);
        String string4 = LC.b("Render Distance", new Object[0]);
        String string5 = LC.b("Extra", new Object[0]);
        dF.f[] fArray = dF.f.values();
        dF.b[] bArray = dF.b.values();
        ArrayUtils.reverse((Object[])fArray);
        ArrayUtils.reverse((Object[])bArray);
        cx<MutableBoolean> cx2 = mutableBoolean -> {};
        zV.a[] aArray = new zV.a[9];
        aArray[0] = this.bx(string2);
        aArray[1] = this.a(string2, LC.b("FPS Boost/Improved Rendering", new Object[0]), LC.b("Speeds up the Font rendering and general miscellaneous improvements", new Object[0]), dF2.getFpsBoost(), (MutableBoolean mutableBoolean) -> db.jn.clearCache());
        aArray[2] = this.a(string2, LC.b("Chunk Optimizations", new Object[0]), LC.b("Optimize GPU load to speed up chunk Rendering. Not recommended for integrated graphics cards", new Object[0]), dF2.getWorldOptimization(), (MutableBoolean mutableBoolean) -> {
            db.minecraft.Vg();
            db.jr.onSettingsChanged();
        }, db.jq::Nf);
        aArray[3] = db.getInstance().fr().is1_19AndUp() ? this.a(string2, LC.b("Experimental Chunk Optimizations", new Object[0]), LC.b("Experimental Chunk Optimizations", new Object[0]), dF2.getExperimentalWorldOptimizations(), (MutableBoolean mutableBoolean) -> {
            if (mutableBoolean.isTrue() && db.getInstance().getActiveModProfile().getShaders().isEnabled()) {
                db.getInstance().fI().d(new qk(LC.b("Betterframes", new Object[0]), LC.b("Please disable BLC Shaders to use experimental Chunk Optimisations", new Object[0]), null, null, null));
                mutableBoolean.setFalse();
                return;
            }
            db.minecraft.Vg();
            db.jr.onSettingsChanged();
        }, Mn::Nf) : null;
        aArray[4] = this.a(string2, LC.b("Tile Entity VBOs", new Object[0]), LC.b("Enable / Disable Tile Entity VBOs", new Object[0]), dF2.getTileEntityBatching(), null, () -> {
            if (!aKl.cKt && !db.getInstance().fr().is1_12AndUp()) {
                return Collections.singletonList(LC.b("Not supported on your GPU", new Object[0]));
            }
            return Collections.emptyList();
        });
        aArray[5] = this.a(string2, LC.b("Buffer Improvements", new Object[0]), LC.b("Enable / Disable Buffer Improvements", new Object[0]), dF2.getBufferImprovements(), (MutableBoolean mutableBoolean) -> {
            if (mutableBoolean.booleanValue()) {
                aJC.b(aJC.bDC());
            } else {
                aJC.b(aJE.cJW);
            }
            aJC.reload();
        });
        aArray[6] = this.a(string2, LC.b("MultiCore Optimization", new Object[0]), LC.b("Recommended for Low end systems", new Object[0]), dF2.getMultiCoreOptimization(), (MutableBoolean mutableBoolean) -> {
            dF2.getMultiCoreOptimization().setValue(mutableBoolean.getValue());
            if (e.cpU != null) {
                e.cpU.boT();
            }
        });
        aArray[7] = this.a(string2, LC.b("Limit Unfocused FPS", new Object[0]), LC.b("Limit FPS to a custom value when the game is out of focus/minimized, to prevent unnecessary CPU usage", new Object[0]), dF2.getLimitUnfocusedFPS(), (MutableBoolean mutableBoolean) -> {
            this.close();
            yM yM2 = db.getInstance().fI().k(wx.rb());
            if (yM2 != null) {
                yM2.aY(true);
                yM2.b(this.zH());
                yM2.g(this.zI());
                String string = this.BI.Eg().DU();
                if (string != null && !string.trim().isEmpty()) {
                    ((wx)yM2).BI.Eg().cf(string);
                    ((wx)yM2).bw(string);
                    ((wx)yM2).Rm = false;
                } else {
                    ((wx)yM2).b(wF.BETTER_FRAMES);
                }
            }
        });
        aArray[8] = dF2.getLimitUnfocusedFPS().isFalse() ? null : this.a(string2, LC.b("Unfocused FPS Limit", new Object[0]), LC.b("Unfocused FPS limit value", new Object[0]), new DecimalFormat("0"), 10.0f, 200.0f, 1.0f, dF2.getUnfocusedFPSLimitValue(), null);
        this.a(wF.BETTER_FRAMES, aArray);
        zV.a[] aArray2 = new zV.a[1];
        aArray2[0] = this.a(string2, LC.b("Entity FPS Boost", new Object[0]), LC.b("Renders Entities and Items faster", new Object[0]), dF2.getAdvancedFpsBoost(), cx2, Mx.Ok()::Nf);
        this.a(wF.BETTER_FRAMES, aArray2);
        if ((SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX) && db.getInstance().fr().is1_14AndUp()) {
            this.a(wF.BETTER_FRAMES, this.a(string2, LC.b("Disable Retina Display", new Object[0]), LC.b("Enable / Disable MacOS Retina Display Scaling{0}This option will increase performance, but reduce the visual quality of your game.{0}{0}Note: A game restart is required to apply this setting.", "\n"), dF2.getForceDisableRetina(), (MutableBoolean mutableBoolean) -> db.getInstance().fJ().a(new aHI().lM(LC.b("Restart Required", new Object[0])).lN(LC.b("A restart is required to apply this setting", new Object[0])).a(aHH.a.INFO).byS())));
        }
        String[] stringArray = new String[]{LC.b("Default", new Object[0]), LC.b("Half", new Object[0]), LC.b("Quarter", new Object[0]), LC.b("Eighth", new Object[0]), LC.b("Sixteenth", new Object[0])};
        this.a(wF.BETTER_FRAMES, this.a(string2, LC.b("Fast Entity Collision", new Object[0]), LC.b("Speeds up entity collision checks, useful for Singleplayer", new Object[0]), dF2.getOptimizedEntityMovement(), null), this.a(string2, LC.b("Async Lighting", new Object[0]), LC.b("Improves FPS of lighting", new Object[0]), dF2.getSmoothLightning(), null), this.a(string2, LC.b("GUI Pre Render [Experimental]", new Object[0]), LC.b("Improves static GUI rendering performance", "\n"), dF2.getGuiPreRender(), null), this.a(string2, LC.b("Entity Culling", new Object[0]), LC.b("Prevents non-visible entities from taking up performance", new Object[0]), dF2.getOcclusionCulling(), fArray, (T f2) -> {
            by.update();
            dF2.setOcclusionCulling((dF.f)((Object)f2));
        }, dF.f::toString), this.a(string2, LC.b("Texture Resolution", new Object[0]), LC.b("Adjust your texture pack resolution.", new Object[0]), stringArray[Mb.Nb().Na()], stringArray, (T string) -> {
            int n2 = 0;
            int n3 = 0;
            for (String string2 : stringArray) {
                if (string2.equals(string)) {
                    n2 = n3;
                    break;
                }
                ++n3;
            }
            dF2.getMinLod().setValue((double)n2);
            Mb.Nb().MZ();
        }, string -> string), this.a(string2, LC.b("Improved Lazy Chunk Loading", new Object[0]), LC.b("Improved Chunk loading, loads chunks smoother over multiple ticks", new Object[0]), dF2.getChunkLoadingSpeed(), bArray, (T b2) -> {
            azX azX2 = db.getInstance().fK();
            dF2.setChunkLoadingSpeed((dF.b)((Object)b2));
            azX2.k("ofLazyChunkLoading", b2 != dF.b.OFF);
            azX2.save();
        }, dF.b::toString));
        this.a(wF.BETTER_FRAMES, this.bx(string3), this.a(string3, LC.b("Minimal Portal Textures", new Object[0]), dF2.getDisablePortalTextures(), null), this.a(string3, LC.b("Hide Tall Grass", new Object[0]), dF2.getDisableTallGrass(), (MutableBoolean mutableBoolean) -> db.minecraft.Vg()), this.a(string3, LC.b("Hide Double Tall Grass", new Object[0]), dF2.getDisableDoubleTallGrass(), (MutableBoolean mutableBoolean) -> db.minecraft.Vg()), this.a(string3, LC.b("Hide Flowers", new Object[0]), dF2.getDisableFlowers(), (MutableBoolean mutableBoolean) -> db.minecraft.Vg()), this.a(string3, LC.b("Hide Double Tall Flowers", new Object[0]), dF2.getDisableDoubleTallFlowers(), (MutableBoolean mutableBoolean) -> db.minecraft.Vg()), this.a(string3, LC.b("Hide Fences", new Object[0]), dF2.getDisableFences(), (MutableBoolean mutableBoolean) -> db.minecraft.Vg()), this.a(string3, LC.b("Hide Fence Gates", new Object[0]), dF2.getDisableFenceGates(), (MutableBoolean mutableBoolean) -> db.minecraft.Vg()), this.a(string3, LC.b("Hide Skulls", new Object[0]), dF2.getDisableSkulls(), (MutableBoolean mutableBoolean) -> db.minecraft.Vg()), this.a(string3, LC.b("Hide Armor Stands", new Object[0]), LC.b("Hide armor stands and their armor/held items. Does not hide name tags.", new Object[0]), dF2.getHideArmorStands(), null), this.a(string3, LC.b("Hide Item Frames", new Object[0]), dF2.getHideItemFrames(), null), this.a(string3, LC.b("Hide Maps In Item Frames", new Object[0]), dF2.getDisableMapRendering(), null), this.a(string3, LC.b("Hide Stuck Arrows", new Object[0]), LC.b("Hide arrows stuck in players.", new Object[0]), dF2.getHideStuckArrows(), null), this.a(string3, LC.b("Hide Ground Arrows", new Object[0]), LC.b("Hide arrows stuck in the ground.", new Object[0]), dF2.getHideGroundArrows(), null), this.a(string3, LC.b("Hide Particle Lighting", new Object[0]), LC.b("Make particles unaffected by world lighting (always max brightness).", new Object[0]), dF2.getDisableParticleLighting(), null), this.a(string3, LC.b("Hide Lava Particles", new Object[0]), dF2.getDisableLavaParticles(), null), this.a(string3, LC.b("Hide Mob in Spawner", new Object[0]), dF2.getDisableMobInSpawner(), null), this.a(string3, LC.b("Hide Spawner Particles", new Object[0]), dF2.getDisableSpawnerParticles(), null));
        this.a(wF.BETTER_FRAMES, this.bx(string4), this.a(string3, LC.b("Player Render Distance", new Object[0]), new DecimalFormat("0.00"), 0.1f, 1.0f, 0.01f, dF2.getPlayerRenderDistanceMultiplier(), null), this.a(string3, LC.b("Passive Entity Render Distance", new Object[0]), new DecimalFormat("0.00"), 0.1f, 1.0f, 0.01f, dF2.getPassiveRenderDistanceMultiplier(), null), this.a(string3, LC.b("Hostile Entity Render Distance", new Object[0]), new DecimalFormat("0.00"), 0.1f, 1.0f, 0.01f, dF2.getHostileRenderDistanceMultiplier(), null), this.a(string3, LC.b("Misc. Entity Render Distance", new Object[0]), new DecimalFormat("0.00"), 0.1f, 1.0f, 0.01f, dF2.getMiscRenderDistanceMultiplier(), null));
        this.a(wF.BETTER_FRAMES, this.bx(string5), this.a(string5, LC.b("Check glError", new Object[0]), dF2.getCheckGlError(), null), this.a(string5, LC.b("Do memory debug", new Object[0]), dE2.hM(), null), this.a(string5, LC.b("Profiler", new Object[0]), LC.b("Start", new Object[0]), () -> db.getInstance().fI().d(new qk(LC.b("Badlion Profiler", new Object[0]), LC.b("This will run a 1 minute performance test during gameplay.{0}Please play the game as normal if experiencing issues.", "\n"), LC.b("Ok", new Object[0]), LC.b("Cancel", new Object[0]), bl2 -> {
            if (bl2.booleanValue()) {
                wx.xA();
            }
        }))));
    }

    private void c(dF dF2) {
        String string = LC.b("Test", new Object[0]);
        az az2 = dF2.getChunkBuildOptimization18();
        if (!db.getInstance().fr().is1_8()) {
            az2.a(false, LC.b("Only for 1.8", new Object[0]));
        }
        if (!db.getInstance().fr().is1_8() || !db.iW.aeF()) {
            dF2.getAMDFSR().a(false, LC.b("Only for 1.8 for testing and OpenGL 4.3", new Object[0]));
        }
        if (db.getInstance().fr() != aBS.v1_19_3 || !db.getInstance().ft()) {
            dF2.getDisableFrustumOptimisations().a(false, LC.b("Only for 1.19.3 OF", new Object[0]));
        }
        this.a(wF.BETTER_FRAMES, this.bx(string), this.a(string, LC.b("Enable AMD FSR 1.0", new Object[0]), LC.b("Enable / Disable AMD FSR 1.0", new Object[0]), dF2.getAMDFSR(), null), this.a(string, LC.b("AMD FSR Resolution {0}", "%"), LC.b("{0} of resolution to render at", "%"), new DecimalFormat("#.#"), 0.1f, 0.8f, 0.1f, dF2.getAmdfsrRes(), (Iq<?> iq2, float f2) -> {
            if (!iq2.Gr() && db.getInstance().fY().lC != null) {
                int n2 = db.minecraft.UH();
                int n3 = db.minecraft.UI();
                db.getInstance().fY().lC.as((int)((float)n2 * f2), (int)((float)n3 * f2));
            }
        }), this.a(string, LC.b("Sign Text Optimization", new Object[0]), dF2.getSignTextOptimization(), null), this.a(string, LC.b("Chunk Build Optimization", new Object[0]), az2, null), db.getInstance().fr().ordinal() >= aBS.v1_21_9.ordinal() ? null : this.a(string, LC.b("Faster World Loading", new Object[0]), LC.b("Skips Chunk generation to load world faster", new Object[0]), dF2.getInstantWorldLoad(), null), this.a(string, LC.b("Disable Frustum Optimisations", new Object[0]), dF2.getDisableFrustumOptimisations(), null));
    }

    private void a(dE dE2, KV kV2, dM dM2, OG oG2, dQ dQ2, dV dV2) {
        String string = LC.b("Friends", new Object[0]);
        String string2 = LC.b("Chat", new Object[0]);
        String string3 = LC.b("Parties", new Object[0]);
        this.a(wF.FRIENDS, this.bx(string), this.a(string, LC.b("Show Current Server to Friends", new Object[0]), dM2.jc(), (MutableBoolean mutableBoolean) -> kV2.zc()), this.a(string, LC.b("Notify Friend Status Change", new Object[0]), LC.b("Show a notification when your friend goes online or offline", new Object[0]), dM2.jd(), null), this.a(string, LC.b("Notify Only Favorite Friends", new Object[0]), LC.b("When enabled & status change notifications are enabled it will only alert you for favorite friends", new Object[0]), dM2.je(), null), this.a(string, LC.b("Show last online to friends", new Object[0]), dM2.jf(), (MutableBoolean mutableBoolean) -> kV2.zc()), this.a(string, LC.b("Inform about offline friend requests", new Object[0]), LC.b("Shows a notification when you launch the game and you received friend requests while being offline", new Object[0]), dE2.hQ(), null), this.a(string, LC.b("Friends", new Object[0]), LC.b("Toggle Friends", new Object[0]), db.getInstance().getWrapper().getActiveModProfile().getFriendSettings().iZ()), this.a(string, LC.b("Allow Invites From", new Object[0]), kV2.LG(), aGd.values(), (T aGd2) -> {
            aGd aGd3 = kV2.LG();
            kV2.a((aGd)((Object)aGd2));
            if (aGd2 != aGd3) {
                kV2.zc();
            }
        }), this.a(string, LC.b("Status", new Object[0]), kV2.LD().bxo(), KV.aqI, (T aGe2) -> {
            aGe aGe3 = kV2.LD().bxo();
            kV2.b((aGe)((Object)aGe2));
            if (aGe3 != aGe2) {
                kV2.zc();
            }
        }));
        this.a(wF.FRIENDS, this.bx(string2), this.a(string, LC.b("Notify On New PM", new Object[0]), LC.b("Show a notification when a friend sends you a private message", new Object[0]), dE2.hO(), null), this.a(string, LC.b("Notify On New Public Message", new Object[0]), LC.b("Show a notification when someones sends a message in the public channels", new Object[0]), dE2.hP(), null), this.a(string, LC.b("BLC Chat", new Object[0]), LC.b("Open BLC Chat", new Object[0]), dE2.hu()));
        this.a(wF.FRIENDS, this.bx(string3), this.a(string3, LC.b("Party Join/Leave Notifications", new Object[0]), dQ2.jw(), (MutableBoolean mutableBoolean) -> dQ2.jw().setValue(mutableBoolean.booleanValue())), this.a(string3, LC.b("Party", new Object[0]), LC.b("Open Party Menu", new Object[0]), db.getInstance().getWrapper().getActiveModProfile().getLocalPartySettings().jv()), !oG2.Rs() ? null : this.a(string3, LC.b("Allow Party Invites From", new Object[0]), dV2.jz(), aHV.values(), (T aHV2) -> {
            if (!oG2.Rs() || aHV2 == dV2.jz()) {
                return;
            }
            aHV aHV3 = dV2.jz();
            dV2.a((aHV)((Object)aHV2));
            if (!oG2.Rx().Rm()) {
                dV2.a(aHV3);
            }
        }, aHV::getTranslation));
    }

    private void a(dF dF2, dE dE2, eb eb2) {
        String string = LC.b("Menus", new Object[0]);
        String string2 = LC.b("Notifications", new Object[0]);
        String string3 = LC.b("Animations", new Object[0]);
        this.a(wF.MENUS, this.bx(string));
        this.a(wF.MENUS, this.a(string, LC.b("In Game Mod Menu Position", new Object[0]), dE2.hl(), nd.getTypes(), (T nd2) -> {
            boolean bl2;
            dE2.a((nd)((Object)nd2));
            boolean bl3 = bl2 = db.minecraft.kA() == null;
            if (bl2 || nd2 == nd.SLIDEOUT_SQUARE) {
                db.getInstance().fI().o(oK.class);
            } else if (db.getInstance().fu().hz().isTrue() && asw.isOnSkyblock()) {
                db.getInstance().fI().a(oK.class, false);
            }
            if (!bl2) {
                this.close();
                yM yM2 = db.getInstance().fI().k(wx.rb());
                if (yM2 != null) {
                    ((wx)yM2).b(wF.MENUS);
                    yM2.b(this.zH());
                    yM2.g(this.zI());
                }
            }
        }, nd::getNiceName));
        this.a(wF.MENUS, db.eX() ? this.a(string, LC.b("Vanilla ESC Menu Layout", new Object[0]), dF2.getLiteShowVanillaEscapeMenu(), (MutableBoolean mutableBoolean) -> {
            Class<? extends yM> clazz = this.zI();
            if (hm.class.equals(clazz) || hL.class.equals(clazz)) {
                if (mutableBoolean.booleanValue()) {
                    this.g(hL.class);
                } else {
                    this.g(hm.class);
                }
            }
        }) : null, this.a(string, LC.b("Badlion Button Sounds", new Object[0]), dF2.getButtonSounds(), null), this.a(string, LC.b("Menu Background Blur", new Object[0]), LC.b("Will reduce FPS when menus are open.", new Object[0]), dF2.getBackgroundBlur(), null), !db.getInstance().fr().is1_19_4AndUp() ? null : this.a(string, LC.b("Old Single Player world Menu", new Object[0]), LC.b("Show old singleplayer world creation menu (1.19.4+ only)", new Object[0]), dF2.getOldSingleplayerMenu(), null));
        if (!db.eX()) {
            this.a(wF.MENUS, this.a(string, LC.b("Show Favorite Button For Mod Menu", new Object[0]), dF2.getShowModFavoriteButtons(), null));
        }
        zV.a[] aArray = new zV.a[16];
        aArray[0] = this.a(string, LC.b("BLC Menu's", new Object[0]), LC.b("Mod Menu Keybind", new Object[0]), eb2.jv());
        aArray[1] = this.a(string, LC.b("BLC Menu's", new Object[0]), LC.b("Global Search Keybind", new Object[0]), dE2.ht());
        aArray[2] = this.a(string, LC.b("UI Scale", new Object[0]), dE2.hy(), Kb.values(), (T kb2) -> {
            dE2.a((Kb)((Object)kb2));
            this.close();
            yM yM2 = db.getInstance().fI().k(wx.rb());
            if (yM2 != null) {
                ((wx)yM2).b(wF.MENUS);
                yM2.b(this.zH());
                yM2.g(this.zI());
            }
        }, Kb::getName);
        aArray[3] = this.a(string, LC.b("Show Skyblock Infobar Menu", new Object[0]), LC.b("Displays Infobar When Skyblock Menu Is Open", new Object[0]), dE2.hz(), (MutableBoolean mutableBoolean) -> {
            Nt.aAN.dn(mutableBoolean.booleanValue());
            if (mutableBoolean.isFalse()) {
                db.getInstance().fI().o(oK.class);
            }
        });
        aArray[4] = this.a(string, LC.b("Enhanced Mod Sorting", new Object[0]), LC.b("Enhances mod overview by showing enabled mods first", new Object[0]), dF2.getEnhancedModSorting(), null);
        aArray[5] = this.a(string, LC.b("Menu Font", new Object[0]), dF2.getDefaultFont(), new MT[]{MT.ROBOTO_REGULAR, MT.OPEN_SANS_SEMIBOLD, MT.OPEN_SANS_REGULAR}, dF2::setDefaultFont, mT2 -> {
            switch (mT2) {
                default: {
                    return "BLC 4.0";
                }
                case OPEN_SANS_SEMIBOLD: {
                    return "BLC 3.0";
                }
                case OPEN_SANS_REGULAR: 
            }
            return "BLC 2.0";
        });
        aArray[6] = this.bx(string2);
        aArray[7] = this.a(string2, LC.b("Outline On Notifications", new Object[0]), dE2.hH(), null);
        aArray[8] = this.a(string2, LC.b("Rounded Corners On Notifications", new Object[0]), dE2.hG(), null);
        aArray[9] = this.a(string2, LC.b("Allow Notifications From Servers", new Object[0]), dE2.hJ(), null);
        aArray[10] = this.a(string2, LC.b("Show Example Notification", new Object[0]), LC.b("Show", new Object[0]), () -> db.getInstance().fJ().a(new aHI().lM(LC.b("Example Notification", new Object[0])).lN(LC.b("This is an example notification", new Object[0])).a(aHH.a.INFO).byS()));
        aArray[11] = this.a(string2, LC.b("Notification Position", new Object[0]), dE2.hF(), new dS[]{dS.TOP_LEFT, dS.TOP_RIGHT, dS.BOTTOM_LEFT, dS.BOTTOM_RIGHT}, dE2::a);
        aArray[12] = this.a(string2, LC.b("Notification Slide Speed", new Object[0]), new DecimalFormat("0"), 0.0f, 1000.0f, 1.0f, dE2.hI(), null);
        aArray[13] = this.bx(string3);
        aArray[14] = this.a(string2, LC.b("Menu Animations", new Object[0]), LC.b("Enable / Disable menu animations.", new Object[0]), dE2.hK(), null);
        aArray[15] = this.a(string2, LC.b("Menu Animation Speed", new Object[0]), new DecimalFormat("0.0"), 0.2f, 2.0f, 0.1f, dE2.hL(), null);
        this.a(wF.MENUS, aArray);
    }

    private void d(dF dF2) {
        String string = wF.COSMETICS.getName();
        this.a(wF.COSMETICS, this.bx(string), this.a(string, LC.b("Sprays", new Object[0]), LC.b("Turn on/off sprays.", new Object[0]), new MutableBoolean(!dF2.getDisableSprays().booleanValue()), (MutableBoolean mutableBoolean) -> dF2.getDisableSprays().setValue(!mutableBoolean.booleanValue())), this.a(string, LC.b("Spray Sound", new Object[0]), LC.b("Turn on/off the sound sprays make.", new Object[0]), dF2.getSpraySound(), null), this.a(string, LC.b("Cloaks", new Object[0]), LC.b("Turn on/off cloak cosmetics.", new Object[0]), dF2.getShowCloaks(), (MutableBoolean mutableBoolean) -> {
            azX azX2 = db.getInstance().fK();
            azX2.k("ofShowCapes", mutableBoolean.getValue());
        }), this.a(string, LC.b("Elytras", new Object[0]), LC.b("Turn on/off elytra cosmetics.", new Object[0]), dF2.getShowElytras(), null), this.a(string, LC.b("Cosmetic Particles", new Object[0]), LC.b("Turn on/off cosmetic particles.", new Object[0]), dF2.getShowCloakParticles(), null), this.a(string, LC.b("Cosmetic Particles in First Person", new Object[0]), LC.b("Displays your own particles spawning in first person", new Object[0]), dF2.getShowOwnParticlesFP(), null), this.a(string, LC.b("Cosmetic Effects", new Object[0]), LC.b("Turn on/off cosmetic effects. Not compatible with fast render and shaders.", new Object[0]), dF2.getShowCosmeticEffects(), null), this.a(string, LC.b("Wings", new Object[0]), LC.b("Turn on/off wing cosmetics.", new Object[0]), dF2.getShowWings(), null), this.a(string, LC.b("Shields", new Object[0]), LC.b("Turn on/off shield cosmetics.", new Object[0]), dF2.getShowShield(), null), this.a(string, LC.b("Hats", new Object[0]), LC.b("Turn on/off hats cosmetics.", new Object[0]), dF2.getShowHats(), null), this.a(string, LC.b("Companions", new Object[0]), LC.b("Turn on/off companions.", new Object[0]), dF2.getShowPets(), null), this.a(string, LC.b("Boots", new Object[0]), LC.b("Turn on/off boots.", new Object[0]), dF2.getShowBoots(), null), this.a(string, LC.b("HD Skins", new Object[0]), LC.b("Turn on/off HD skins.", new Object[0]), dF2.getShowHighDefSkins(), null), this.a(string, LC.b("Item Cosmetics", new Object[0]), LC.b("Turn on/off in-game item cosmetics.", new Object[0]), dF2.getShowItemCosmetics(), null), this.a(string, LC.b("GUI Item Cosmetics", new Object[0]), LC.b("Turn on/off item cosmetics in your inventory.", new Object[0]), dF2.getGuiItemCosmetics(), null), this.a(string, LC.b("Head Cosmetics With Helmet", new Object[0]), LC.b("Turn on/off head cosmetics when players are wearing helmets.", new Object[0]), dF2.getHeadCosmeticsWithHelmet(), null), this.a(string, LC.b("Item Cosmetics First-Person Scale", new Object[0]), new DecimalFormat("0.00"), 0.5f, 1.0f, 0.01f, dF2.getItemCosmeticsScale(), null), this.a(string, LC.b("Wings Scale", new Object[0]), new DecimalFormat("0.00"), 1.0f, 5.0f, 0.05f, dF2.getWingsScaling(), null));
    }

    private void e(dF dF2) {
        String string = wF.EMOTES.getName();
        zV.a[] aArray = new zV.a[10];
        aArray[0] = this.bx(string);
        aArray[1] = this.a(string, LC.b("Emotes", new Object[0]), LC.b("Turn on/off emote cosmetics.", new Object[0]), db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().getEnabled(), null);
        aArray[2] = this.a(string, LC.b("Hide cosmetics in emotes", new Object[0]), LC.b("Hide/show cosmetics from any player while they perform emotes.", new Object[0]), dF2.getHideCosmeticsInEmotes(), null);
        aArray[3] = this.a(string, LC.b("Hide held items in emotes", new Object[0]), LC.b("Hide/show held items from any player while they perform emotes.", new Object[0]), dF2.getHideHeldItemsInEmotes(), null);
        aArray[4] = this.a(string, LC.b("Hide name tags in emotes", new Object[0]), LC.b("Hide/show name tags from any player while they perform emotes.", new Object[0]), dF2.getHideNameTagsInEmotes(), null);
        aArray[5] = this.a(string, LC.b("Hide armor in emotes", new Object[0]), LC.b("Hide/show armor from any player while they perform emotes.", new Object[0]), dF2.getHideArmorInEmotes(), null);
        aArray[6] = this.a(string, LC.b("Make all emotes infinite", new Object[0]), LC.b("Makes all emotes infinite.", new Object[0]), dF2.getAllEmotesInfinite(), null);
        aArray[7] = this.a(string, LC.b("Enable running in emotes", new Object[0]), LC.b("Turn on/off if you want to be able to run during emotes.", new Object[0]), dF2.getAllowRunningInEmotes(), null);
        aArray[8] = this.a(string, LC.b("See other players emotes while running", new Object[0]), LC.b("Turn on/off if you want to see other players emotes if they are running around.", new Object[0]), dF2.getSeeOthersRunningEmotes(), null);
        aArray[9] = this.a(string, LC.b("Default Emote Perspective", new Object[0]), LC.b("Set the default perspective for when you start playing an emote", new Object[0]), dF2.getEmotePerspective(), new dF.d[]{dF.d.SECOND_PERSON, dF.d.THIRD_PERSON}, dF2::setEmotePerspective, dF.d::getName);
        this.a(wF.EMOTES, aArray);
    }

    private void xz() {
        ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
        String string = LC.b("Controls", new Object[0]);
        TreeMap<String, ArrayList<gn>> treeMap = new TreeMap<String, ArrayList<gn>>(String::compareTo);
        for (gn object : db.jI.me()) {
            if (!object.mt()) continue;
            String string2 = object.mq();
            ArrayList<gn> arrayList2 = (ArrayList<gn>)treeMap.get(string2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<gn>();
                treeMap.put(string2, arrayList2);
            }
            arrayList2.add(object);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            arrayList.add(this.bx((String)entry.getKey()));
            for (ArrayList<gn> arrayList2 : (ArrayList)entry.getValue()) {
                zV.a a2 = this.a(string, ((gn)((Object)arrayList2)).mq(), ((gn)((Object)arrayList2)).getName(), ((gn)((Object)arrayList2)).mr());
                arrayList.add(a2);
            }
        }
        this.a(wF.CONTROLS, arrayList);
    }

    public List<zV.a> c(wF wF2) {
        return this.QV.get(wF2) == null ? new ArrayList<zV.a>() : this.QV.get(wF2);
    }

    protected zV.a a(String string, String string2, String string3, gm gm2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(string3).bT(this.ED + "-mod-option-label"), new AC(this.ED + "-mod-option-reset", gP.vL).f(() -> {
            qk qk2 = new qk(LC.b("Reset keybind", new Object[0]), LC.b("Are you sure you want to reset the keybind for \"{0}.\"", string3), LC.b("Confirm", new Object[0]), LC.b("Cancel", new Object[0]), qk.a.CONFIRM, bl2 -> {
                if (bl2.booleanValue()) {
                    gm2.reset();
                }
            });
            db.getInstance().fI().a((yM)qk2, true);
        }), new Fe(gm2, string2).c("mod-option-keybind", this.ED + "-mod-option-keybind")});
        return new zV.a(string3, (zu<?>)t2, string);
    }

    protected zV.a a(String string, String string2, DecimalFormat decimalFormat, float f2, float f3, float f4, MutableDouble mutableDouble, Iq.a a2) {
        return this.a(string, string2, null, decimalFormat, f2, f3, f4, mutableDouble, a2);
    }

    protected zV.a a(String string, String string2, String string3, DecimalFormat decimalFormat, float f3, float f4, float f5, MutableDouble mutableDouble, Iq.a a2) {
        zu[] zuArray = new zu[3];
        zuArray[0] = new Ah(string2).bT(this.ED + "-mod-option-label");
        Ah ah2 = (Ah)new Ah(decimalFormat.format(mutableDouble.doubleValue())).bT(this.ED + "-mod-option-slider-value");
        zuArray[1] = ah2;
        zuArray[2] = ((Iw)((Iw)((Iw)new Iw((iq2, f2) -> {
            mutableDouble.setValue((double)f2);
            if (a2 != null) {
                a2.slide(iq2, f2);
            }
            ah2.ca(decimalFormat.format(mutableDouble));
        }).D(f3, f4)).aN(mutableDouble.floatValue())).aM(f5)).bT(this.ED + "-mod-option-slider");
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(zuArray);
        if (string3 != null) {
            this.a((zu<?>)t2, string3);
        }
        return new zV.a(string2, (zu<?>)t2, string).bY("");
    }

    protected <T> zV.a a(String string, String string2, T t2, T[] TArray, cx<T> cx2) {
        return this.a(string, string2, t2, TArray, cx2, Object::toString);
    }

    protected <T> zV.a a(String string, String string2, T t2, T[] TArray, cx<T> cx2, Function<T, String> function) {
        return this.a(string, string2, null, t2, TArray, cx2, function);
    }

    protected <T> zV.a a(String string, String string2, String string3, T t2, T[] TArray, cx<T> cx2, Function<T, String> function) {
        Object t3 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(string2).bT(this.ED + "-mod-option-label"), new Dz<T>(t2, TArray, cx2, function).bT(this.ED + "-mod-option-dropdown")});
        if (string3 != null) {
            this.a((zu<?>)t3, string3);
        }
        return new zV.a(string2, (zu<?>)t3, string);
    }

    protected zV.a a(String string, String string2, MutableBoolean mutableBoolean, cx<MutableBoolean> cx2) {
        return this.a(string, string2, null, mutableBoolean, cx2);
    }

    protected zV.a a(String string, String string2, String string3, MutableBoolean mutableBoolean, cx<MutableBoolean> cx2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(LC.b(string2, new Object[0])).bT(this.ED + "-mod-option-label"), new Aw(mutableBoolean, cx2).bT(this.ED + "-mod-option-toggle")});
        if (mutableBoolean instanceof az && ((az)mutableBoolean).bBu() && ((az)mutableBoolean).getForceReason() != null) {
            this.a((zu<?>)t2, ((az)mutableBoolean).getForceReason());
        } else if (string3 != null) {
            this.a((zu<?>)t2, string3);
        }
        return new zV.a(string2, (zu<?>)t2, string).bY("");
    }

    protected zV.a a(String string, String string2, String string3, MutableBoolean mutableBoolean, cx<MutableBoolean> cx2, co<List<String>> co2) {
        List<String> list;
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(LC.b(string2, new Object[0])).bT(this.ED + "-mod-option-label"), new Aw(mutableBoolean, cx2).bT(this.ED + "-mod-option-toggle")});
        boolean bl2 = false;
        if (mutableBoolean instanceof az && ((az)mutableBoolean).bBu() && ((az)mutableBoolean).getForceReason() != null) {
            this.a((zu<?>)t2, ((az)mutableBoolean).getForceReason());
            bl2 = true;
        } else if (string3 != null) {
            this.a((zu<?>)t2, string3);
        }
        if (!bl2 && (list = co2.get()) != null && !list.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(LC.b("Conflicts", new Object[0]));
            stringBuilder.append(":\n");
            for (String string4 : list) {
                stringBuilder.append(string4);
                stringBuilder.append("\n");
            }
            ((zu)t2).a(1, (zu<?>)new Er(this.ED, gP.uT.nz(), stringBuilder.toString(), new aCN(W.E(1.0f, 0.8627f, 0.3765f, 0.1412f))).bT("mod-option-error-icon"));
        }
        return new zV.a(string2, (zu<?>)t2, string).bY("");
    }

    protected zV.a a(String string, String string2, String string3, At.a a2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(LC.b(string2, new Object[0])).bT(this.ED + "-mod-option-label"), new AO(this.ED + "-mod-option", string3).f(a2)});
        return new zV.a(string2, (zu<?>)t2, string).bY("");
    }

    protected zV.a bx(String string) {
        Ab ab2 = (Ab)((Ab)new Ab().bT(this.ED + "-category-container")).d(new zu[]{new Ah(string).bT(this.ED + "-category-container-text")});
        return new zV.a("", ab2, string, true);
    }

    protected void a(zu<?> zu2, String string) {
        zu2.y((zu<?>)new II(string, "mod-options").a(IJ.a.LEFT));
    }

    public static void xA() {
        db.getInstance().fJ().a(new aHI().lM("Badlion Profiler").lN(LC.b("Started profiler", new Object[0])).a(aHH.a.INFO).byS());
        CompletableFuture<Boolean> completableFuture = db.getInstance().fX().a(20L, 60000L, TimeUnit.MILLISECONDS);
        completableFuture.thenAccept(bl2 -> db.getInstance().fJ().a(new aHI().lM("Badlion Profiler").lN(bl2 != false ? LC.b("Profiler Test Complete", new Object[0]) : LC.b("Profiler Test Failed", new Object[0])).a(bl2 != false ? aHH.a.SUCCESS : aHH.a.ERROR).byS()));
    }

    public static Class<? extends wx> rb() {
        if (db.minecraft.kA() != null) {
            nd nd2 = db.getInstance().fu().hl();
            if (ais.aDz()) {
                return oX.class;
            }
            if (nd2 != null) {
                return nd2 == nd.CENTER ? nr.class : wG.class;
            }
        }
        return nr.class;
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Settings").Qr());
    }
}

