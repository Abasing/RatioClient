/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.badlion.a.UP;
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.afn;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.eP;
import net.badlion.a.fY;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cB;
import net.badlion.clientcommon.util.ci;

public class h
extends Ys {
    private transient ais bGf;
    private final transient List<a> bGg = new ArrayList<a>();
    private transient boolean bGh = false;
    private transient boolean bGi = false;

    public h() {
        super("Chat Location Mod", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public boolean isEnabled() {
        return this.bGf.isEnabled() && this.bGf.enableSendChatLocation.isTrue();
    }

    @Override
    public void init() {
        this.bGf = this.getActiveModProfile().getSkyblockAddons();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_SENT);
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        String string;
        if (event instanceof eO && this.bGi && (string = ((eO)event).kE().ajo()).equals("Unknown command. Type \"/help\" for help.")) {
            event.setCancelled(true);
            this.bGi = false;
        }
        if (event instanceof eP && (string = ((eP)event).kH()).replace("/", "").toLowerCase(Locale.ROOT).equals(this.bGf.sendChatLocationCommand.toLowerCase(Locale.ROOT))) {
            this.aTd();
            this.bGi = true;
        }
        if (event instanceof fY && !this.bGg.isEmpty() && (this.bGh || this.bGf.enableChatLocationWaypoints.isTrue())) {
            float f2 = db.minecraft.UR().ake();
            Vw vw2 = db.minecraft.getRenderManager();
            Iterator<a> iterator = this.bGg.iterator();
            while (iterator.hasNext()) {
                a a2 = iterator.next();
                long l2 = System.currentTimeMillis();
                if ((double)a2.bGj + this.bGf.waypointLength.doubleValue() * 60000.0 < (double)l2) {
                    iterator.remove();
                    continue;
                }
                ci.a((double)a2.x, (double)a2.y, (double)a2.z, 1.0, 1.0, 1.0, this.bGf.dwarvenMinesWaypointBackground, true, false, f2);
                ci.a((double)a2.x, (double)a2.y, (double)a2.z, this.bGf.dwarvenMinesWaypointBackground, true, f2);
                this.a(vw2, a2);
            }
        }
    }

    private void a(Vw vw2, a a2) {
        double d2 = (double)a2.x - vw2.acs();
        double d3 = (double)a2.y - vw2.act();
        double d4 = (double)a2.z - vw2.acu();
        double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
        String string = "[" + (int)d5 + "m\u00a7r";
        double d6 = db.minecraft.getGameSettings().agq() * 12;
        if (d5 > d6) {
            d2 = d2 / d5 * d6;
            d3 = d3 / d5 * d6;
            d4 = d4 / d5 * d6;
            d5 = d6;
        }
        float f2 = ((float)d5 * 0.1f + 1.0f) * 0.0266f;
        aCN aCN2 = this.bGf.dwarvenMinesWaypointText;
        aCN aCN3 = this.bGf.dwarvenMinesWaypointBackground;
        ArrayList<cB.a> arrayList = new ArrayList<cB.a>();
        String string2 = a2.name;
        arrayList.add(new cB.a(string2, aCN2));
        string2 = WY.getTextWithoutFormattingCodes(string);
        arrayList.add(new cB.a(string2, this.bGf.dwarvenMinesWaypointsDistanceColor));
        string2 = "]";
        arrayList.add(new cB.a(string2, aCN2));
        cB.a(arrayList, this.bGf.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.bGf.dwarvenMinesWaypointsTextShadow.booleanValue(), d2 + 0.5, d3 + 2.5, d4 + 0.5, (double)f2 / 1.5, aCN3);
        if (a2.location != null) {
            ArrayList<cB.a> arrayList2 = new ArrayList<cB.a>();
            arrayList2.add(new cB.a(a2.location, aCN2));
            cB.a(arrayList2, this.bGf.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.bGf.dwarvenMinesWaypointsTextShadow.booleanValue(), d2 + 0.5, d3 + (double)1.8f, d4 + 0.5, f2 / 2.0f, aCN3);
        }
    }

    public void aTd() {
        UP uP2 = db.minecraft.UP();
        if (uP2 != null) {
            uP2.dP("x: " + (int)uP2.lO() + ", y: " + (int)uP2.lP() + ", z: " + (int)uP2.lQ());
        }
    }

    public void a(String string, float f2, float f3, float f4, String string2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 != null && this.bGf.enableAddOwnChatLocation.isFalse() && string.equals(uP2.getName())) {
            return;
        }
        string = afn.nickManager.apply(string);
        this.bGg.add(new a(string, (int)f2, (int)f3, (int)f4, string2));
        uP2.f(ab.mp((Object)((Object)WY.GRAY) + "Loaded waypoint from " + (Object)((Object)WY.GOLD) + string));
    }

    public void fN(boolean bl2) {
        this.bGh = bl2;
    }

    public boolean aTe() {
        return this.bGh;
    }

    public class a {
        public String name;
        public String location;
        public int x;
        public int y;
        public int z;
        public long bGj;

        public a(String string, int n2, int n3, int n4, String string2) {
            this.name = string;
            this.x = n2;
            this.y = n3;
            this.z = n4;
            this.bGj = System.currentTimeMillis();
            this.location = string2;
        }
    }
}

