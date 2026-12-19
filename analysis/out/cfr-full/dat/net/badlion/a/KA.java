/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Locale;
import net.badlion.a.AB;
import net.badlion.a.AY;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Aw;
import net.badlion.a.Bb;
import net.badlion.a.Dz;
import net.badlion.a.Ir;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.aCU;
import net.badlion.a.aDi;
import net.badlion.a.aNH;
import net.badlion.a.aNM;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ka
extends qH {
    private static final Logger LOGGER = LogManager.getLogger(ka.class);
    private final aDi Cm;
    private final aCU oK;
    private AY Cn;
    private aCN Co;
    private boolean Cp = false;
    private boolean Cq = false;
    private final MutableDouble Cg;
    private Ah<?> Ch;
    private boolean Ci = false;

    public ka(aDi aDi2, aCU aCU2, aNM aNM2) {
        Object v7;
        Object v4;
        this.Cm = aDi2;
        this.Co = aCU2.getGlintColor().brk();
        this.oK = aCU2;
        String string = "";
        if (db.eX()) {
            string = "lite";
        }
        this.Cg = new MutableDouble((double)aCU2.Cv() * 100.0);
        boolean bl2 = db.getInstance().getWrapper().getPermissions().contains("premiumplus");
        Ab ab2 = (Ab)((Ab)new Ab().bT("popup-menu")).bT(string + "-popup-menu");
        zu[] zuArray = new zu[2];
        zuArray[0] = ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(string + "-popup-menu-header")).d(new zu[]{((Ah)new Ah(LC.b("Cloak Settings", new Object[0])).bT("popup-menu-header-title")).bT(string + "-popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))});
        zt zt2 = (zt)new zt().bT("popup-menu-anchor");
        zu[] zuArray2 = new zu[7];
        zuArray2[0] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ah)new Ah(LC.b("Cloak Type", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label"), new Dz<dF.c>(this.Cm.bub(), dF.c.values(), c2 -> {
            LOGGER.info("Cloak type changed : " + c2.name());
            this.Cm.c((dF.c)((Object)c2));
            this.Cp = true;
        }).bT("popup-menu-dropdown")});
        zuArray2[1] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ah)new Ah(LC.b("Cloak Shoulders", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label"), new Aw(new MutableBoolean(this.Cm.buc()), mutableBoolean -> {
            LOGGER.info("Cloak shoulders changed : " + mutableBoolean.booleanValue());
            this.Cm.hj(mutableBoolean.booleanValue());
            this.Cp = true;
        }).bT("popup-menu-toggle")});
        if (!aCU2.brr()) {
            v4 = null;
        } else {
            zu[] zuArray3 = new zu[2];
            zuArray3[0] = ((Ah)new Ah(LC.b("Saturation", new Object[0])).bT("popup-menu-label")).bT("lite-popup-menu-label");
            this.Ch = (Ah)new Ah(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text");
            zuArray3[1] = this.Ch;
            v4 = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(zuArray3);
        }
        zuArray2[2] = v4;
        zuArray2[3] = !aCU2.brr() ? null : ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ir)new Ir((iq2, f2) -> {
            this.Cg.setValue((double)f2);
            this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
            this.Ci = true;
        }).D(0.0f, 120.0f)).aR(1.0f).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")});
        zuArray2[4] = aNM2.bHK() == null ? null : ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ah)new Ah(LC.b("Show Particles", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label"), new Aw(new MutableBoolean(this.oK.brI()), mutableBoolean -> {
            this.oK.hc(mutableBoolean.booleanValue());
            this.Cq = true;
        }).bT("popup-menu-toggle")});
        zu zu2 = zuArray2[5] = !bl2 ? null : (zu)((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ah)new Ah(LC.b("Glint", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label"), new Aw(new MutableBoolean(this.oK.brS()), mutableBoolean -> {
            this.oK.hd(mutableBoolean.booleanValue());
            this.Cq = true;
        }).bT("popup-menu-toggle")});
        if (!bl2) {
            v7 = null;
        } else {
            zu[] zuArray4 = new zu[2];
            zuArray4[0] = ((Ah)new Ah(LC.b("Glint Color", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label");
            this.Cn = (AY)new AY(this.oK.getGlintColor()).bT("popup-menu-toggle");
            zuArray4[1] = this.Cn;
            v7 = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(zuArray4);
        }
        zuArray2[6] = v7;
        zuArray[1] = zt2.d(zuArray2);
        Object t2 = ab2.d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.oK.brr()) {
            this.oK.av(this.Cg.floatValue() / 100.0f);
        }
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        if (this.Co != null && !this.Co.equals(this.oK.getGlintColor())) {
            this.Cq = true;
        }
        if (this.Cp) {
            db.getInstance().eY().a(aNH.CAPE, (JsonObject)db.iR.toJsonTree((Object)this.Cm));
        }
        if (this.Cq) {
            this.oK.b(this.oK.brT());
            db.getInstance().eY().P(this.oK);
        }
        if (this.Ci) {
            this.oK.av(this.Cg.floatValue() / 100.0f);
            db.getInstance().eY().P(this.oK);
        }
    }

    @Override
    public boolean H(int n2, int n3) {
        zu zu2;
        Bb bb2;
        if (this.Cn != null && (bb2 = this.Cn.Cl()) instanceof zu && this.Cn.isOpen() && (zu2 = (zu)((Object)bb2)).H(n2, n3)) {
            return true;
        }
        return super.H(n2, n3);
    }
}

