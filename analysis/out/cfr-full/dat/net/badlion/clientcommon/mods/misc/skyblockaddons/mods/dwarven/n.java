/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.time.FastDateFormat
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.badlion.a.UP;
import net.badlion.a.XU;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.o;
import net.badlion.clientcommon.util.cB;
import org.apache.commons.lang3.time.FastDateFormat;

public class n
extends Ys {
    private static final FastDateFormat bRJ = FastDateFormat.getInstance((String)"mm:ss", (Locale)Locale.ROOT);
    private final transient List<b> bRK = new ArrayList<b>();
    private transient Yc qA;
    private transient int adj;

    public n() {
        super("GemStoneMineTracker", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        asw asw2 = asw.getCurrentLocation();
        return ais2.isEnabled() && ais2.trackGemstoneMine.isTrue() && asw2 != null && asw2.isCrystalHollows();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fT) {
            ++this.adj;
            if (this.adj % 20 == 0) {
                this.adj = 0;
                Iterator<b> iterator = this.bRK.iterator();
                while (iterator.hasNext()) {
                    b b2 = iterator.next();
                    b2.aYg();
                    if (!b2.isExpired()) continue;
                    iterator.remove();
                }
            }
        } else if (event instanceof fY) {
            this.aYd();
        } else if (event instanceof eL) {
            eL eL2 = (eL)event;
            this.a(eL2.kx(), eL2.ky(), eL2.kz());
        }
        super.onEvent(event);
    }

    private void a(Xk xk2, XX xX2, XX xX3) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null || uP2.b(xk2) > 10.0) {
            return;
        }
        if (!xX3.alW().akK()) {
            return;
        }
        if (!xX2.alW().aaZ()) {
            return;
        }
        Iterator<b> iterator = this.bRK.iterator();
        boolean bl2 = false;
        while (iterator.hasNext()) {
            b b2 = iterator.next();
            boolean bl3 = "NOW".equals(b2.bRN);
            boolean bl4 = b2.E(xk2);
            if (bl4 && bl3) {
                bl2 = false;
                iterator.remove();
                continue;
            }
            if (!bl4) continue;
            bl2 = true;
        }
        if (bl2) {
            return;
        }
        this.bRK.add(new b(xk2.getX(), xk2.getY(), xk2.getZ(), System.currentTimeMillis(), xX2.amk(), null));
    }

    private void aYd() {
        ais ais2 = this.getActiveModProfile().getSkyblockAddons();
        for (b b2 : this.bRK) {
            List list = b2.getText();
            cB.a((List<cB.a>)list, ais2.fancyFont.booleanValue(), false, b2.x + 0.5, b2.y + 1.0, b2.z + 0.5, true);
        }
    }

    public void aYe() {
        Yc yc2 = db.minecraft.kA();
        if (this.qA == null) {
            this.qA = yc2;
        } else if (!this.qA.equals(yc2)) {
            this.bRK.clear();
            this.qA = yc2;
        }
    }

    private static class b {
        private static final long bRM = 300000L;
        private final double x;
        private final double y;
        private final double z;
        private final long time;
        private final aCN color;
        private String bRN = "05:00";

        private b(int n2, int n3, int n4, long l2, XU xU2) {
            this.x = n2;
            this.y = n3;
            this.z = n4;
            this.time = l2;
            this.color = xU2.modColor().brk();
            this.color.dL(1.0f);
        }

        private boolean E(Xk xk2) {
            double d2;
            double d3;
            double d4 = this.x - (double)xk2.getX();
            return d4 * d4 + (d3 = this.y - (double)xk2.getY()) * d3 + (d2 = this.z - (double)xk2.getZ()) * d2 <= 25.0;
        }

        private void aYg() {
            long l2 = System.currentTimeMillis() - this.time;
            long l3 = 300000L - l2;
            if (l3 < 0L) {
                if (l3 < -300000L) {
                    this.bRN = "REMOVE";
                    return;
                }
                this.bRN = "NOW";
                return;
            }
            this.bRN = bRJ.format(l3);
        }

        private boolean isExpired() {
            return "REMOVE".equals(this.bRN);
        }

        private List<cB.a> getText() {
            cB.a a2 = new cB.a("Gem Stone " + this.bRN, this.color);
            return Collections.singletonList(a2);
        }

        /* synthetic */ b(int n2, int n3, int n4, long l2, XU xU2, o o2) {
            this(n2, n3, n4, l2, xU2);
        }
    }

    private static class a {
        private final Xk qx;
        private final XU bRL;

        private a(Xk xk2, XU xU2) {
            this.qx = xk2;
            this.bRL = xU2;
        }
    }
}

