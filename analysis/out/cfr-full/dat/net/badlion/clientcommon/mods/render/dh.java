/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.PI;
import net.badlion.a.PJ;
import net.badlion.a.WJ;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.di;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableDouble;

public class dh
extends bF {
    private final transient WJ ceZ = db.jd.dY("blc/textures/slideout/mods/teamspeak/user_default_icon.png");
    private final transient WJ cfa = db.jd.dY("blc/textures/slideout/mods/teamspeak/user_talking_icon.png");
    private final transient WJ cfb = db.jd.dY("blc/textures/slideout/mods/teamspeak/user_sound_muted.png");
    private final transient WJ cfc = db.jd.dY("blc/textures/slideout/mods/teamspeak/user_mic_muted.png");
    private final transient List<PJ> cfd;
    private final transient List<String> cfe;
    @aBP
    private Xv.a menuKeybind = Xv.a.KEY_J;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private gm menuKeybinding = new gm(Xv.a.KEY_J, false, false, false);
    @aBP
    private a serverHistory;
    @aBP
    private MutableDouble slideoutOpacity = new MutableDouble(0.5);

    public dh() {
        super(LC.cW("TeamSpeak"), LC.cW("Integration for using TeamSpeak from within your game"), false, new Yv[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013976299-Teamspeak-Overlay-Mod");
        this.iconDimension = new aU(80, 80);
        this.h(new b(l.TOP_LEFT, 0.259f, 0.119f, 177.0f, 138.0f, 1920, 1080));
        this.cfd = new ArrayList<PJ>(5);
        this.cfd.add(new PJ(1, LC.cW("Username"), true, false, true, true, false, false, 0));
        this.cfd.add(new PJ(2, LC.cW("Username"), true, true, false, false, false, false, 0));
        this.cfd.add(new PJ(3, LC.cW("Username"), true, false, true, false, false, false, 0));
        this.cfd.add(new PJ(4, LC.cW("Username"), true, false, false, false, false, true, 0));
        this.cfd.add(new PJ(5, LC.cW("Username"), true, false, false, false, false, false, 0));
        this.cfe = new ArrayList<String>(2);
        this.cfe.add(LC.cW("\u00a77Spooderman has left the chat"));
        this.cfe.add(LC.cW("Ironmon has entered the chat"));
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.menuKeybinding.b(this.menuKeybind);
            this.migratedKeys = true;
        }
        this.menuKeybinding.c(Xv.a.KEY_J);
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("TeamSpeak", new Object[0]), LC.b("Open Menu", new Object[0]), this.menuKeybinding, new di(this)));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zp(LC.b("Menu Key", new Object[0]), this.menuKeybinding), new Zl(LC.b("Slideout Opacity", new Object[0]), this.slideoutOpacity, 0.0f, 1.0f, 0.1f));
        return yO2.r(this);
    }

    @Override
    public void reset() {
        super.reset();
        this.slideoutOpacity.setValue(0.5);
        this.menuKeybinding.reset();
        this.refreshSettingsPage();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onEvent(Event event) {
        if (event instanceof fq) {
            if (!this.isEnabled() && db.jJ.SY()) {
                db.jJ.SX();
            } else if (this.isEnabled() && !db.jJ.SY()) {
                db.jJ.SW();
            }
        }
        if (event instanceof fC && this.isEnabled()) {
            List<PJ> list;
            int n2;
            boolean bl2 = ((fC)event).lw();
            boolean bl3 = db.getInstance().fD().isOpen();
            int n3 = 5;
            if (bl2) {
                n2 = 0;
                list = this.cfd;
            } else {
                Pair<PI, List<PJ>> pair = db.jJ.Tb();
                if (pair.getA() == null) {
                    n2 = 0;
                    list = Collections.emptyList();
                } else {
                    n2 = pair.getA().aGp;
                    list = pair.getB();
                }
                if (list.isEmpty() && bl3) {
                    n2 = 0;
                    list = this.cfd;
                }
            }
            if (!list.isEmpty()) {
                this.aDY();
                aF.glScaled(2.1625, 2.1625, 1.0);
                int n4 = 8;
                int n5 = Math.max(n3 + n4 * list.size() + 19, 64);
                aP.a(0.0f, 0.0f, 82.0f, n5, 2.0f, -2145575651);
                for (PJ object : list) {
                    void var11_13;
                    int n6;
                    int n7;
                    int n8 = -1;
                    int n9 = 0;
                    int n10 = -2;
                    int n11 = 10;
                    db.iW.adZ();
                    if (object.soundMuted) {
                        WJ wJ2 = this.cfb;
                        n7 = 5;
                        n6 = 5;
                        n10 = -3;
                        n9 = -1;
                        W.v(-1, true);
                        db.jl.a(this.cfc);
                        db.iY.b(9, n3 + 1, 0.0f, 0.0f, 5, 5, 5.0f, 5.0f);
                        n11 += 5;
                    } else if (object.micMuted || object.userTalkPower < n2 && !object.aGt) {
                        WJ wJ3 = this.cfc;
                        n7 = 5;
                        n6 = 5;
                        n10 = -3;
                        n9 = -1;
                    } else if (object.whispering) {
                        WJ wJ4 = this.cfa;
                        n8 = -5564660;
                        n7 = 4;
                        n6 = 2;
                        n10 = -1;
                    } else if (object.talking) {
                        WJ wJ5 = this.cfa;
                        n7 = 4;
                        n6 = 2;
                        n10 = -1;
                        if (object.commander) {
                            n8 = -1844192;
                        }
                    } else {
                        WJ wJ6 = this.ceZ;
                        n7 = 3;
                        n6 = 3;
                        if (object.commander) {
                            n8 = -673520;
                        }
                    }
                    W.v(n8, true);
                    db.jl.a((WJ)var11_13);
                    db.iY.b(4 + n9, n3 + 4 + n10, 0.0f, 0.0f, n7, n6, n7, n6);
                    db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    db.badlionFontRenderer.a((float)n11, n3, object.name, 6.0f, h.a.TEXT);
                    n3 += n4;
                    W.aeq();
                }
                db.iY.f(5, n5 - 18, 78, n5 - 17, -10525842);
                List<String> list2 = bl2 ? LC.u(this.cfe) : db.jJ.Ta();
                n3 = n5 - 16;
                if (list2.size() == 1) {
                    n3 += 6;
                }
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                for (String string : list2) {
                    db.badlionFontRenderer.a(5.0f, n3, string, 6.0f, h.a.TEXT);
                    n3 += 6;
                }
                this.aDZ();
            }
        }
        super.onEvent(event);
    }

    public a bgv() {
        return this.serverHistory;
    }

    public void a(a a2) {
        this.serverHistory = a2;
    }

    public MutableDouble jF() {
        return this.slideoutOpacity;
    }

    public static class a {
        @aBP
        private final String address;
        @aBP
        private final String password;
        @aBP
        private final String nickname;

        public a(String string, String string2, String string3) {
            this.address = string;
            this.password = string2;
            this.nickname = string3;
        }

        public String getAddress() {
            return this.address;
        }

        public String getPassword() {
            return this.password;
        }

        public String bgw() {
            return this.nickname;
        }
    }
}

