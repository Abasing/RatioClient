/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Vm;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.i;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class a
extends ait {
    private static final Vg bFI = db.minecraft.UW().b(Vl.DIAMOND_SWORD);
    private static final Pattern bFJ = Pattern.compile(".*This ability is on cooldown for (.*?)s.*");
    private static final Pattern bFK = Pattern.compile(".*Ability: ([A-Za-z -]+).*");
    private static final Pattern bFL = Pattern.compile("No more charges, next one in (\\d+)(\\.\\d+)?s!");
    private final transient auh bFM = new auh(this);
    private final transient MutableInt bFN = new MutableInt(-1);
    private final transient MutableInt bFO = new MutableInt(-1);
    @NotNull
    private transient Vg bFP = Vm.aLl;
    private transient String bFQ;
    private transient long bFR;
    private transient int adj;
    private transient ais skyblockAddons;

    public a() {
        super("Ability Cooldown Timer", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.6594f, 0.375f, 195.0f, 50.0f, 1920, 1080));
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        super.init();
    }

    @Override
    public boolean isEnabled() {
        if (this.skyblockAddons == null) {
            this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.showAbilityCooldownTimer.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showAbilityCooldownTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fT) {
            if (this.bFQ == null || this.bFR <= 0L) {
                return;
            }
            if (this.adj == 20) {
                this.bFR -= 1000L;
                this.adj = 0;
            }
            ++this.adj;
        } else if (event instanceof fC) {
            int n2;
            boolean bl2;
            boolean bl3 = db.getInstance().fD().isOpen();
            if (!bl3) {
                if (this.bFQ == null) {
                    return;
                }
                if (this.bFR <= 0L) {
                    this.bFQ = null;
                    this.bFR = 0L;
                    return;
                }
            }
            String string = this.bFQ;
            long l2 = this.bFR;
            Vg vg2 = this.bFP;
            if (bl3) {
                string = "Ability Preview  ";
                l2 = 120000L;
                vg2 = bFI;
            }
            int n3 = (vg2 != null ? 18 : 0) + db.minecraft.UO().cq(string) * 2 + 20;
            this.bn(n3, this.ayf());
            aCN aCN2 = this.skyblockAddons.abilityCooldownDynamicColor.isTrue() ? (l2 <= 10000L ? WY.DARK_GREEN.getModColor() : (l2 <= 30000L ? WY.GREEN.getModColor() : (l2 <= 60000L ? WY.YELLOW.getModColor() : WY.RED.getModColor()))) : this.skyblockAddons.abilityCooldownColor;
            boolean bl4 = bl2 = this.skyblockAddons.abilityCooldownItem.isTrue() && vg2 != null;
            if (!bl2) {
                int n4 = db.minecraft.UO().cq(string);
                n2 = n3 / 2 / 2 - n4 / 2;
                this.a(this.bFN, (float)n2, 3.0f, string, WY.GOLD.getModColor());
            } else {
                this.a(this.bFN, 18.0f, 3.0f, string, WY.GOLD.getModColor());
            }
            String string2 = ct.formatTime(l2);
            n2 = db.minecraft.UO().cq(string2);
            int n5 = n3 / 2 / 2 - n2 / 2;
            this.a(this.bFO, (float)n5, 14.0f, ct.formatTime(l2), aCN2);
            if (bl2) {
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                aF.glPushMatrix();
                aF.glScaled(2.0, 2.0, 1.0);
                aF.glTranslatef(1.0f, 5.0f, 0.0f);
                this.a(vg2, 0, -1);
                aF.glPopMatrix();
            }
            this.bFM.c(0.0f, 0.0f, n3, this.ayf(), this.graphicModeSettings.jg());
            this.aDZ();
        }
    }

    public void e(eO eO2) {
        if (!this.isEnabled()) {
            return;
        }
        String string = WY.getTextWithoutFormattingCodes(eO2.kE().ajo());
        boolean bl2 = string.startsWith("This ability is on cooldown");
        boolean bl3 = string.startsWith("No more charges,");
        if (bl2 || bl3) {
            boolean bl4;
            Matcher matcher;
            Matcher matcher2 = matcher = bl2 ? bFJ.matcher(string) : bFL.matcher(string);
            if (!matcher.matches()) {
                return;
            }
            if (this.skyblockAddons.hideCooldownMessages.isTrue()) {
                eO2.setCancelled(true);
            }
            Vg vg2 = db.minecraft.UP().YD();
            String string2 = null;
            for (String string3 : vg2.dB(false)) {
                Matcher matcher3 = bFK.matcher(string3);
                if (matcher3.matches()) {
                    string2 = matcher3.group(1);
                    break;
                }
                matcher3 = i.bkl.matcher(string3);
                if (!matcher3.find()) continue;
                string2 = matcher3.group(1);
                break;
            }
            if (string2 == null) {
                return;
            }
            int n2 = (int)(this.bFR / 1000L);
            int n3 = Integer.parseInt(matcher.group(1));
            boolean bl5 = bl4 = n3 >= n2 - 2 && n3 <= n2 + 2;
            if (this.bFQ != null && !string2.equals(this.bFQ) && bl4) {
                return;
            }
            this.bFR = (long)n3 * 1000L;
            this.bFQ = string2;
            this.bFP = vg2;
        }
    }

    @Override
    public String aDP() {
        return LC.b("Ability Cooldown Timer", new Object[0]);
    }
}

