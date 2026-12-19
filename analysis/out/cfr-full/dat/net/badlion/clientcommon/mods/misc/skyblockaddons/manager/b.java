/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3i
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.regex.Matcher;
import net.badlion.a.OG;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Xk;
import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.aHY;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.ake;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fo;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import net.badlion.clientcommon.util.ci;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;

public class b
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(b.class);
    private static final aCN bjw = new aCN(1.0f, 0.0f, 0.0f, 0.0f);
    private final ArrayList<a> bjx = new ArrayList();
    @aiG
    private final ajZ.a bjy = new ajZ.a().aHW().a(ake.EQUALS, "A Vanquisher is spawning nearby!").a((aka aka2, Matcher matcher) -> this.b(b.VANQUISHER));
    @aiG
    private final ajZ.a bjz = new ajZ.a().aHW().a(ake.EQUALS, "RARE DROP! Nether Star").a((aka aka2, Matcher matcher) -> this.d(b.VANQUISHER));

    @aiG
    private void a(fY fY2) {
        float f2 = db.minecraft.UR().ake();
        for (a a2 : this.bjx) {
            a2.cM(f2);
        }
    }

    @aiG
    private void d(fT fT2) {
        Iterator<a> iterator = this.bjx.iterator();
        while (iterator.hasNext()) {
            a a2 = iterator.next();
            if (!a2.aEk() && !this.a(a2.bjC)) continue;
            iterator.remove();
        }
    }

    @aiG
    private void a(fo fo2) {
        if (!fo2.kw().lb()) {
            return;
        }
        this.bjx.clear();
    }

    private boolean a(b b2) {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        switch (b2) {
            case SLAYER_BOSS: {
                return !ais2.locationShareShareSlayers.isTrue();
            }
            case VANQUISHER: {
                return !ais2.locationShareShareVanquishers.isTrue();
            }
            case INQUISITOR: {
                return !ais2.locationShareShareInquisitors.isTrue();
            }
        }
        throw new IllegalStateException();
    }

    public void b(b b2) {
        boolean bl2;
        if (this.a(b2)) {
            return;
        }
        if (this.c(b2)) {
            return;
        }
        Xk xk2 = this.aEh();
        UP uP2 = db.minecraft.UP();
        a a2 = new a(uP2.getName(), xk2, b2);
        this.bjx.add(a2);
        OG oG2 = db.getInstance().fl();
        boolean bl3 = bl2 = oG2.Ru() != null && oG2.Rv() != null;
        if (bl2) {
            c c2 = new c(true, uP2.getName(), b2, new Vector3i(xk2.getX(), xk2.getY(), xk2.getZ()));
            oG2.Rx().a(oG2.Rv(), new aHY("skyblock-auto-location-share", db.iR.toJson((Object)c2)));
        }
    }

    private boolean c(b b2) {
        UP uP2 = db.minecraft.UP();
        for (a a2 : this.bjx) {
            if (a2.bjC != b2 || !a2.user.equals(uP2.getName())) continue;
            return true;
        }
        return false;
    }

    public void d(b b2) {
        boolean bl2;
        if (this.a(b2)) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        boolean bl3 = false;
        Object object = this.bjx.iterator();
        while (object.hasNext()) {
            a a2 = object.next();
            if (a2.bjC != b2 || !a2.user.equals(uP2.getName())) continue;
            object.remove();
            bl3 = true;
        }
        if (!bl3) {
            return;
        }
        object = db.getInstance().fl();
        boolean bl4 = bl2 = ((OG)object).Ru() != null && ((OG)object).Rv() != null;
        if (bl2) {
            c c2 = new c(false, uP2.getName(), b2, null);
            ((OG)object).Rx().a(((OG)object).Rv(), new aHY("skyblock-auto-location-share", db.iR.toJson((Object)c2)));
        }
    }

    private Xk aEh() {
        UP uP2 = db.minecraft.UP();
        return db.minecraft.Vr().T((int)Math.floor(uP2.lO()), (int)Math.floor(uP2.lP()), (int)Math.floor(uP2.lQ()));
    }

    public void h(UUID uUID, String string) {
        c c2;
        boolean bl2 = uUID.equals(Launch.BADLION_UUID);
        if (bl2) {
            return;
        }
        try {
            c2 = (c)db.iR.fromJson(string, c.class);
        }
        catch (Exception exception) {
            LOGGER.info("Party member version mismatch!");
            LOGGER.catching((Throwable)exception);
            return;
        }
        db.jp.b(() -> {
            if (c2.isNewWaypoint) {
                Xk xk2 = db.minecraft.Vr().T(c2.waypointPosition.get(0), c2.waypointPosition.get(1), c2.waypointPosition.get(2));
                this.bjx.add(new a(c2.ownerName, xk2, c2.waypointType));
                ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                if (c2.waypointType == b.INQUISITOR && ais2.locationShareShareInquisitors.isTrue() && ais2.locationShareAlertOnInquis.isTrue()) {
                    ais.bha.a(u.a.INQUISITOR_SPAWN, System.currentTimeMillis());
                }
            } else {
                Iterator<a> iterator = this.bjx.iterator();
                while (iterator.hasNext()) {
                    a a2 = iterator.next();
                    if (a2.bjC != c2.waypointType || !a2.user.equals(c2.ownerName)) continue;
                    iterator.remove();
                }
            }
        }, 0L);
    }

    @aBN
    private static class c {
        public final boolean isNewWaypoint;
        public final String ownerName;
        public final b waypointType;
        public final Vector3i waypointPosition;

        public c(boolean bl2, String string, b b2, Vector3i vector3i) {
            this.isNewWaypoint = bl2;
            this.ownerName = string;
            this.waypointType = b2;
            this.waypointPosition = vector3i;
        }
    }

    public static enum b {
        SLAYER_BOSS,
        INQUISITOR,
        VANQUISHER;


        public String getRenderString() {
            switch (this) {
                case SLAYER_BOSS: {
                    return "Slayer Boss";
                }
                case VANQUISHER: {
                    return "Vanquisher";
                }
                case INQUISITOR: {
                    return "Inquisitor";
                }
            }
            throw new IllegalStateException();
        }
    }

    public static class a {
        private final String user;
        private final Xk bjB;
        private final b bjC;
        private final long bjD;

        public a(String string, Xk xk2, b b2) {
            this.user = string;
            this.bjB = xk2;
            this.bjC = b2;
            this.bjD = System.currentTimeMillis();
        }

        public void cM(float f2) {
            double d2 = this.aEj();
            bjw.dL(XG.O((int)(d2 - 5.0) * 20, 100, 255));
            ci.a(this.bjB, bjw, false, true, f2);
            bjw.dL(XG.O((int)(d2 - 5.0) * 10, 50, 100));
            ci.a(this.bjB, bjw, true, true, f2);
            bjw.dL(XG.O((int)(d2 - 5.0) * 10, 0, 100));
            ci.b(this.bjB, bjw, true, true, f2);
            String string = (Object)((Object)WY.GOLD) + this.user + "'s " + (Object)((Object)WY.WHITE) + this.bjC.getRenderString();
            ci.a((double)this.bjB.getX() + 0.5, (double)this.bjB.getY() + 1.5, (double)this.bjB.getZ() + 0.5, string, false, true, false, true, f2);
        }

        private double aEj() {
            UP uP2 = db.minecraft.UP();
            return XG.distance(this.bjB.getX(), this.bjB.getY(), this.bjB.getZ(), uP2.lO(), uP2.lP(), uP2.lQ());
        }

        public boolean aEk() {
            return System.currentTimeMillis() - this.bjD > 180000L;
        }
    }
}

