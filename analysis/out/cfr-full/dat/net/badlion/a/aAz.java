/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;
import net.badlion.a.AO;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aHe;
import net.badlion.a.aaA;
import net.badlion.a.aaB;
import net.badlion.a.aaD;
import net.badlion.a.aaE;
import net.badlion.a.aaF;
import net.badlion.a.aaG;
import net.badlion.a.aaH;
import net.badlion.a.asw;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fo;
import net.badlion.a.fq;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cx;
import net.badlion.clientcommon.util.t;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aaz
extends Ys {
    private static final String aTi = "https://assets.badlion.net/mods/autogg-triggers.json";
    private static final Logger LOGGER = LogManager.getLogger(aaz.class);
    private static final Pattern aTj = Pattern.compile(" +(?:Sumo|Bow Spleef) (?:Duel)? ?- \\d+:\\d+");
    @aBP
    private final MutableDouble delayS = new MutableDouble(0.0);
    @aBP
    private int delay = 0;
    @aBP
    private final List<a> customMessages = new ArrayList<a>();
    @aBP
    @aBX(bpW="3.9")
    private final MutableBoolean useCustomMessages = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.9", bpX="useCustomMessages")
    private b orderType = b.SMART;
    private final transient cx<MutableBoolean> refreshSettings = new aaA(this);
    private transient double aTk = -1.0;
    private transient List<c> aTl = new ArrayList<c>();
    private transient int aTm = 0;

    public aaz() {
        super(LC.cW("AutoGG"), LC.cW("Send \"gg\" automatically after a match"), false, Yv.HYPIXEL);
        this.iconDimension = new aU(100, 58);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991359-AutoGG-Mod");
        this.names.add("Hypixel");
        this.forceAddMod = true;
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
        super.init();
        t.c(aTi, new aaB(this));
    }

    @Override
    public void reset() {
        this.delayS.setValue(0.0);
        this.delay = 0;
        this.useCustomMessages.setValue(false);
        this.customMessages.clear();
        this.orderType = b.SMART;
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zl(LC.b("Send After", new Object[0]), this.delayS, 0.0f, 6.0f)});
        yO2.fg(LC.b("Custom", new Object[0])).a(new YN[]{new Zh(LC.b("Custom GG Messages", new Object[0]), this.useCustomMessages, this.refreshSettings)});
        if (this.useCustomMessages.isTrue()) {
            yO2.a(YJ.GENERAL).a(new YN[]{new Ze<b>(LC.b("Custom Message Order", new Object[0]), this.orderType, b.values(), new aaD(this), new aaE(this))});
            String string = LC.b("Add AutoGG Message", new Object[0]);
            yO2.a(YJ.GENERAL).b(string, (zu<?>)((AO)new AO(string).bT("mod-option-button")).f(new aaF(this)));
            if (this.customMessages.size() > 0) {
                yO2.fg(LC.b("Manage Custom Messages", new Object[0])).b("", new FC(this, f2, this.customMessages, new aaG(this), new aaH(this)));
            }
        }
        return yO2.r(this);
    }

    private String apw() {
        if (this.useCustomMessages.isFalse()) {
            return "gg";
        }
        List<a> list = this.apx();
        if (list.size() > 0) {
            a a2;
            switch (this.orderType) {
                case RANDOM: {
                    a2 = list.get(ThreadLocalRandom.current().nextInt(0, list.size()));
                    break;
                }
                case SMART: {
                    if (this.aTm >= list.size()) {
                        this.aTm = 0;
                    }
                    a2 = list.get(this.aTm);
                    ++this.aTm;
                    break;
                }
                default: {
                    a2 = null;
                }
            }
            if (a2 != null && !a2.getMessage().isEmpty()) {
                return a2.getMessage();
            }
        }
        return "gg";
    }

    public List<a> apx() {
        ArrayList<a> arrayList = new ArrayList<a>();
        for (a a2 : this.customMessages) {
            if (!a2.isEnabled() || a2.getMessage().isEmpty()) continue;
            arrayList.add(a2);
        }
        return arrayList;
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
            if (event instanceof fo && ((fo)event).kw().lb()) {
                this.aTk = -1.0;
            }
            if (event instanceof fq) {
                this.delay = XG.w(this.delayS.getValue());
                if (this.aTk != -1.0) {
                    this.aTk += 0.05;
                    if (this.aTk >= (double)this.delay) {
                        String string = this.apw();
                        db.minecraft.UP().dP("/achat " + string);
                        this.aTk = -1.0;
                    }
                }
            }
            if (event instanceof eO) {
                this.v(((eO)event).kE());
            }
        }
        super.onEvent(event);
    }

    private void v(Xl xl2) {
        String string = WY.getTextWithoutFormattingCodes(xl2.ajo());
        if (string != null && (string.startsWith(" ") || string.startsWith("\u25ac"))) {
            if (asw.isOnSkyblock()) {
                return;
            }
            if (aTj.matcher(string).matches()) {
                this.aTk = 0.0;
                return;
            }
            if (this.aTl == null || this.aTl.isEmpty()) {
                return;
            }
            for (c c2 : this.aTl) {
                if (!c2.matches(string)) continue;
                this.aTk = 0.0;
                break;
            }
        }
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ List a(aaz aaz2, List list) {
        aaz2.aTl = list;
        return aaz2.aTl;
    }

    static /* synthetic */ b a(aaz aaz2, b b2) {
        aaz2.orderType = b2;
        return aaz2.orderType;
    }

    static /* synthetic */ List a(aaz aaz2) {
        return aaz2.customMessages;
    }

    static /* synthetic */ cx b(aaz aaz2) {
        return aaz2.refreshSettings;
    }

    public static enum b {
        SMART(LC.cW("Smart Order")),
        RANDOM(LC.cW("Random Order"));

        private final String name;

        private b(String string2) {
            this.name = string2;
        }

        public String getName() {
            return LC.translate(this.name, new Object[0]);
        }
    }

    @aBN
    public static class c {
        private String invoke;
        private boolean trim;
        private boolean matchMessage;

        public boolean matches(String string) {
            if (this.invoke == null) {
                return false;
            }
            if (this.trim) {
                string = string.trim();
            }
            if (this.matchMessage) {
                return this.invoke.equals(string);
            }
            return string.contains(this.invoke);
        }
    }

    @aBN
    public static class a
    extends aHe {
        private String message;

        public a(String string, String string2) {
            super(string, true);
            this.message = string2;
        }

        @Override
        public String apv() {
            return super.getName();
        }

        public void setMessage(String string) {
            this.message = string;
        }

        public String getMessage() {
            return this.message;
        }
    }
}

