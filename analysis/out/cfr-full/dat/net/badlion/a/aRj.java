/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.KD;
import net.badlion.a.KF;
import net.badlion.a.KG;
import net.badlion.a.KI;
import net.badlion.a.KJ;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiQ;
import net.badlion.a.ais;
import net.badlion.a.asA;
import net.badlion.a.d;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.l;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class arj
extends aiQ {
    private final transient Ky apf = new KD(new KI(new KG(KG.a.CENTER).b(new KF().cJ("PEST_REPELLENT").cV(true).j(1.5)).b(new KJ().r(() -> " " + this.bMN).t(() -> this.bMO))).bx(4.0f));
    private transient String bMN = "";
    private transient WY bMO = WY.AQUA;
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(false);

    public arj() {
        super("PestRepellentDuration", aiO.HUD_OTHER);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Pest Repellent Duration", new Object[0]), this.enabled);
    }

    private long aZb() {
        return ais.bhA.iA("Pests").flatMap(apl2 -> apl2.iF("Repellent")).map(string -> {
            String[] stringArray = string.split(" ");
            if (stringArray.length < 2) {
                return 0;
            }
            String string2 = stringArray[1].replace("(", "").replace(")", "");
            return asA.kf(string2) * 1000;
        }).orElse(0).intValue();
    }

    @aiG
    private void a(fC fC2) {
        this.e(this.apf);
    }

    @aiK(aDT=20)
    private void update() {
        long l2 = this.aZb();
        this.bMO = this.ag(l2);
        this.bMN = this.af(l2);
    }

    private String af(long l2) {
        if (l2 <= 0L) {
            return LC.b("Expired!", new Object[0]);
        }
        return l2 / 60000L + "m";
    }

    private WY ag(long l2) {
        if (l2 <= 0L) {
            return WY.RED;
        }
        if (l2 <= 600000L) {
            return WY.YELLOW;
        }
        return WY.GREEN;
    }

    @Override
    protected f aDX() {
        return new d(l.TOP_RIGHT, 0.9953125f, 0.6f, 2.0f);
    }

    @Override
    public String aDP() {
        return LC.b("Pest Repellent Duration", new Object[0]);
    }

    @Override
    public void disable() {
        this.enabled.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.isTrue();
    }
}

