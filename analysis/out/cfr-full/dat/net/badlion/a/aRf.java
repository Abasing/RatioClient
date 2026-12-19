/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Arrays;
import net.badlion.a.KD;
import net.badlion.a.KF;
import net.badlion.a.KG;
import net.badlion.a.KI;
import net.badlion.a.KJ;
import net.badlion.a.KK;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.Zi;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiQ;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.alo;
import net.badlion.a.asw;
import net.badlion.a.d;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.fX;
import net.badlion.a.l;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class arf
extends aiQ {
    @aBP
    @aiM
    private MutableBoolean timerEnabled = new MutableBoolean(false);
    @aBP
    @aiM
    private MutableBoolean iconOnly = new MutableBoolean(false);
    @aBP
    @aiM
    private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
    @aBP
    @aiM
    private WY prefixColor = WY.WHITE;
    @aBP
    @aiM
    private WY timerColor = WY.WHITE;
    private transient long bSd = 0L;
    private final transient Ky bHD = new KD(new KI(new KG(KG.a.CENTER).b(new KF().cJ("SPRAYONATOR").j(() -> this.iconOnly.isTrue() ? 3.0 : 1.25).cV(true)).b(new KK(new KI(new KJ().r(() -> LC.b("Last Pest:", new Object[0])).t(() -> this.prefixColor)).by(2.0f)).v(() -> this.iconOnly.isTrue())).b(new KI(new KJ().r(() -> {
        long l2 = this.bSd == 0L ? 0L : System.currentTimeMillis() - this.bSd;
        return " " + ct.formatTime(l2);
    }).t(() -> this.bSd == 0L ? WY.RED : this.timerColor)).o(() -> Float.valueOf(this.iconOnly.isTrue() ? 1.0f : 0.0f)))).bx(4.0f)).g(() -> this.backgroundColor);
    @aiG
    private transient ajZ.a bSe = new ajZ.a().aHW().a(ake.STARTS_WITH).ab(Arrays.asList("GROSS! ", "EWW! ", "YUCK! ")).aHU().a((aka2, matcher) -> {
        String string = aka2.bqz;
        if (!string.contains("Pest") || string.contains("While you were offline")) {
            return;
        }
        this.bSd = System.currentTimeMillis();
    });

    public arf() {
        super("PestTimer", aiO.FARMING);
    }

    @aiG
    private void d(fX fX2) {
        this.bSd = 0L;
    }

    @aiG
    private void c(fC fC2) {
        this.e(this.bHD);
    }

    @Override
    protected f aDX() {
        return new d(l.TOP_RIGHT, 0.9953125f, 0.56666666f, 2.0f);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new alo((YN)new Zh(LC.b("Pest Spawn Timer", new Object[0]), this.timerEnabled, mutableBoolean -> runnable.run()), this.aDV(), runnable).b(this.timerEnabled.isTrue(), new Zh(LC.b("Compact Mode", new Object[0]), this.iconOnly, mutableBoolean -> runnable.run()), new Zs(LC.b("Background Color", new Object[0]), this.backgroundColor)).b(this.iconOnly.isFalse(), new Zi(LC.b("Prefix Color", new Object[0]), this.prefixColor, wY2 -> {
            this.prefixColor = wY2;
        })).b((YN<?, ?>)new Zi(LC.b("Timer Color", new Object[0]), this.timerColor, wY2 -> {
            this.timerColor = wY2;
        }));
    }

    @Override
    public String aDP() {
        return LC.b("Pest Spawn Timer", new Object[0]);
    }

    @Override
    public void disable() {
        this.timerEnabled.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && asw.getCurrentLocation() == asw.THE_GARDEN && this.timerEnabled.isTrue();
    }
}

