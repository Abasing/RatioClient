/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aHe;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fj;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class aaL
extends Ys {
    private static final Pattern aTs = Pattern.compile("The game starts in (\\d+) second(s?)!");
    @aBP
    private MutableFloat sendAt = new MutableFloat(5.0f);
    @aBP
    private final List<a> customMessages = new ArrayList<a>();
    @aBP
    private final MutableBoolean useCustomMessages = new MutableBoolean(false);
    @aBP
    private b orderType = b.SMART;
    private transient int aTm = 0;
    private transient boolean aTt = false;

    public aaL() {
        super(LC.cW("AutoGL"), LC.cW("Send a good luck message to your opponent(s) automatically before a match"), false, Yv.HYPIXEL);
        this.iconDimension = new aU(100, 58);
        this.names.add("Hypixel");
        this.forceAddMod = true;
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
    }

    @Override
    public void reset() {
        this.sendAt.setValue(5.0f);
        this.customMessages.clear();
        this.aTm = 0;
        this.useCustomMessages.setFalse();
        this.orderType = b.SMART;
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.aTt && event instanceof eO) {
            int n2;
            int n3;
            eO eO2 = (eO)event;
            String string = eO2.kE().ajp();
            Matcher matcher = aTs.matcher(string);
            if (matcher.matches() && ((n3 = Integer.parseInt(matcher.group(1))) <= (n2 = this.sendAt.intValue()) || n2 == 0 && n3 == 1)) {
                this.sendMessage();
                this.aTt = true;
            }
        } else if (event instanceof fj) {
            this.aTt = false;
        }
        super.onEvent(event);
    }

    private void sendMessage() {
        String string = "";
        if (this.useCustomMessages.isTrue() && !this.customMessages.isEmpty()) {
            switch (this.orderType) {
                case SMART: {
                    string = this.customMessages.get(this.aTm++).getMessage();
                    this.aTm %= this.customMessages.size();
                    break;
                }
                case RANDOM: {
                    string = this.customMessages.get(ThreadLocalRandom.current().nextInt(this.customMessages.size())).getMessage();
                }
            }
        }
        if (string.isEmpty()) {
            string = "gl";
        }
        db.minecraft.UP().dP("/achat " + string);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        YO yO2 = new YO(this, f3);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        yQ2.a(new Zl(LC.b("Send At", new Object[0]), LC.b("Example: a value of 15 means the message is sent{0}when the game start timer is at 15 seconds.", "\n"), this.sendAt, 0.0f, 15.0f, 5.0f), new Zh(LC.b("Custom Messages", new Object[0]), this.useCustomMessages, this.refreshSettingsPageCallback()));
        if (this.useCustomMessages.isTrue()) {
            yQ2.a(new YN[]{new Ze<b>(LC.b("Custom Message Order", new Object[0]), this.orderType, b.values(), b2 -> {
                this.orderType = b2;
            }, b::getName)});
            yQ2.a(LC.b("Add AutoGL Message", new Object[0]), () -> {
                this.customMessages.add(new a("gl", "gl"));
                this.refreshSettingsPage();
            });
            if (!this.customMessages.isEmpty()) {
                yQ2.b("", new FC(this, f3, this.customMessages, aHf2 -> {
                    if (aHf2 instanceof a) {
                        this.customMessages.remove(aHf2);
                        this.aTm = 0;
                    }
                }, (aHf2, f2) -> {
                    if (!(aHf2 instanceof a)) {
                        return Collections.emptyList();
                    }
                    a a2 = (a)aHf2;
                    return Collections.singletonList(((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new zu[]{new Ah(LC.b("Message", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((EI)((EI)((EI)((EI)((EI)new EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(string -> {
                        a2.setMessage((String)string);
                        a2.setName((String)string);
                    })).A(this.refreshSettingsPageCallback())).ck(a2.getMessage())).bk(32)}));
                }));
            }
        }
        return yO2.r(this);
    }

    private static enum b {
        SMART(LC.cW("Smart")),
        RANDOM(LC.cW("Random"));

        private final String name;

        private b(String string2) {
            this.name = string2;
        }

        public String getName() {
            return LC.translate(this.name, new Object[0]);
        }
    }

    @aBN
    private static class a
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

        public String getMessage() {
            return this.message;
        }

        public void setMessage(String string) {
            this.message = string;
        }
    }
}

