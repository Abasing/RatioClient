/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Optional;
import net.badlion.a.KD;
import net.badlion.a.KF;
import net.badlion.a.KG;
import net.badlion.a.KI;
import net.badlion.a.KJ;
import net.badlion.a.KK;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiQ;
import net.badlion.a.ais;
import net.badlion.a.alo;
import net.badlion.a.aoH;
import net.badlion.a.asw;
import net.badlion.a.d;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.util.bv;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ae
extends aiQ {
    private static final Vg bJn = db.minecraft.UW().b(Vl.FEATHER);
    @aBP
    @aiM
    private MutableBoolean enableQuiverDisplay = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean iconOnly = new MutableBoolean(false);
    @aBP
    @aiM
    private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
    private final transient KF bJo = new KF(bJn).j(() -> this.iconOnly.isTrue() ? 3.0 : 1.25).k(0.4).k(() -> this.iconOnly.isTrue());
    private final transient KJ bJp = new KJ().r(() -> LC.b("No Arrows Found", new Object[0]));
    private final transient Ky bHD = new KD(new KI(new KG(KG.a.CENTER).b(this.bJo).b(new KK(this.bJp).v(() -> this.iconOnly.isTrue()))).bz(1.0f)).g(() -> this.backgroundColor);
    private transient String bmf = "";

    public ae() {
        super("QuiverDisplay", aiO.HUD_START);
    }

    @Override
    protected f aDX() {
        return new d(l.TOP_RIGHT, 0.9953125f, 0.56666666f, 2.0f);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new alo((YN)new Zh(LC.b("Quiver Display", new Object[0]), this.enableQuiverDisplay, mutableBoolean -> runnable.run()), this.aDV(), runnable).b(this.enableQuiverDisplay.isTrue(), new Zh(LC.b("Compact Mode", new Object[0]), this.iconOnly), new Zs(LC.b("Background Color", new Object[0]), this.backgroundColor));
    }

    @aiG
    private void a(fC fC2) {
        this.e(this.bHD);
    }

    @aiG
    private void k(fT fT2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        Vg vg2 = uP2.YF().cJ(8);
        if (vg2.isEmpty()) {
            return;
        }
        Ve ve2 = vg2.kC();
        if (ve2 == null || ve2.aaB().orElse(null) != Vl.FEATHER) {
            return;
        }
        String string = "Active Arrow:";
        String string3 = vg2.dB(false).stream().filter(string2 -> WY.getTextWithoutFormattingCodes(string2).contains(string)).findFirst().orElse(null);
        if (string3 == null) {
            return;
        }
        String string4 = string3.replace(string, "").trim();
        this.bJp.cL(string4.replace(" Arrow", ""));
        String[] stringArray = WY.getTextWithoutFormattingCodes(string4).split("\\(");
        String string5 = stringArray[0].trim();
        if (stringArray.length == 2) {
            try {
                int n2 = Integer.parseInt(stringArray[1].replace(")", "").replace(",", ""));
                this.bJo.cK(bv.aJ(n2));
            }
            catch (NumberFormatException numberFormatException) {}
        } else {
            this.bJo.cK("");
        }
        if (!ais.bhx.aGh() || string5.equals(this.bmf)) {
            return;
        }
        Optional<Vg> optional = ais.bhx.aFK().values().stream().filter(aoH2 -> aoH2.aSf().equals(string5)).map(aoH::BB).findFirst();
        if (optional.isPresent()) {
            this.bJo.d(optional.get());
            this.bmf = string5;
        } else {
            this.bJo.d(bJn);
        }
    }

    @Override
    public String aDP() {
        return LC.b("Quiver Display", new Object[0]);
    }

    @Override
    public void disable() {
        this.enableQuiverDisplay.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && !asw.isInTheRift() && this.enableQuiverDisplay.isTrue();
    }
}

