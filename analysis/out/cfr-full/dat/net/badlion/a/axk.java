/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.XT;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.axh;
import net.badlion.a.axm;
import net.badlion.a.axn;
import net.badlion.a.axo;
import net.badlion.a.axp;
import net.badlion.a.axq;
import net.badlion.a.db;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.bU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class axk
extends axh {
    @aBP
    private final Map<String, MutableBoolean> milestoneToggles = new HashMap<String, MutableBoolean>();
    private final transient bU clE = new bU(8);
    private final transient Set<axp> clF = new LinkedHashSet<axp>();

    public axk() {
        super("Milestones", l.MIDDLE_LEFT, 10, 720, 350, 200);
    }

    @Override
    protected void a(alo<?> alo2) {
        for (axp axp2 : this.clF) {
            alo2.b(new YN[]{new Zh(axp2.getName(), this.milestoneToggles.get(axp2.getName()))});
        }
        alo2.b(new YN[]{new Zj(LC.b("Text Color", new Object[0]), this.getGraphicModeSettings().ji()).eA(false)});
    }

    private void bli() {
        this.clF.add(new axo(this.blf(), "Water Bucket", "water_bucket", 1));
        this.clF.add(new axo(this.blf(), "10 Obsidian", "obsidian", 10));
        this.clF.add(new axn(this.blf(), "Enter Nether", XT.NETHER));
        if (db.getInstance().fr().is1_16AndUp()) {
            this.clF.add(new axm(this.blf(), "Piglin Trade", "nether/distract_piglin"));
        }
        this.clF.add(new axo(this.blf(), "Ender Pearls", "ender_pearl", 1));
        this.clF.add(new axo(this.blf(), "Blaze Rods", "blaze_rod", 1));
        if (db.getInstance().fr().is1_8()) {
            this.clF.add(new axq(this.blf()));
        } else {
            this.clF.add(new axm(this.blf(), "Find Stronghold", "story/follow_ender_eye"));
        }
        this.clF.add(new axn(this.blf(), "Enter End", XT.END));
        this.clF.forEach(axp2 -> this.milestoneToggles.computeIfAbsent(axp2.getName(), string -> new MutableBoolean(true)));
    }

    @Override
    public void init() {
        super.init();
        this.bli();
        this.clF.forEach(axp2 -> axp2.blo().forEach(this::registerEvent));
    }

    @Override
    public void reset() {
        super.reset();
        this.bli();
        this.blj();
        this.clF.forEach(axp2 -> this.milestoneToggles.get(axp2.getName()).setTrue());
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (this.blf().isRunning() && db.minecraft.UP() != null) {
            this.clF.stream().filter(axp2 -> axp2.blo().contains((Object)event.getEventType())).forEach(axp2 -> axp2.onEvent(event));
        }
    }

    @Override
    protected void eF(boolean bl2) {
        int n2 = 0;
        String string = "Speedrun Milestones";
        this.a(this.clE.iC(n2++), (float)this.clC / 4.0f - (float)db.minecraft.UO().cq(string) / 2.0f, 1.0f, ab.mp(string), (aCN)this.getGraphicModeSettings().ji());
        int n3 = 22;
        for (axp axp2 : this.clF) {
            if (!this.milestoneToggles.get(axp2.getName()).isTrue()) continue;
            this.a(axp2.getName(), axp2.bln(), n2++);
            n3 += 22;
        }
        this.clD = n3;
    }

    public void blj() {
        this.clF.forEach(axp::reset);
    }

    private void a(String string, long l2, int n2) {
        String string2 = string + ": " + (Object)((Object)(l2 == -1L ? WY.GRAY : WY.GREEN)) + this.blf().bld().formatTime(l2);
        this.a(this.clE.iC(n2), 2.0f, (float)(1 + 11 * n2), string2, (aCN)this.getGraphicModeSettings().ji());
    }
}

