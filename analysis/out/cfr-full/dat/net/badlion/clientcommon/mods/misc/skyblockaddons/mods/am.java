/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class am
extends ait {
    private static final WJ bKp = db.jd.n("skyblockaddons", "icons/soulflow.png");
    private static final Pattern bKq = Pattern.compile("Internalized: ([0-9,]+)\u2e0e Soulflow");
    private final transient MutableInt bKr = new MutableInt(-1);
    private final transient MutableInt bKs = new MutableInt(-1);
    private transient int adj = 0;
    private transient int bKt = 0;
    private transient boolean bKu = false;

    public am() {
        super("SoulflowShowcase", LC.cW("Soulflow Showcase"), true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_RIGHT, 0.23125f, 0.7905605f, 146.0f, 62.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        UP uP2;
        ais ais2;
        if (event instanceof fC && (ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && ais2.enableSoulflowShowcase.isTrue() && (uP2 = db.minecraft.UP()) != null) {
            this.aDY();
            String string = Integer.toString(this.bKt);
            object = this.bKu ? (Object)((Object)WY.GREEN) + LC.b("Enabled", new Object[0]) : (Object)((Object)WY.RED) + LC.b("Disabled", new Object[0]);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            db.jl.a(bKp);
            db.iY.b(0, 0, 0.0f, 0.0f, 32, 32, 32.0f, 32.0f);
            int n2 = this.getHeight() / 2;
            this.a(20, 0, n2, ais2.fancyFont.isTrue(), new cq(this.bKr, string, 1.0f));
            this.a(0, 19, n2 / 2, ais2.fancyFont.isTrue(), new cq(this.bKs, (String)object, 1.0f));
            this.aDZ();
        }
        if (event instanceof fT) {
            if (this.adj == 0) {
                ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                if (ais2.isEnabled() && ais2.enableSoulflowShowcase.isTrue()) {
                    int n3 = 0;
                    boolean bl2 = false;
                    object = db.minecraft.UP();
                    if (object != null) {
                        Vi vi2 = object.YF();
                        for (Vg vg2 : vi2.getContents()) {
                            VN vN2;
                            if (vg2.isEmpty() || !vg2.kC().aad() || !vg2.aaM() || (vN2 = vg2.aaN()) == null) continue;
                            boolean bl3 = false;
                            String string = asA.ad(vg2);
                            if (string != null && !string.isEmpty() && (string.equals("SOULFLOW_PILE") || string.equals("SOULFLOW_BATTERY") || string.equals("SOULFLOW_SUPERCELL"))) {
                                bl3 = true;
                            }
                            if (!bl3) continue;
                            for (String string2 : vg2.dB(false)) {
                                Matcher matcher;
                                String string3 = WY.getTextWithoutFormattingCodes(string2);
                                if (string3.startsWith("Internalized: ") && (matcher = bKq.matcher(string3)).matches()) {
                                    n3 += Integer.parseInt(matcher.group(1).replace(",", ""));
                                }
                                if (!string3.startsWith("Enabled: ")) continue;
                                bl2 = string3.endsWith("On");
                            }
                        }
                    }
                    this.bKt = n3;
                    this.bKu = bl2;
                } else {
                    this.bKt = 0;
                    this.bKu = false;
                }
            }
            this.adj = (this.adj + 1) % 10;
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return asw.isOnSkyblock() && ais2.isEnabled() && ais2.enableSoulflowShowcase.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.enableSoulflowShowcase.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Soulflow Showcase", new Object[0]);
    }
}

