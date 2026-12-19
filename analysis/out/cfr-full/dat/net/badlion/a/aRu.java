/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.UP;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.XX;
import net.badlion.a.Yc;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.ci;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.lwjgl.opengl.GL11;

public class arU
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(arU.class);
    private static Yc bVh;
    private static Vector3i bVi;
    private static Set<Vector3i> bVj;
    private static Set<Vector3i> bVk;
    private static Set<Vector3i> bVl;

    public arU() {
        super("TeleportPadSolver", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT && asw.isInDungeon()) {
            this.aZN();
            this.aZM();
        }
    }

    private void aZM() {
        UP uP2 = db.minecraft.UP();
        Yc yc2 = db.minecraft.kA();
        if (uP2 == null || yc2 == null || bVi == null) {
            return;
        }
        int n2 = XG.w(uP2.lO());
        int n3 = 69;
        int n4 = XG.w(uP2.lQ());
        XX xX2 = yc2.k(db.minecraft.Vr().T(n2, n3, n4));
        if (xX2.alW().akL()) {
            bVk.add(new Vector3i(n2, n3, n4));
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = this.getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableTeleportPadSolver.isTrue();
    }

    private void aZN() {
        UP uP2 = db.minecraft.UP();
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null || uP2 == null) {
            return;
        }
        if (bVh != null && bVh != yc2) {
            bVh = null;
            bVi = null;
            bVj = null;
            bVk = null;
            bVl = null;
        }
        if (bVi != null) {
            return;
        }
        int n2 = XG.w(uP2.lO());
        int n3 = XG.w(uP2.lQ());
        boolean bl2 = false;
        int n4 = 0;
        int n5 = 69;
        HashSet<Vector3i> hashSet = new HashSet<Vector3i>();
        block0: for (int i2 = -5; i2 < 5; ++i2) {
            for (int i3 = -5; i3 < 5; ++i3) {
                XX xX2 = yc2.k(db.minecraft.Vr().T(n2 + i2, n5, n3 + i3));
                if (!xX2.alW().akL()) continue;
                hashSet.add(new Vector3i(n2 + i2, n5, n3 + i3));
                if (++n4 < 2) continue;
                bl2 = true;
                continue block0;
            }
        }
        if (bl2) {
            HashSet<Vector3i> hashSet2 = new HashSet<Vector3i>();
            for (XX xX2 : new ArrayList(hashSet)) {
                this.a(yc2, hashSet2, (Vector3i)xX2);
            }
            int n6 = hashSet2.size();
            if (n6 >= 25) {
                bVh = yc2;
                bVj = hashSet2;
                bVk = new HashSet<Vector3i>();
                bVl = new HashSet<Vector3i>(hashSet2);
                long l2 = 0L;
                long l3 = 0L;
                for (Vector3i vector3i : hashSet2) {
                    l2 += (long)vector3i.x;
                    l3 += (long)vector3i.z;
                }
                bVi = new Vector3i((int)(l2 / (long)n6), n5, (int)(l3 / (long)n6));
                LOGGER.info("[SBA Dungeons] Found " + bVj.size() + " teleport pad locations");
            }
        }
    }

    private void a(Yc yc2, Set<Vector3i> set, Vector3i vector3i) {
        this.a(yc2, set, vector3i.x - 2, vector3i.y, vector3i.z);
        this.a(yc2, set, vector3i.x + 2, vector3i.y, vector3i.z);
        this.a(yc2, set, vector3i.x, vector3i.y, vector3i.z - 2);
        this.a(yc2, set, vector3i.x, vector3i.y, vector3i.z + 2);
        this.a(yc2, set, vector3i.x - 6, vector3i.y, vector3i.z);
        this.a(yc2, set, vector3i.x + 6, vector3i.y, vector3i.z);
        this.a(yc2, set, vector3i.x, vector3i.y, vector3i.z - 6);
        this.a(yc2, set, vector3i.x, vector3i.y, vector3i.z + 6);
    }

    private void a(Yc yc2, Set<Vector3i> set, int n2, int n3, int n4) {
        XX xX2 = yc2.k(db.minecraft.Vr().T(n2, n3, n4));
        if (xX2.alW().akL()) {
            Vector3i vector3i;
            XX xX3 = yc2.k(db.minecraft.Vr().T(n2 + 1, n3, n4 + 1));
            XX xX4 = yc2.k(db.minecraft.Vr().T(n2 + 1, n3, n4 - 1));
            XX xX5 = yc2.k(db.minecraft.Vr().T(n2 - 1, n3, n4 + 1));
            XX xX6 = yc2.k(db.minecraft.Vr().T(n2 - 1, n3, n4 - 1));
            if (xX3.alW().akX()) {
                vector3i = new Vector3i(n2 + 1, n3, n4 + 1);
            } else if (xX4.alW().akX()) {
                vector3i = new Vector3i(n2 + 1, n3, n4 - 1);
            } else if (xX5.alW().akX()) {
                vector3i = new Vector3i(n2 - 1, n3, n4 + 1);
            } else if (xX6.alW().akX()) {
                vector3i = new Vector3i(n2 - 1, n3, n4 - 1);
            } else {
                return;
            }
            if (set.add(vector3i)) {
                this.a(yc2, set, new Vector3i(n2, n3, n4));
            }
        }
    }

    public void cM(float f2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null || bVi == null) {
            return;
        }
        if (bVi.distanceSquared(XG.w(uP2.lO()), XG.w(uP2.lP()), XG.w(uP2.lQ())) > 900L) {
            return;
        }
        Vector3i vector3i = bVl.size() == 1 ? bVl.iterator().next() : null;
        db.iW.aen();
        db.iW.adT();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        ais ais2 = this.getActiveModProfile().getSkyblockAddons();
        Wf wf2 = db.ja;
        Vector3i vector3i2 = bVk.iterator();
        while (vector3i2.hasNext()) {
            Vector3i vector3i3 = vector3i2.next();
            ci.a((Vector3ic)vector3i3, ais2.teleportPadSolverOutlineColor, 2.0f, false, true, f2);
        }
        if (vector3i != null && (vector3i2 = arU.al(vector3i.x(), 69, vector3i.z())) != null) {
            ci.a((Vector3ic)vector3i2, ais2.teleportPadSolverCorrectColor, true, false, f2);
        }
        GL11.glLineWidth((float)1.0f);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
    }

    public void aZO() {
        if (!this.isEnabled() || !asw.isInDungeon()) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null || bVi == null) {
            return;
        }
        int n2 = XG.w(uP2.lO());
        int n3 = 69;
        int n4 = XG.w(uP2.lQ());
        boolean bl2 = false;
        for (Vector3i vector3i : bVj) {
            if (vector3i.distanceSquared(n2, n3, n4) != 0L) continue;
            bl2 = true;
            Vector3i vector3i2 = arU.al(vector3i.x(), 69, vector3i.z());
            if (vector3i2 == null) break;
            bVk.add(vector3i2);
            break;
        }
        if (!bl2) {
            return;
        }
        if (bVl.size() == 1) {
            return;
        }
        if (uP2.lP() != 69.5 || Math.abs(uP2.lO() % 1.0) != 0.5 || Math.abs(uP2.lQ() % 1.0) != 0.5 || bVi.distanceSquared(XG.w(uP2.lO()), XG.w(uP2.lP()), XG.w(uP2.lQ())) > 900L) {
            return;
        }
        Vector3dc vector3dc = uP2.WJ();
        vector3dc = vector3dc.sub(0.0, vector3dc.y(), 0.0, new Vector3d());
        vector3dc = vector3dc.normalize(0.2, new Vector3d());
        double d2 = uP2.lO() + vector3dc.x() * 5.0;
        double d3 = uP2.lQ() + vector3dc.z() * 5.0;
        HashSet<Vector3i> hashSet = new HashSet<Vector3i>();
        for (int i2 = 0; i2 < 150; ++i2) {
            d2 += vector3dc.x();
            d3 += vector3dc.z();
            for (Vector3i vector3i : bVl) {
                if (vector3i.distanceSquared(XG.w(d2), n3, XG.w(d3)) != 0L) continue;
                hashSet.add(vector3i);
            }
        }
        bVl = hashSet.isEmpty() ? new HashSet<Vector3i>(bVj) : hashSet;
    }

    private static Vector3i al(int n2, int n3, int n4) {
        Yc yc2 = db.minecraft.kA();
        XX xX2 = yc2.k(db.minecraft.Vr().T(n2 + 1, n3, n4 + 1));
        XX xX3 = yc2.k(db.minecraft.Vr().T(n2 + 1, n3, n4 - 1));
        XX xX4 = yc2.k(db.minecraft.Vr().T(n2 - 1, n3, n4 + 1));
        XX xX5 = yc2.k(db.minecraft.Vr().T(n2 - 1, n3, n4 - 1));
        if (xX2.alW().akL()) {
            return new Vector3i(n2 + 1, n3, n4 + 1);
        }
        if (xX3.alW().akL()) {
            return new Vector3i(n2 + 1, n3, n4 - 1);
        }
        if (xX4.alW().akL()) {
            return new Vector3i(n2 - 1, n3, n4 + 1);
        }
        if (xX5.alW().akL()) {
            return new Vector3i(n2 - 1, n3, n4 - 1);
        }
        return null;
    }
}

