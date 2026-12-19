/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.KD;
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
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiQ;
import net.badlion.a.ais;
import net.badlion.a.alo;
import net.badlion.a.apl;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.d;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.fX;
import net.badlion.a.l;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ari
extends aiQ {
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(false);
    @aBP
    @aiM
    private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
    @aBP
    @aiM
    private WY prefixColor = WY.WHITE;
    @aBP
    @aiM
    private WY valueColor = WY.WHITE;
    private transient int bSr = 0;
    private transient long bSs = -1L;
    private final transient Ky bHD = new KD(new KI(new KG(true).b(new KG().b(new KI(new KJ().r(() -> LC.b("Visitors:{0}", " ")).t(() -> this.prefixColor)).by(2.0f)).b(new KJ().r(() -> String.valueOf(this.bSr)).t(() -> this.valueColor))).b(new KG().b(new KI(new KJ().r(() -> (Object)((Object)WY.STRIKETHROUGH) + "---------------").t(() -> this.prefixColor)).by(2.0f))).b(new KG().b(new KK(new KI(new KJ().r(() -> LC.b("Next Visitor:", new Object[0])).t(() -> this.prefixColor)).by(2.0f)).v(this::aYR))).b(new KG().b(new KI(new KJ().r(() -> this.bSs <= -1L ? LC.b("Queue Full!", new Object[0]) : LC.b("Regular:{0}", " ")).t(() -> this.aYR() ? WY.RED : this.prefixColor)).by(2.0f)).b(new KG(true).b(new KK(new KJ().r(() -> ct.a(this.bSs, true)).t(() -> this.aYR() ? WY.RED : this.valueColor)).v(() -> this.bSs <= -1L)))).b(new KK(new KG().b(new KI(new KJ().r(() -> LC.b("Active:{0}", " ")).t(() -> this.prefixColor)).by(2.0f)).b(new KJ().r(() -> ct.a(this.bSs / 3L, true)).t(() -> this.valueColor))).v(this::aYR))).bx(4.0f)).g(() -> this.backgroundColor);

    public ari() {
        super("GardenVisitorDisplay", aiO.FARMING);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new alo((YN)new Zh(LC.b("Visitor Display", new Object[0]), this.enabled, mutableBoolean -> runnable.run()), this.aDV(), runnable).b(this.enabled.isTrue(), new Zs(LC.b("Background Color", new Object[0]), this.backgroundColor), new Zi(LC.b("Prefix Color", new Object[0]), this.prefixColor, wY2 -> {
            this.prefixColor = wY2;
        }), new Zi(LC.b("Value Color", new Object[0]), this.valueColor, wY2 -> {
            this.valueColor = wY2;
        }));
    }

    @aiG
    private void d(fX fX2) {
        this.bSs = -1L;
    }

    @aiG
    private void c(fC fC2) {
        this.e(this.bHD);
    }

    @aiK(aDT=5)
    private void aXE() {
        Optional<apl> optional = ais.bhA.iA("Visitors");
        if (!optional.isPresent()) {
            return;
        }
        apl apl2 = optional.get();
        this.bSr = (int)apl2.aSK().stream().filter(string -> !string.trim().startsWith("Next Visitor: ")).count();
        Optional<String> optional2 = apl2.iF("Next Visitor");
        if (!optional2.isPresent()) {
            this.bSs = -1L;
            return;
        }
        String string2 = optional2.get();
        int n2 = asA.kf(string2);
        if (n2 == 0) {
            this.bSs = -1L;
            return;
        }
        this.bSs = (long)n2 * 1000L;
    }

    @Override
    protected f aDX() {
        return new d(l.TOP_RIGHT, 0.9953125f, 0.56666666f, 2.0f);
    }

    @Override
    public String aDP() {
        return LC.b("Visitor Display", new Object[0]);
    }

    @Override
    public void disable() {
        this.enabled.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && asw.getCurrentLocation() == asw.THE_GARDEN && this.enabled.isTrue();
    }

    private boolean aYR() {
        return this.bSs == -1L;
    }
}

