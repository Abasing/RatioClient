/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.collect.Sets;
import java.awt.Rectangle;
import java.util.EnumSet;
import java.util.Set;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Xw;
import net.badlion.a.Ys;
import net.badlion.a.aBS;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajY;
import net.badlion.a.akh;
import net.badlion.a.amc;
import net.badlion.a.asA;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fq;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.ck;

public class n
extends aiP {
    private static final Set<asw> bkO = EnumSet.of(asw.DEEP_CAVERNS, new asw[]{asw.GUNPOWDER_MINES, asw.LAPIS_QUARRY, asw.PIGMAN_DEN, asw.SLIMEHILL, asw.DIAMOND_RESERVE, asw.OBSIDIAN_SANCTUARY});
    private static final Set<asw> bkP = EnumSet.of(asw.BIRCH_PARK, new asw[]{asw.SPRUCE_WOODS, asw.SAVANNA_WOODLAND, asw.DARK_THICKET, asw.JUNGLE_ISLAND, asw.MELODYS_PLATEAU});
    private static final Set<String> bkQ = Sets.newHashSet((Object[])new String[]{"MITHRIL_DRILL_1", "MITHRIL_DRILL_2", "TITANIUM_DRILL_1", "TITANIUM_DRILL_2", "TITANIUM_DRILL_3", "TITANIUM_DRILL_4", "DIVAN_DRILL", "GEMSTONE_DRILL_1", "GEMSTONE_DRILL_2", "GEMSTONE_DRILL_3", "GEMSTONE_DRILL_4", "GEMSTONE_GAUNTLET"});
    private static final Rectangle bkR = new Rectangle(-33, -33, 80, 80);
    private long bkS = -1L;
    private long bkT;
    private long bkU;
    private long bkV;
    private boolean bkW;
    private boolean bkX;
    private long bkY;
    private double bkZ;
    private long bla;

    public boolean aEU() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        Xw xw2 = db.minecraft.UU();
        if (xw2 != null && xw2.ajV() != null) {
            if (ais2.showAutomatonParts.isTrue()) {
                ais2.aDd().i(xw2.ajW());
            }
            if (aiP.getSkyblockAddons().aCK().S(xw2.ajV())) {
                return true;
            }
        }
        return false;
    }

    public boolean ac(int n2, int n3, int n4) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!asw.isOnSkyblock() || !ais2.isEnabled()) {
            return false;
        }
        Vg vg2 = db.minecraft.UP().YD();
        Xk xk2 = db.minecraft.Vr().T(n2, n3, n4);
        XX xX2 = db.minecraft.kA().k(xk2);
        XW xW2 = xX2.alW();
        ais.bio.B(xk2);
        ais2.aDp().d(xX2, xk2);
        ais.biv.d(xW2);
        ais2.farmingTracker.d(xW2);
        if (!vg2.isEmpty()) {
            if (ais2.avoidBreakingStems.isTrue() && xW2.akl()) {
                long l2 = System.currentTimeMillis();
                if (ais2.disableSBAMiningMessages.isFalse() && l2 - this.bkT > 20000L) {
                    this.bkT = l2;
                    Xl xl2 = ab.a(LC.b("SkyblockAddons has stopped you from breaking this stem. Use your bare hand if you'd like to actually break it.", new Object[0]), WY.RED);
                    db.minecraft.UP().f(xl2);
                }
                return true;
            }
            if (ais2.onlyMineOresDeepCavern.isTrue() && this.H(vg2) && !xW2.akn() && bkO.contains((Object)asw.getCurrentLocation())) {
                long l3 = System.currentTimeMillis();
                if (ais2.disableSBAMiningMessages.isFalse() && l3 - this.bkU > 60000L) {
                    this.bkU = l3;
                    Xl xl3 = ab.a(LC.b("A SkyblockAddons feature has stopped you from mining this block here.", new Object[0]), WY.RED);
                    db.minecraft.UP().f(xl3);
                }
                return true;
            }
            if (ais2.onlyMineValuablesNether.isTrue() && this.H(vg2) && !xW2.ako() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInNether()) {
                long l4 = System.currentTimeMillis();
                if (ais2.disableSBAMiningMessages.isFalse() && l4 - this.bkU > 60000L) {
                    this.bkU = l4;
                }
                return true;
            }
            if (ais2.onlyBreakLogsPark.isTrue() && bkP.contains((Object)asw.getCurrentLocation()) && vg2.kC().aai() && !xW2.akp()) {
                long l5 = System.currentTimeMillis();
                if (ais2.disableSBAMiningMessages.isFalse() && l5 - this.bkU > 60000L) {
                    this.bkU = l5;
                    Xl xl4 = ab.a(LC.b("A SkyblockAddons feature has stopped you from breaking this block here.", new Object[0]), WY.RED);
                    db.minecraft.UP().f(xl4);
                }
                return true;
            }
            if (ais2.jungleAxeCooldown.isTrue() && vg2.kC().aai()) {
                String string = asp.ad(vg2);
                akh akh2 = null;
                if ("JUNGLE_AXE".equals(string) || "TREECAPITATOR_AXE".equals(string)) {
                    akh2 = ais.bho.gG(vg2.getDisplayName());
                }
                if (akh2 != null && xW2.akp() && akh2.aIk() + (long)akh2.aIi() > System.currentTimeMillis()) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean H(Vg vg2) {
        if (vg2.kC().aah()) {
            return true;
        }
        String string = asA.ad(vg2);
        return string != null && bkQ.contains(string);
    }

    public boolean aEV() {
        return this.t(null);
    }

    public boolean t(Xk xk2) {
        Object object;
        if (!asw.isOnSkyblock()) {
            return false;
        }
        aiP.getSkyblockAddons().smoothAote.aOC();
        ais.bio.B(xk2);
        Vg vg2 = db.minecraft.UP().YD();
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.isEnabled()) {
            Set<ajY> set;
            amc.x(xk2);
            ais2.waterRoomSolver.G(xk2);
            if (xk2 != null && !vg2.isEmpty() && vg2.kC().isBlock() && asw.getCurrentLocation() == asw.ISLAND && !bkR.contains(xk2.getX(), xk2.getZ()) && (object = ais.bhA.getProfileName()) != null && (set = ais2.profileEnabledChallenges.get(object)) != null && set.contains((Object)ajY.SMALL_ISLAND)) {
                Xl xl2 = ab.a(LC.b("You cannot build here because of your currently enabled SkyblockAddons challenges!", new Object[0]), WY.RED);
                db.minecraft.UP().f(xl2);
                return true;
            }
        }
        if (((Ys)(object = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons())).isEnabled()) {
            if (asw.isInDungeon()) {
                if (((ais)object).enableBoulderSolver.getValue().booleanValue()) {
                    ((ais)object).aCx().C(xk2);
                }
                if (((ais)object).enableTerminalSolver.getValue().booleanValue()) {
                    ((ais)object).aCK().C(xk2);
                }
                if (((ais)object).dungeonSecretDisplay.getValue().booleanValue()) {
                    ((ais)object).aCL().C(xk2);
                }
            }
            if (((ais)object).disableEmberRod.isTrue() && asw.getCurrentLocation() == asw.ISLAND && !vg2.isEmpty() && vg2.kC().aag() && vg2.aaR()) {
                return true;
            }
            if (!vg2.isEmpty() && vg2.kC().aac()) {
                if (!db.getInstance().fr().is1_8() && ((ais)object).fishingSoundIndicator.isTrue()) {
                    this.bkX = false;
                    this.bkY = Long.MAX_VALUE;
                    this.bkZ = 0.0;
                }
                if (((ais)object).showItemCooldowns.isTrue() && db.minecraft.UP().Zd() != null) {
                    ais.bho.B(db.minecraft.UP().YD());
                }
            }
        }
        return false;
    }

    public void n(boolean bl2, boolean bl3) {
        if (bl2 && this.bkW) {
            this.bkV = System.currentTimeMillis();
            this.bkW = false;
            return;
        }
        if (!bl2) {
            this.bkW = bl3;
        }
    }

    public boolean aEW() {
        if (!asw.isOnSkyblock()) {
            return true;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return !ais2.isEnabled() || !ais2.dontResetCursorInventory.isTrue() || System.currentTimeMillis() - this.bkV > 300L;
    }

    @aiG
    private void b(fq fq2) {
        UI uI2;
        UP uP2 = db.minecraft.UP();
        if (uP2 != null && (uI2 = uP2.Zd()) != null) {
            Vg vg2 = uP2.YD();
            if (!db.getInstance().fr().is1_8() && !vg2.isEmpty() && vg2.kC().aac() && aiP.getSkyblockAddons().fishingSoundIndicator.isTrue()) {
                boolean bl2;
                long l2 = System.currentTimeMillis();
                if (db.getInstance().fr().is1_14AndUp()) {
                    int n2 = (int)Math.round(uI2.lO());
                    int n3 = (int)Math.round(uI2.lP());
                    int n4 = (int)Math.round(uI2.lQ());
                    XX xX2 = db.minecraft.kA().k(db.minecraft.Vr().T(n2, n3, n4));
                    XX xX3 = db.minecraft.kA().k(db.minecraft.Vr().T(n2, n3 - 1, n4));
                    bl2 = xX2.alW().akr() || xX3.alW().akr() || ais.bhK.aOl();
                } else {
                    boolean bl3 = bl2 = uI2.Xg() || ais.bhK.aOl();
                }
                if (bl2 && !this.bkX) {
                    this.bkY = l2;
                }
                this.bkX = bl2;
                if (bl2 && Math.abs(uI2.Xh()) < 0.01 && Math.abs(uI2.Xj()) < 0.01 && l2 - this.bla > 1000L && l2 - this.bkY > 1500L) {
                    double d2 = uI2.lP() - this.bkZ;
                    this.bkZ = uI2.lP();
                    if (d2 < -0.04) {
                        this.bla = l2;
                        if (db.getInstance().fr().equals((Object)aBS.v1_8)) {
                            uP2.b("random.successful_hit", 1.0f, 0.8f);
                        } else {
                            db.minecraft.a(ck.XP_ORB, 0.8f);
                        }
                    }
                }
            }
        }
    }

    public void a(Xk xk2, XW xW2) {
        if (asw.isOnSkyblock()) {
            String string;
            amc.a(xk2, xW2);
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            ais2.farmingTracker.f(xW2);
            ais.biv.e(xW2);
            Vg vg2 = db.minecraft.UP().YD();
            if (ais2.isEnabled() && ais2.jungleAxeCooldown.isTrue() && !vg2.isEmpty() && vg2.aaG() && xW2.akp() && ("JUNGLE_AXE".equals(string = asp.ad(vg2)) || "TREECAPITATOR_AXE".equals(string))) {
                ais.bho.B(vg2);
            }
        }
    }
}

