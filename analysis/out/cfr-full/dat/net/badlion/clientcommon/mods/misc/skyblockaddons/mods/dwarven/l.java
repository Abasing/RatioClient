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
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.bO;
import net.badlion.clientcommon.util.cB;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class l
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(l.class);
    private static final String bRD = "blc/skyblock/dwarven_mines_locations.json";
    private transient ais bGf;
    private transient List<a> bRE = new ArrayList<a>();

    public l() {
        super("Dwarven Mines Waypoints", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.bGf = this.getActiveModProfile().getSkyblockAddons();
        this.aPf();
    }

    @Override
    public boolean isEnabled() {
        asw asw2 = asw.getCurrentLocation();
        return this.bGf.isEnabled() && this.bGf.showDwarvenMinesWaypoints.isTrue() && asw2 != null && asw2.isDwarvenMines() && !asw2.isCrystalHollows();
    }

    public void render() {
        if (!this.isEnabled()) {
            return;
        }
        if (this.bRE == null || this.bRE.isEmpty()) {
            return;
        }
        Vw vw2 = db.minecraft.getRenderManager();
        for (a a2 : this.bRE) {
            double d2;
            double d3;
            double d4 = (double)a2.getX() - vw2.acs();
            double d5 = Math.sqrt(d4 * d4 + (d3 = (double)a2.getY() - vw2.act()) * d3 + (d2 = (double)a2.getZ() - vw2.acu()) * d2);
            WY wY2 = d5 > 100.0 ? WY.RED : (d5 > 50.0 ? WY.YELLOW : WY.GREEN);
            String string = (this.bGf.dwarvenMinesWaypointsDynamicColor.isTrue() ? wY2.toString() : "") + (int)d5 + "m\u00a7r";
            double d6 = (double)db.minecraft.getGameSettings().agq() * 12.0;
            if (d5 > d6) {
                d4 = d4 / d5 * d6;
                d3 = d3 / d5 * d6;
                d2 = d2 / d5 * d6;
                d5 = d6;
            }
            float f2 = ((float)d5 * 0.1f + 1.0f) * 0.0266f;
            String string2 = a2.aYb().startsWith("NPC: ") ? a2.aYb().split("NPC: ")[1] : a2.aYa().getScoreboardName();
            boolean bl2 = this.bGf.dwarvenMinesWaypointsFocusOnAim.isFalse() || this.bGf.dwarvenMinesWaypointsFocusOnAim.isTrue() && cB.j(a2.getX(), a2.getY(), a2.getZ(), 10.0);
            String string3 = (bl2 ? string2 + " " : "") + "[" + string + "]";
            aCN aCN2 = this.bGf.dwarvenMinesWaypointText;
            aCN aCN3 = this.bGf.dwarvenMinesWaypointBackground;
            ArrayList<cB.a> arrayList = new ArrayList<cB.a>();
            if (this.bGf.dwarvenMinesWaypointsDynamicColor.isTrue()) {
                arrayList.add(new cB.a(string3, aCN2));
            } else {
                String string4 = (bl2 ? string2 + " " : "") + "[";
                arrayList.add(new cB.a(string4, aCN2));
                string4 = WY.getTextWithoutFormattingCodes(string);
                arrayList.add(new cB.a(string4, this.bGf.dwarvenMinesWaypointsDistanceColor));
                string4 = "]";
                arrayList.add(new cB.a(string4, aCN2));
            }
            cB.a(arrayList, this.bGf.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.bGf.dwarvenMinesWaypointsTextShadow.booleanValue(), d4, d3 + 1.5, d2, f2, aCN3);
        }
    }

    public void aPf() {
        InputStream inputStream = x.getResourceAsStream(bRD);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = x.j(inputStream);){
                this.bRE = (List)db.iQ.fromJson((Reader)bufferedReader, (Type)bO.a(List.class, new Type[]{a.class}));
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the dwarven locations file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the dwarven locations file!");
        }
    }

    @aBN
    public static class a {
        private final int x;
        private final int y;
        private final int z;
        private final String location;

        public a(int n2, int n3, int n4, String string) {
            this.x = n2;
            this.y = n3;
            this.z = n4;
            this.location = string;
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

        public asw aYa() {
            return asw.valueOf(this.location);
        }

        public String aYb() {
            return this.location;
        }
    }
}

