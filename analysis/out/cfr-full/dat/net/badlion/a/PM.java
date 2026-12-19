/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.AC;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ge;
import net.badlion.a.Gg;
import net.badlion.a.LC;
import net.badlion.a.PI;
import net.badlion.a.PJ;
import net.badlion.a.db;
import net.badlion.a.gL;
import net.badlion.a.pn;
import net.badlion.a.po;
import net.badlion.a.pp;
import net.badlion.a.pq;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class pm
extends yM {
    private static final String JQ = db.jl.ad("ts-teamspeak-icon", "blc/textures/slideout/mods/teamspeak/teamspeak_icon.png");
    private static final String JR = db.jl.ad("ts-server-default-icon", "blc/textures/gui/teamspeak/server.png");
    private static final String JT = db.jl.ad("ts-messages-icon", "blc/textures/gui/teamspeak/messages.png");
    public static final String JU = db.jl.ad("ts-unmute-mic-icon", "blc/textures/gui/teamspeak/unmute_mic.png");
    public static final String JV = db.jl.ad("ts-mute-mic-icon", "blc/textures/gui/teamspeak/mute_mic.png");
    public static final String JW = db.jl.ad("ts-mute-sound-icon", "blc/textures/gui/teamspeak/mute_speaker.png");
    public static final String JX = db.jl.ad("ts-unmute-sound-icon", "blc/textures/gui/teamspeak/unmute_speaker.png");
    private static final String JY = db.jl.ad("ts-connect-icon", "blc/textures/gui/teamspeak/connect.png");
    private static final String JZ = db.jl.ad("ts-disconnect-icon", "blc/textures/gui/teamspeak/disconnect.png");
    private final AC<?> Ka;
    private final AC<?> Kb;
    private final zt Kc;
    private final Ab<?> Kd;
    private zt Bm;

    public pm() {
        this.aM(true);
        PJ pJ2 = db.jJ.SV();
        zu[] zuArray = new zu[2];
        zuArray[0] = ((Ab)new Ab().bT("ts-menu-header")).d(new zu[]{((Ae)new Ae(JQ).bT("ts-menu-header-logo")).bx(true), new Ah("TEAMSPEAK 3").bT("ts-menu-header-text")});
        zu[] zuArray2 = new zu[3];
        zu[] zuArray3 = new zu[4];
        zuArray3[0] = ((AC)new AC("ts-menu-controls-icon", JY).f(new pp(this))).bT("ts-menu-controls-icon");
        zuArray3[1] = ((AC)new AC("ts-menu-controls-icon", JZ).f(new pq(this))).bT("ts-menu-controls-icon");
        this.Ka = (AC)((AC)new AC("ts-menu-controls-icon", pJ2 != null && !pJ2.micMuted ? JV : JU).f(new pn(this))).bT("ts-menu-controls-icon");
        zuArray3[2] = this.Ka;
        this.Kb = (AC)((AC)new AC("ts-menu-controls-icon", pJ2 != null && !pJ2.soundMuted ? JW : JX).f(new po(this))).bT("ts-menu-controls-icon");
        zuArray3[3] = this.Kb;
        zuArray2[0] = ((Ab)new Ab().bT("ts-menu-controls")).d(zuArray3);
        this.Kc = (zt)new zt().bT("ts-menu-channels");
        zuArray2[1] = this.Kc;
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = ((zt)new zt().bT("ts-menu-chat-header")).d(new zu[]{new Ae(JT).bT("ts-menu-chat-header-icon"), new Ah(LC.b("Recent Chat Messages", new Object[0])).bT("ts-menu-chat-header-title")});
        this.Kd = (Ab)new Ab().bT("ts-menu-chat-container");
        zuArray4[1] = this.Kd;
        zuArray2[2] = ((Ab)new Ab().bT("ts-menu-chat")).d(zuArray4);
        zuArray[1] = ((zt)new zt().bT("ts-menu-anchor")).d(zuArray2);
        Object t2 = ((Ab)new Ab().bT("ts-menu")).d(zuArray);
        gL gL2 = this.Kd.Bj().Bz();
        gL2.a(gL.a.END);
        this.p((zu<?>)t2);
        this.vd();
        this.ve();
        db.jJ.Td();
        db.jJ.Tf();
        db.jJ.Th();
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        super.tick();
        if (db.jJ.Td()) {
            this.uZ();
        }
        if (db.jJ.Tf()) {
            this.vb();
        }
        if (db.jJ.Th()) {
            this.vc();
        }
    }

    private void uZ() {
        PJ pJ2 = db.jJ.SV();
        if (pJ2 != null) {
            this.Ka.Ca().cb(!pJ2.micMuted ? JV : JU);
            this.Kb.Ca().cb(!pJ2.soundMuted ? JW : JX);
        }
    }

    public void va() {
        this.Kc.Bl();
    }

    private void vb() {
        float f2 = this.Bm.Bj().Bz().nC();
        for (zu<?> zu2 : this.Kc.getChildren()) {
            zu2.rE();
        }
        this.Kc.getChildren().clear();
        this.vd();
        for (zu<?> zu2 : this.Kc.getChildren()) {
            zu2.k(this);
        }
        this.Kc.Bl();
        this.Bm.Bj().Bz().y(f2);
    }

    private void vc() {
        for (zu<?> zu2 : this.Kd.getChildren()) {
            zu2.rE();
        }
        this.Kd.getChildren().clear();
        this.ve();
        for (zu<?> zu2 : this.Kd.getChildren()) {
            zu2.k(this);
        }
        this.Kd.Bl();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void vd() {
        this.Kc.y((zu<?>)((zt)new zt().bT("ts-menu-channels-header")).d(new zu[]{new Ae(JR).bT("ts-menu-channels-header-icon"), new Ah(db.jJ.getName()).bT("ts-menu-channels-header-text")}));
        this.Bm = (zt)new zt().bT("ts-menu-channels-anchor");
        this.Kc.y(this.Bm);
        Object object = db.jJ.aGb;
        synchronized (object) {
            for (PI pI2 : db.jJ.SS()) {
                if (pI2.aGo) {
                    this.Bm.y(new Gg(pI2, this));
                    continue;
                }
                this.Bm.y(new Ge(pI2, this));
            }
        }
    }

    private void ve() {
        List<String> list = db.jJ.ST();
        for (String string : list) {
            this.Kd.y((zu<?>)new Ah(string).bT("ts-menu-chat-message"));
        }
    }
}

