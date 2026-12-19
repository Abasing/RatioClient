/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.Wo;
import net.badlion.a.Xl;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class k
extends ait {
    private static final Logger LOGGER = LogManager.getLogger(k.class);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient ais skyblockAddons;

    public k() {
        super("CookieBuffTimer", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_RIGHT, 0.6594f, 0.375f, 201.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.CHAT_RECEIVED);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            boolean bl2 = db.getInstance().fD().isOpen();
            String string = this.fO(bl2);
            if (string.isEmpty()) {
                if (bl2) {
                    string = "1:23";
                } else {
                    return;
                }
            }
            this.aDY();
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.aTf();
            aF.glPopMatrix();
            this.b(17, 0, this.skyblockAddons.fancyFont.isTrue(), new cq(this.renderStringId, string, 1.0f, this.skyblockAddons.boosterCookieTimerColor));
            this.aDZ();
        }
        super.onEvent(event);
    }

    private void aTf() {
        Vg vg2 = db.minecraft.UW().b(Vl.COOKIE);
        this.a(vg2, 0, -1);
    }

    public String fO(boolean bl2) {
        String string;
        Wo wo2 = db.minecraft.UT().afv();
        Xl xl2 = wo2.afB();
        String string2 = string = xl2 == null ? "" : WY.getTextWithFormattingCodesFromAmpersand(xl2.ajo());
        if (string.isEmpty()) {
            return string;
        }
        if (bl2) {
            return "52:02";
        }
        String[] stringArray = string.split("Cookie Buff");
        if (stringArray.length > 1) {
            String[] stringArray2;
            String string3 = stringArray[1].replace("\n", "");
            if ((string3 = string3.substring(0, string3.indexOf("s")) + "s").toLowerCase(Locale.ROOT).contains("not active! ")) {
                string3 = "";
            } else if (string3.contains("d ") && string3.contains("h ") && string3.contains("m ") && string3.endsWith("s") && (stringArray2 = string3.split(" ")).length >= 4) {
                try {
                    int n2 = Integer.parseInt(stringArray2[0].replace("d", ""));
                    int n3 = Integer.parseInt(stringArray2[1].replace("h", ""));
                    int n4 = Integer.parseInt(stringArray2[2].replace("m", ""));
                    int n5 = Integer.parseInt(stringArray2[3].replace("s", ""));
                    int n6 = n2 * 24 + n3;
                    if (this.skyblockAddons.boosterCookieTimeLimit.isTrue() && n6 > this.skyblockAddons.hoursLeftToShowCookieTimer.getValue()) {
                        return "";
                    }
                    if (n2 > 1) {
                        string3 = LC.b("{0} days", n2);
                    } else if (n6 > 0) {
                        string3 = LC.b("{0} hours", n6);
                    } else {
                        String string4 = n4 < 10 ? "0" + n4 : "" + n4;
                        String string5 = n5 < 10 ? "0" + n5 : "" + n5;
                        string3 = string4 + ":" + string5;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    LOGGER.warn("Failed to parse Cookie Buff timer: '" + string3 + "'");
                }
            }
            return string3;
        }
        return "";
    }

    @Override
    public boolean isEnabled() {
        if (this.skyblockAddons == null) {
            this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.showBoosterCookieTimer.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showBoosterCookieTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Booster Cookie Timer", new Object[0]);
    }
}

