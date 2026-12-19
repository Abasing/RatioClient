/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Ye;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.q;
import net.badlion.clientcommon.util.bO;
import net.badlion.clientcommon.util.cB;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class p
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(p.class);
    private static final int bRO = 300000;
    private static final int bRP = 3;
    private static final String bRQ = "blc/skyblock/gemstones.json";
    private static final UX bRR = UX.RED_STAINED_GLASS;
    private static final UX bRS = UX.RED_STAINED_GLASS_PANE;
    private static boolean initialized = false;
    private final transient a[] bRT = new a[23];
    private transient ais skyblockAddons;
    private transient int adj = 0;

    public p() {
        super("Gemstone Waypoints", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    public void aYh() {
        InputStream inputStream = x.getResourceAsStream(bRQ);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = x.j(inputStream);){
                List list = (List)db.iQ.fromJson((Reader)bufferedReader, (Type)bO.a(List.class, new Type[]{a.class}));
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    this.bRT[i2] = (a)list.get(i2);
                }
                initialized = true;
            }
            catch (Exception exception) {
                LOGGER.debug("An error occurred while trying to load the gemstones file!", (Throwable)exception);
            }
        } else {
            LOGGER.debug("Unable to load the gemstones file!");
        }
    }

    private void aYi() {
        Object object;
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        Yc yc2 = uP2.kA();
        if (yc2 == null) {
            return;
        }
        Ye ye2 = db.minecraft.Vr();
        Xk xk2 = ye2.T((int)uP2.lO() - 3, (int)uP2.lP() - 3, (int)uP2.lQ() - 3);
        Xk xk3 = ye2.T((int)uP2.lO() + 3, (int)uP2.lP() + 3, (int)uP2.lQ() + 3);
        List<Xk> list = ye2.c(xk2, xk3);
        int n2 = 0;
        for (Xk object2 : list) {
            object = yc2.k(object2).a(yc2, object2).alW().e(object2);
            object = ((String)object).toUpperCase(Locale.ROOT).replace(" ", "_");
            if (!bRR.name().equals(object) && !bRS.name().equals(object)) continue;
            ++n2;
        }
        for (int i2 = 0; i2 < this.bRT.length; ++i2) {
            a a2 = this.bRT[i2];
            if (a2 == null || !(uP2.b((Xk)(object = ye2.T(a2.x, a2.y, a2.z))) < 10.0)) continue;
            if (a2.aYj() != 0 && a2.aYj() > n2 || n2 == 0) {
                a2.ai(System.currentTimeMillis());
            }
            this.bRT[i2].gG(n2);
        }
    }

    public void KO() {
        if (this.adj++ > 20) {
            this.aYi();
            this.adj = 0;
            for (a a2 : this.bRT) {
                long l2 = System.currentTimeMillis();
                if (a2.aYk() == 0L || a2.aYk() + 300000L >= l2) continue;
                a2.ai(0L);
                a2.gG(0);
            }
        }
    }

    public void render() {
        if (!this.isEnabled() || !initialized) {
            return;
        }
        Vw vw2 = db.minecraft.getRenderManager();
        aCN aCN2 = this.skyblockAddons.gemstonesWaypointText;
        aCN aCN3 = this.skyblockAddons.gemstonesWaypointBackground;
        for (int i2 = 0; i2 < this.bRT.length; ++i2) {
            long l2 = System.currentTimeMillis();
            a a2 = this.bRT[i2];
            ArrayList<cB.a> arrayList = new ArrayList<cB.a>();
            ArrayList<cB.a> arrayList2 = new ArrayList<cB.a>();
            if (a2.aYk() != 0L && a2.aYk() + 300000L > l2) continue;
            String string = "Gemstone " + i2;
            arrayList.add(new cB.a(string, aCN2));
            string = "READY";
            arrayList2.add(new cB.a(string, WY.GREEN.getModColor()));
            double d2 = (double)a2.x - vw2.acs();
            double d3 = (double)a2.y - vw2.act();
            double d4 = (double)a2.z - vw2.acu();
            double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
            double d6 = (double)db.minecraft.getGameSettings().agq() * 12.0;
            if (d5 > d6) {
                d2 = d2 / d5 * d6;
                d3 = d3 / d5 * d6;
                d4 = d4 / d5 * d6;
                d5 = d6;
            }
            float f2 = ((float)d5 * 0.1f + 1.0f) * 0.0166f;
            cB.a(arrayList, this.skyblockAddons.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.skyblockAddons.dwarvenMinesWaypointsTextShadow.booleanValue(), d2, d3 + 1.5, d4, f2, aCN3);
            cB.a(arrayList2, this.skyblockAddons.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.skyblockAddons.dwarvenMinesWaypointsTextShadow.booleanValue(), d2, d3 + 2.0, d4, f2 / 2.0f, aCN3);
        }
    }

    @Override
    public void init() {
        this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        initialized = false;
        db.jp.l(new q(this));
    }

    @Override
    public boolean isEnabled() {
        asw asw2 = asw.getCurrentLocation();
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.enableGemstoneWaypoints.isTrue() && asw2 != null && asw2.isCrystalHollows();
    }

    @aBN
    public static class a {
        private final int x;
        private final int y;
        private final int z;
        private int veinSize = 0;
        private long depletedTime = 0L;

        public a(int n2, int n3, int n4) {
            this.x = n2;
            this.y = n3;
            this.z = n4;
        }

        public void gG(int n2) {
            this.veinSize = n2;
        }

        public int aYj() {
            return this.veinSize;
        }

        public void ai(long l2) {
            this.depletedTime = l2;
        }

        public long aYk() {
            return this.depletedTime;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getZ() {
            return this.z;
        }
    }
}

