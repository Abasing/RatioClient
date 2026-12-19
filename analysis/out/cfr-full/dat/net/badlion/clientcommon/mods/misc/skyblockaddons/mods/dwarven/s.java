/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.util.Locale;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fn;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class s
extends ait {
    private static final Vg bRV = db.minecraft.UW().b(Vl.MINECART);
    private static final Pattern bRW = Pattern.compile("(?=.*?\\d{1,2}[hms])");
    private final transient MutableInt bIW = new MutableInt(-1);
    private transient ais bGf;
    private transient long bRX = 0L;
    private transient long bRY;
    private transient int adj;

    public s() {
        super("Mining Pass Display", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.6594f, 0.375f, 135.0f, 30.0f, 1920, 1080));
    }

    @Override
    public boolean isEnabled() {
        if (this.bGf == null) {
            this.bGf = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.bGf.isEnabled() && asw.isOnSkyblock() && this.bGf.showMiningPass.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showMiningPass.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Show Mining Duration Pass", new Object[0]);
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(a.ITEM_TOOLTIP_RENDER);
        this.registerEvent(a.CHAT_RECEIVED);
        this.registerEvent(a.TICK_EVENT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fn) {
            asw asw2 = asw.getCurrentLocation();
            if (asw2 == null || !asw.isOnSkyblock()) {
                return;
            }
            fn fn2 = (fn)event;
            UP uP2 = db.minecraft.UP();
            if (uP2 != null && uP2.Zb() instanceof UZ) {
                UZ uZ2 = (UZ)uP2.Zb();
                String string = WY.getTextWithoutFormattingCodes(uZ2.ZQ());
                if (string == null) {
                    return;
                }
                if (!string.equalsIgnoreCase("Crystal Hollows") && !string.equalsIgnoreCase("SkyBlock Menu")) {
                    return;
                }
                if (uZ2.ZR() < fn2.kX()) {
                    return;
                }
                Vg vg2 = uZ2.cJ(fn2.kX());
                if (vg2.isEmpty()) {
                    return;
                }
                if (vg2.kC() != null && !vg2.kC().a(bRV.kC())) {
                    return;
                }
                String string2 = WY.getTextWithoutFormattingCodes(vg2.getDisplayName());
                boolean bl2 = string2.contains("Join the Crystal Hollows");
                boolean bl3 = string2.contains("Enter the Crystal Hollows");
                boolean bl4 = string2.contains("Exit the Crystal Hollows");
                if ((bl2 || bl3 || bl4) && this.bRY + 10000L < System.currentTimeMillis()) {
                    VN vN2 = vg2.aaN().en("display");
                    VO vO2 = vN2.n("Lore", 8);
                    if (vO2 == null) {
                        return;
                    }
                    for (int i2 = 0; i2 < vO2.adA(); ++i2) {
                        String string3;
                        if (db.getInstance().fr().is1_14AndUp()) {
                            Xl xl2 = db.jd.dW(vO2.cZ(i2));
                            if (xl2 == null) continue;
                            string3 = WY.getTextWithoutFormattingCodes(xl2.ajq());
                        } else {
                            string3 = WY.getTextWithoutFormattingCodes(vO2.cZ(i2));
                        }
                        if (!bRW.matcher(string3).lookingAt()) continue;
                        try {
                            this.bRX = this.jM(string3.trim());
                            this.bRY = System.currentTimeMillis();
                            break;
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                    }
                }
            }
        } else if (event instanceof eO) {
            eO eO2 = (eO)event;
            String string = WY.getTextWithoutFormattingCodes(eO2.kE().ajo());
            if (string.startsWith("You purchased a new pass for")) {
                this.bRX = 18000000L;
            } else if (string.equalsIgnoreCase("[NPC] Gwendolyn: Great! Now hop on into the Minecart and I'll get you on your way!")) {
                this.bRX = 18000000L;
            }
        } else if (event instanceof fT) {
            if (this.bRX <= 0L) {
                return;
            }
            if (this.adj == 20) {
                this.bRX -= 1000L;
                this.adj = 0;
            }
            ++this.adj;
        } else if (event instanceof fC) {
            boolean bl5 = db.getInstance().fD().isOpen();
            if (!bl5 && this.bRX <= 0L) {
                return;
            }
            this.aDY();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.a(bRV, 0, -1);
            aF.glPopMatrix();
            aCN aCN2 = this.bGf.dynamicMiningPassColor.isTrue() ? (this.bRX <= 300000L ? WY.DARK_RED.getModColor() : (this.bRX <= 900000L ? WY.RED.getModColor() : (this.bRX <= 1800000L ? WY.GOLD.getModColor() : (this.bRX <= 3600000L ? WY.GREEN.getModColor() : WY.DARK_GREEN.getModColor())))) : this.bGf.miningPassColor;
            this.b(20, 0, this.bGf.fancyFont.booleanValue(), new cq(this.bIW, this.aYl(), aCN2));
            this.aDZ();
        }
    }

    private String aYl() {
        String string;
        long l2 = this.bRX / 1000L % 60L;
        long l3 = this.bRX / 60000L % 60L;
        long l4 = this.bRX / 3600000L % 24L;
        if (this.bGf.digitalMiningPassFormat.isTrue()) {
            string = String.format(Locale.ROOT, "%02d:%02d:%02d", l4, l3, l2);
        } else {
            if (l4 == 0L && l3 == 0L && l2 == 0L) {
                return "0h0m0s";
            }
            StringBuilder stringBuilder = new StringBuilder();
            if (l4 > 0L) {
                stringBuilder.append(l4).append("h");
            }
            if (l3 > 0L) {
                stringBuilder.append(l3).append("m");
            }
            if (l2 > 0L) {
                stringBuilder.append(l2).append("s");
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    private long jM(String string) {
        String[] stringArray = string.split(" ");
        long l2 = 0L;
        for (String string2 : stringArray) {
            String string3 = string2.replaceAll("\\D", "");
            if (string3.isEmpty()) continue;
            int n2 = Integer.parseInt(string3);
            if (string2.endsWith("h")) {
                l2 += 3600000L * (long)n2;
                continue;
            }
            if (string2.endsWith("m")) {
                l2 += 60000L * (long)n2;
                continue;
            }
            if (!string2.endsWith("s.")) continue;
            l2 += 1000L * (long)n2;
        }
        return l2;
    }
}

