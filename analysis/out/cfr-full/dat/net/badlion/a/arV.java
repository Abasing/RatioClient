/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UO;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.XG;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.akr;
import net.badlion.a.alo;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.a.fT;
import net.badlion.a.fX;
import net.badlion.a.fY;
import net.badlion.clientcommon.mods.render.cJ;
import net.badlion.clientcommon.util.ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class arv
extends aiP {
    private static final aCN bTv = new aCN(-16711936);
    private static final aCN bTw = new aCN(-1442775296);
    private static final Vector3ic bTx = new Vector3i(-101, 70, 14);
    private static final Vector3ic bTy = new Vector3i(-98, 70, 24);
    private static final Vector3ic bTz = new Vector3i(-98, 73, 32);
    private static final double bTA = bTx.distanceSquared(bTy);
    private static final double bTB = bTx.distanceSquared(bTz);
    private static final List<Vector3ic> bTC = Lists.newArrayList((Object[])new Vector3ic[]{new Vector3i(-96, 76, 31), new Vector3i(-99, 77, 32), new Vector3i(-102, 75, 32), new Vector3i(-106, 77, 31), new Vector3i(-109, 75, 30), new Vector3i(-112, 76, 28), new Vector3i(-115, 77, 25), new Vector3i(-117, 76, 22), new Vector3i(-118, 76, 19), new Vector3i(-119, 75, 15), new Vector3i(-119, 77, 12), new Vector3i(-118, 76, 9)});
    private final transient List<a> bTD = new ArrayList<a>();
    private final transient Set<UUID> bTE = new HashSet<UUID>();
    private transient boolean bTd = false;
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean accountPing = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean makeZombiesInvis = new MutableBoolean(false);
    @aiG
    private final transient ajZ.a bTj = new ajZ.a().aHW().hq("[NPC] Carnival Cowboy: Good luck, pal!").a((aka aka2, Matcher matcher) -> {
        this.bTd = true;
    });
    @aiG
    private final transient ajZ.a bTk = new ajZ.a().aHW().hq("                             Zombie Shootout").a((aka aka2, Matcher matcher) -> this.e(null));

    public arv() {
        super(aiO.EVENTS);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new alo((YN)new Zh(LC.b("Carnival Zombie Shootout Helpers", new Object[0]), this.enabled), this.aDV(), runnable).b(this.enabled.isTrue(), new Zh(LC.b("Account Ping", new Object[0]), this.accountPing), new Zh(LC.b("Make Zombies Invisible", new Object[0]), this.makeZombiesInvis));
    }

    @aiG
    private void e(fX fX2) {
        if (!this.bTd) {
            return;
        }
        this.bTd = false;
        this.bTD.clear();
    }

    @aiG
    private void d(eV eV2) {
        if (!this.bTd) {
            return;
        }
        UI uI2 = eV2.kw();
        if (!uI2.Xf() || !(uI2 instanceof UO)) {
            return;
        }
        double d2 = uI2.a(bTx);
        if (d2 > bTB || d2 < bTA) {
            return;
        }
        this.bTE.add(uI2.WI());
        this.bTD.add(new a((UO)uI2));
    }

    @aiG
    private void f(fT fT2) {
        if (!this.bTd) {
            return;
        }
        this.bTD.forEach(a2 -> a2.ge(this.accountPing.isTrue()));
    }

    @aiG
    private void d(fY fY2) {
        Object object;
        if (!this.bTd) {
            return;
        }
        for (Vector3ic object2 : bTC) {
            object = db.minecraft.kA().k(db.minecraft.Vr().T(object2.x(), object2.y(), object2.z()));
            if (object.alW().alU().orElse(null) != UX.LIT_REDSTONE_LAMP) continue;
            ci.a(object2, bTw, true, true, fY2.lY());
            ci.a(object2, bTv, 3.0f, false, false, fY2.lY());
        }
        Iterator<Object> iterator = this.bTD.iterator();
        while (iterator.hasNext()) {
            a a2 = (a)iterator.next();
            if (a2.isDead()) {
                iterator.remove();
                this.bTE.remove(a2.aLx());
                continue;
            }
            object = a2.getColor();
            if (object == null) continue;
            double d2 = a2.getX();
            double d3 = a2.getY();
            double d4 = a2.lg();
            double d5 = a2.XD() ? 0.3 : 0.6;
            double d6 = a2.XD() ? 0.975 : 1.95;
            ci.a(d2 - d5 / 2.0, d3, d4 - d5 / 2.0, d5, d6, d5, ((aCN)object).brk().dL(0.4f), true, true, fY2.lY());
            ci.a(d2 - d5 / 2.0, d3, d4 - d5 / 2.0, d5, d6, d5, (aCN)object, false, 2.0f, true, fY2.lY());
        }
    }

    public boolean x(UI uI2) {
        if (!this.bTd || !this.isEnabled() || this.makeZombiesInvis.isFalse()) {
            return false;
        }
        return this.bTE.contains(uI2.WI());
    }

    @Override
    public boolean isEnabled() {
        return this.enabled.isTrue() && super.isEnabled();
    }

    private static class a {
        private final UO bTF;
        private final Vector3d pos;
        private final Vector3d bTG;
        private final Deque<Vector3dc> bTH = new ArrayDeque<Vector3dc>(10);
        private long bTI = System.currentTimeMillis();

        public a(UO uO2) {
            this.bTF = uO2;
            this.pos = new Vector3d(uO2.Xu(), uO2.Xv(), uO2.Xw());
            this.bTG = new Vector3d(uO2.lO(), uO2.lP(), uO2.lQ());
        }

        public void ge(boolean bl2) {
            double d2 = cJ.bgo() + 200;
            if (!bl2) {
                d2 = 0.0;
            }
            this.pos.set(this.getX(), this.getY(), this.lg());
            Vector3d vector3d = new Vector3d(this.bTF.lO() - this.bTF.Xu(), this.bTF.lP() - this.bTF.Xv(), this.bTF.lQ() - this.bTF.Xw());
            this.bTH.addLast((Vector3dc)vector3d);
            if (this.bTH.size() > 10) {
                this.bTH.removeFirst();
            }
            Vector3d vector3d2 = new Vector3d();
            this.bTH.forEach(arg_0 -> ((Vector3d)vector3d2).add(arg_0));
            vector3d2.div((double)this.bTH.size());
            this.bTG.set(this.bTF.lO() + vector3d2.x() * d2 / 50.0, this.bTF.lP() + vector3d2.y() * d2 / 50.0, this.bTF.lQ() + vector3d2.z() * d2 / 50.0);
            this.bTI = System.currentTimeMillis();
        }

        public double getX() {
            long l2 = System.currentTimeMillis();
            float f2 = XG.v((float)(l2 - this.bTI) / 50.0f, 0.0f, 1.0f);
            return this.pos.x() * (double)(1.0f - f2) + this.bTG.x() * (double)f2;
        }

        public double getY() {
            long l2 = System.currentTimeMillis();
            float f2 = XG.v((float)(l2 - this.bTI) / 50.0f, 0.0f, 1.0f);
            return this.pos.y() * (double)(1.0f - f2) + this.bTG.y() * (double)f2;
        }

        public double lg() {
            long l2 = System.currentTimeMillis();
            float f2 = XG.v((float)(l2 - this.bTI) / 50.0f, 0.0f, 1.0f);
            return this.pos.z() * (double)(1.0f - f2) + this.bTG.z() * (double)f2;
        }

        public boolean isDead() {
            return this.bTF.isDead();
        }

        public aCN getColor() {
            Vg vg2 = this.bTF.cI(4);
            if (vg2.isEmpty() || vg2.kC() == null) {
                return null;
            }
            Vl vl2 = vg2.kC().aaB().orElse(null);
            if (vl2 == null) {
                return null;
            }
            switch (vl2) {
                case DIAMOND_HELMET: {
                    return akr.a.DIAMOND.getColor();
                }
                case GOLDEN_HELMET: {
                    return akr.a.GOLD.getColor();
                }
                case IRON_HELMET: {
                    return akr.a.IRON.getColor();
                }
                case LEATHER_HELMET: {
                    return akr.a.WOOD.getColor();
                }
            }
            return null;
        }

        public boolean XD() {
            return this.bTF.XD();
        }

        public UUID aLx() {
            return this.bTF.WI();
        }
    }
}

