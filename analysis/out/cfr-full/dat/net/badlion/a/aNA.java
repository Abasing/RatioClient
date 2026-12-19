/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UV;
import net.badlion.a.UW;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xk;
import net.badlion.a.YN;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aiG;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.alo;
import net.badlion.a.anb;
import net.badlion.a.anc;
import net.badlion.a.asA;
import net.badlion.a.asH;
import net.badlion.a.asI;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fR;
import net.badlion.a.fT;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class ana
extends aiP {
    public static int bAq = 0;
    private final transient Map<Xk, anc> bAr = new HashMap<Xk, anc>();
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(false);
    @aBP
    @aiM
    public MutableBoolean clientSideSound = new MutableBoolean(true);
    @aBP
    @aiM
    public MutableBoolean customSound = new MutableBoolean(false);
    @aBP
    @aiM
    public MutableFloat customSoundVolume = new MutableFloat(1.0f);
    @aBP
    @aiM
    public String customSoundSound = "none.random.orb";
    @aBP
    @aiM
    private MutableBoolean removeExpSound = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean clientSideBreakAnim = new MutableBoolean(true);
    @aBP
    @aiM
    public MutableFloat miningDelay = new MutableFloat(0.0f);
    private transient long bAs = 0L;

    public ana() {
        super(aiO.MINING);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (asH asH2 : asI.bbn()) {
            hashMap.put(asH2.bbk(), asH2.bbk().replaceFirst("^none\\.", ""));
        }
        YN[] yNArray = new YN[2];
        yNArray[0] = new Ze<String>(LC.b("Custom Sound", new Object[0]), this.customSoundSound, hashMap.keySet().toArray(new String[0]), string -> {
            this.customSoundSound = string;
        }, hashMap::get);
        yNArray[1] = new Zl(LC.b("Custom Sound Volume", new Object[0]), this.customSoundVolume, 0.0f, 1.0f, 0.1f);
        return new alo((YN)new Zh(LC.b("Client Side Mining Prediction", new Object[0]), this.enabled, mutableBoolean -> runnable.run()), this.aDV(), runnable).b(this.enabled.isTrue(), new Zh(LC.b("Client Side Block Break Sound", new Object[0]), this.clientSideSound, mutableBoolean -> runnable.run())).b(this.enabled.isTrue() && this.clientSideSound.isTrue(), new Zh(LC.b("Custom Sound", new Object[0]), this.customSound, mutableBoolean -> runnable.run())).b(this.enabled.isTrue() && this.clientSideSound.isTrue() && this.customSound.isTrue(), yNArray).b(this.enabled.isTrue() && this.clientSideSound.isTrue(), new Zh(LC.b("Remove Exp Gain Sound", new Object[0]), this.removeExpSound)).b(this.enabled.isTrue(), new Zh(LC.b("Client Side Block Break Animation", new Object[0]), this.clientSideBreakAnim), new Zl(LC.b("Mining Delay (Ticks) (Incase Of Server Lag Spikes)", new Object[0]), this.miningDelay, 0.0f, 10.0f, 1.0f));
    }

    @aiG
    private void e(fT fT2) {
        this.aPm();
        ArrayList<Xk> arrayList = new ArrayList<Xk>();
        for (anc anc2 : this.bAr.values()) {
            if (!anc2.aPr()) continue;
            arrayList.add(anc2.ZB());
        }
        arrayList.forEach(this.bAr::remove);
    }

    @aiG
    private void c(fR fR2) {
        if (this.clientSideSound.isFalse()) {
            return;
        }
        Xk xk2 = db.minecraft.Vr().T((int)(fR2.lO() - 0.5), (int)(fR2.lP() - 0.5), (int)(fR2.lQ() - 0.5));
        Xk xk3 = db.minecraft.Vr().T((int)(fR2.lO() - 0.5), (int)(fR2.lP() - 1.5), (int)(fR2.lQ() - 0.5));
        anc anc2 = this.bAr.get(xk2);
        anc anc3 = this.bAr.get(xk3);
        if (anc2 != null && anc2.aPv() || anc3 != null && anc3.aPv()) {
            fR2.setCancelled(true);
        } else if (this.removeExpSound.isTrue() && (fR2.lN().equals("random.orb") || fR2.lN().equals("entity.experience_orb.pickup")) && this.bAr.values().stream().anyMatch(anc::aPv)) {
            fR2.setCancelled(true);
        }
    }

    private void aPm() {
        ais.bhA.iA("Stats").flatMap(apl2 -> apl2.iF("Mining Speed")).ifPresent(string -> {
            try {
                bAq = Integer.parseInt(string.substring(1));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        });
    }

    public void a(int n2, Xk xk2, int n3) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null || uP2.Wy() != n2 || !this.fF(false)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (l2 > this.bAs + 30000L && !ais.bhA.iA("Stats").flatMap(apl2 -> apl2.iF("Mining Speed")).isPresent()) {
            this.bAs = l2;
            uP2.f(ab.mr((Object)((Object)WY.AQUA) + LC.b("[BLC]{0} To use the client side mining feature please enable the stats tablist widget & show mining speed in tablist. {1}[CLICK HERE]{2} to open the settings!", new Object[]{WY.RED, WY.YELLOW, WY.RED})).b(UW.a.SHOW_TEXT, ab.mr((Object)((Object)WY.YELLOW) + LC.b("Click to open tablist settings!", new Object[0]))).b(UV.a.RUN_COMMAND, "/tab"));
            return;
        }
        this.bAr.computeIfAbsent(xk2, anc::new).aPq();
    }

    public Collection<anb> s(Collection<anb> collection) {
        if (!this.fF(true)) {
            return collection;
        }
        HashMap<Xk, anb> hashMap = new HashMap<Xk, anb>();
        for (anb object : collection) {
            hashMap.put(object.kB(), object);
        }
        for (anc anc2 : this.bAr.values()) {
            if (!anc2.aPu()) {
                if (!anc2.aPs()) continue;
                hashMap.remove(anc2.ZB());
                continue;
            }
            anb anb2 = (anb)hashMap.remove(anc2.ZB());
            int n2 = anc2.fT(anb2 == null ? Integer.MIN_VALUE : anb2.aPo());
            hashMap.put(anc2.ZB(), new anb(anc2.ZB(), n2));
        }
        return hashMap.values();
    }

    private boolean fF(boolean bl2) {
        if (this.enabled.isFalse()) {
            return false;
        }
        if (!super.isEnabled()) {
            return false;
        }
        if (!ana.b(asw.getCurrentLocation())) {
            return false;
        }
        if (db.minecraft.UP() == null) {
            return false;
        }
        if (bl2 && !ais.bhA.iA("Stats").flatMap(apl2 -> apl2.iF("Mining Speed")).isPresent()) {
            return false;
        }
        Vg vg2 = db.minecraft.UP().YD();
        if (vg2.isEmpty() || vg2.kC() == null) {
            return false;
        }
        String string = asA.ad(vg2);
        return vg2.kC().aah() || string != null && (string.endsWith("_DRILL") || string.contains("_DRILL_"));
    }

    @Override
    public boolean isEnabled() {
        return this.fF(true);
    }

    private static boolean b(asw asw2) {
        if (asw2 == null) {
            return false;
        }
        asw.b b2 = asw2.getIsland();
        return asw2.isDwarvenMines() || asw2.isInNether() || asw2.isGlaciteMineshaftsArea() || asw2 == asw.GLACITE_MINESHAFT || b2 == asw.b.GOLD_MINE || b2 == asw.b.DEEP_CAVERNS;
    }

    public static ana aPn() {
        return aiP.getSkyblockAddons().clientSideMining;
    }
}

