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
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aHe;
import net.badlion.a.abg;
import net.badlion.a.alo;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.nd;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBX(bpW="4.4.2")
public class abf
extends Ys {
    @aBP
    private final MutableBoolean autoPartyAccept = new MutableBoolean(false);
    @aBP
    private final MutableBoolean autoPartyRequireWhitelist = new MutableBoolean(true);
    @aBP
    private final List<a> autoPartyWhitelist = new ArrayList<a>();
    private transient long aUD = -1L;

    public abf() {
        super(LC.cW("Hypixel Utils"), LC.cW("Various features which provide extra Quality of Life on Hypixel."), false, Yv.HYPIXEL);
        this.iconDimension = new aU(200, 200);
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        super.init();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        YO yO2 = new YO(this, f3);
        yO2.a(YJ.GENERAL).a((YN<?, ?>)new alo((YN)new Zh(LC.b("Auto Party Accept", new Object[0]), this.autoPartyAccept, this.refreshSettingsPageCallback()), "sba_item_price", this::refreshSettingsPage).b(this.autoPartyAccept.isTrue(), new Zh(LC.b("Whitelisted Users Only", new Object[0]), this.autoPartyRequireWhitelist, this.refreshSettingsPageCallback())).b(this.autoPartyAccept.isTrue() && this.autoPartyRequireWhitelist.isTrue(), LC.b("Add Auto Party Whitelisted User", new Object[0]), () -> {
            a a2 = new a("XXXX", "XXXX", null);
            this.autoPartyWhitelist.add(a2);
            this.refreshSettingsPage();
        }).a(this.autoPartyAccept.isTrue() && this.autoPartyRequireWhitelist.isTrue() && !this.autoPartyWhitelist.isEmpty(), "", new FC(this, f3 - (float)(db.getInstance().fu().hl() == nd.CENTER ? 20 : 16), this.autoPartyWhitelist, aHf2 -> {
            if (aHf2 instanceof a) {
                this.autoPartyWhitelist.remove(aHf2);
            }
        }, (aHf2, f2) -> {
            if (!(aHf2 instanceof a)) {
                return new ArrayList();
            }
            a a2 = (a)aHf2;
            ArrayList arrayList = new ArrayList();
            arrayList.add(((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new zu[]{new Ah(LC.b("Name", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((EI)((EI)((EI)new EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(string -> {
                a2.value = string;
                a2.setName((String)string);
            })).ck(a2.value)}));
            return arrayList;
        })));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled() || !this.autoPartyAccept.isTrue()) {
            return;
        }
        if (event instanceof eO) {
            this.v(((eO)event).kE());
        }
        super.onEvent(event);
    }

    private void v(Xl xl2) {
        String string = WY.getTextWithoutFormattingCodes(xl2.ajo());
        if (string != null) {
            for (Xl xl3 : xl2.ajr()) {
                if (xl3.ajw().ajM() == null) continue;
                long l2 = System.currentTimeMillis();
                if (l2 - this.aUD < 1000L) {
                    return;
                }
                String string2 = xl3.ajw().ajM().getValue();
                if (!this.autoPartyAccept.isTrue() || !string2.contains("/party accept")) continue;
                String string3 = string2.replace("/party accept ", "");
                boolean bl2 = false;
                if (this.autoPartyRequireWhitelist.isTrue()) {
                    bl2 = this.autoPartyWhitelist.stream().noneMatch(a2 -> a2.isEnabled() && ((a)a2).value.equalsIgnoreCase(string3));
                    for (a a3 : this.autoPartyWhitelist) {
                        if (!a3.isEnabled() || !a3.value.equalsIgnoreCase(string3)) continue;
                        bl2 = false;
                        break;
                    }
                }
                if (bl2) continue;
                db.minecraft.UP().dP("/party accept " + string3);
                this.aUD = l2;
            }
        }
    }

    @Override
    public boolean isEnabled() {
        return db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA() && super.isEnabled();
    }

    @Override
    public void reset() {
        this.autoPartyAccept.setFalse();
        this.autoPartyRequireWhitelist.setTrue();
        this.autoPartyWhitelist.clear();
        super.reset();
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

        /* synthetic */ a(String string, String string2, abg abg2) {
            this(string, string2);
        }
    }
}

