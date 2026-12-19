/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.aBP;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.aiR;
import net.badlion.a.alo;
import net.badlion.a.aom;
import net.badlion.a.aoo;
import net.badlion.a.aop;
import net.badlion.a.aor;
import net.badlion.a.aos;
import net.badlion.a.aot;

public class aon
extends aiP {
    @aBP
    @aiR
    private final aom effigyWaypoints = new aom();
    @aBP
    @aiR
    private final aop vampireSlayerBox = new aop();
    @aBP
    @aiR
    private final aos vampireSlayerSteakStakeAlert = new aos();
    @aBP
    @aiR
    private final aot vampireSlayerTwinclawsAlert = new aot();
    @aBP
    @aiR
    private final aor vampireSlayerKillerSpringHighlight = new aor();
    @aBP
    @aiR
    private final aoo vampireSlayerBloodIchorHighlight = new aoo();

    public aon() {
        super(aiO.RIFT);
    }

    @Override
    public List<YN<?, ?>> D(Runnable runnable) {
        return Collections.singletonList(this.B(runnable));
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        this.aDW().forEach(aiP2 -> arrayList.addAll(aiP2.D(runnable)));
        return new alo(LC.b("Vampire Slayer", new Object[0]), this.aDV(), runnable).ae(arrayList);
    }
}

