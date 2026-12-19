/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.AO;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aHe;
import net.badlion.a.aat;
import net.badlion.a.aau;
import net.badlion.a.aav;
import net.badlion.a.aax;
import net.badlion.a.aay;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aas
extends Ys {
    private static final List<String> aTb = new ArrayList<String>();
    private static final List<b> aTc = new ArrayList<b>();
    private static boolean aTd = false;
    private static boolean aTe = false;
    @aBP
    private final MutableBoolean showMessages = new MutableBoolean(true);
    @aBP
    private final List<a> blockList = new ArrayList<a>();

    public aas() {
        super(LC.cW("Auto Friend"), LC.cW("Automatically accept friend requests on Hypixel"), false, Yv.HYPIXEL);
        this.iconDimension = new aU(80, 78);
        this.addModCredits(new Yu(LC.cW("Created by 2pi")).a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UC5s1lD3r5ofBnypQUonjcRg").a(Yu.a.TWITTER, "https://twitter.com/2_P_I"));
        this.names.add("Hypixel");
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        super.init();
    }

    @Override
    public void reset() {
        this.showMessages.setValue(true);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Show Messages", new Object[0]), this.showMessages)});
        String string = LC.b("Add Blocklisted User", new Object[0]);
        yO2.a(YJ.GENERAL).b(string, (zu<?>)((AO)new AO(string).bT("mod-option-button")).f(new aat(this)));
        if (!this.blockList.isEmpty()) {
            yO2.fg(LC.b("Edit Users", new Object[0])).b("", new FC(this, f2, this.blockList, new aau(this), new aav(this)));
        }
        String string2 = LC.b("See Recently Added Users", new Object[0]);
        yO2.a(YJ.GENERAL).b(string2, (zu<?>)((AO)new AO(string2).bT("mod-option-button")).f(new aax(this)));
        yO2.a(YJ.GENERAL).b("", new FC(this, f2, aTc, new aay(this), null));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof eO && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA() && this.u(((eO)event).kE())) {
            event.setCancelled(true);
        }
        super.onEvent(event);
    }

    private boolean u(Xl xl2) {
        String string = WY.getTextWithoutFormattingCodes(xl2.ajo());
        if (string != null) {
            for (Xl xl3 : xl2.ajr()) {
                String string2;
                if (xl3.ajw() == null || xl3.ajw().ajM() == null || !xl3.ajw().ajM().ZI() || !(string2 = xl3.ajw().ajM().getValue()).contains("/f accept")) continue;
                String string3 = string2.replace("/f accept ", "");
                boolean bl2 = false;
                for (a a2 : this.blockList) {
                    if (!a2.isEnabled() || !a2.value.equalsIgnoreCase(string3)) continue;
                    bl2 = true;
                    break;
                }
                if (!bl2) {
                    db.minecraft.UP().dP("/friend accept " + string3);
                    aTb.add(string3);
                }
                if (this.showMessages.isTrue()) continue;
                return true;
            }
            if (!this.showMessages.isTrue()) {
                String string4 = xl2.ajq();
                return string.contains(" removed you from their friends list!") || string.startsWith("You are now friends with ") || string4.startsWith("\u00a79\u00a7m-----------------------------------------------------");
            }
        }
        return false;
    }

    static /* synthetic */ List a(aas aas2) {
        return aas2.blockList;
    }

    static /* synthetic */ boolean eC(boolean bl2) {
        aTe = bl2;
        return aTe;
    }

    static /* synthetic */ boolean apr() {
        return aTe;
    }

    static /* synthetic */ List aps() {
        return aTc;
    }

    static /* synthetic */ List apt() {
        return aTb;
    }

    static /* synthetic */ boolean eD(boolean bl2) {
        aTd = bl2;
        return aTd;
    }

    static /* synthetic */ boolean apu() {
        return aTd;
    }

    private static class b
    extends aHe {
        private b(String string) {
            super(string, true);
        }

        @Override
        public boolean isEnabled() {
            return true;
        }

        @Override
        public String apv() {
            return super.getName();
        }

        /* synthetic */ b(String string, aat aat2) {
            this(string);
        }
    }

    private static class a
    extends aHe {
        @aBP
        private String value;

        private a(String string, String string2) {
            super(string, true);
            this.value = string2;
        }

        @Override
        public String apv() {
            return super.getName();
        }

        @Override
        public String getName() {
            return this.value;
        }

        /* synthetic */ a(String string, String string2, aat aat2) {
            this(string, string2);
        }

        static /* synthetic */ String a(a a2, String string) {
            a2.value = string;
            return a2.value;
        }
    }
}

