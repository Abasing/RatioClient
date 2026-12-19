/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.UZ;
import net.badlion.a.Va;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Vt;
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.XH;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Ye;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fb;
import net.badlion.a.fd;
import net.badlion.a.fo;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ar;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class aq
extends Ys {
    private static final Ve bKy = db.minecraft.UW().b(UX.SEA_LANTERN).kC();
    private static final Ve bKz = db.minecraft.UW().b(UX.STONE_BUTTON).kC();
    private static final Ve bKA = db.minecraft.UW().b(Vl.ARROW).kC();
    private static final int bKB = 111;
    private static final int bKC = 120;
    private static final int bKD = 92;
    private static final int bKE = 4;
    private static final int bKF = 4;
    private static final int bKG = 64;
    private static final int bKH = 126;
    private static final int bKI = 50;
    private static final int bKJ = 6;
    private static final int bKK = 6;
    private static final aCN bro = new aCN(-1711341568);
    private final transient Object lock = new Object();
    private final transient Ye bKL;
    private final transient Map<Vector2i, a> bKM = new HashMap<Vector2i, a>();
    private transient int[][] bKN = new int[5][5];
    private final transient List<Xk> bKO = new ArrayList<Xk>();
    private transient short bKP = 0;
    private transient c bKQ = c.NONE;
    private final transient HashSet<Xk> bKR = new HashSet();
    private transient int[] bKS;
    private transient int currentIndex = 1;
    private transient d bKT = d.NONE;
    private transient d bKU = d.NONE;
    private transient String bKV;
    private transient long tick = 0L;
    private transient boolean bKW = false;
    private transient Yc qA;
    private transient Xk bKX;
    private transient Xk bKY;

    public aq() {
        super("Terminal Solvers", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.bKL = db.minecraft.Vr();
        if (this.bKL != null) {
            this.bKX = this.bKL.T(-2, 120, 75);
            this.bKY = this.bKL.T(-2, 124, 79);
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableTerminalSolver.isTrue() && asw.isInDungeon();
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.ITEM_TOOLTIP_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLOSE_CONTAINER);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_SET_SLOT);
    }

    @Override
    public void onEvent(Event event) {
        Event event2;
        if (event instanceof fo) {
            event2 = (fo)event;
            if (((fo)event2).kw().lb()) {
                this.bKN = new int[5][5];
                this.bKS = null;
                this.bKT = d.NONE;
                this.bKW = false;
                this.bKP = 0;
                this.bKQ = c.NONE;
                this.bKO.clear();
                this.bKR.clear();
                this.bKM.clear();
                this.currentIndex = 1;
            }
            if (((fo)event2).kw().Xa() && this.bKT == d.ARROWS) {
                this.bKT = d.NONE;
                this.bKM.clear();
            }
        }
        if (!this.isEnabled() || !asw.isInDungeon()) {
            return;
        }
        if (event instanceof fT) {
            this.aUO();
        }
        if (event instanceof fd) {
            this.aUL();
        }
        if (event instanceof fb) {
            this.aUM();
        }
        if (event instanceof fY && this.bKT == d.ARROWS) {
            float f2 = db.minecraft.UR().ake();
            this.cM(f2);
        }
        if (event instanceof eL) {
            event2 = (eL)event;
            this.e(((eL)event2).kz(), ((eL)event2).kx());
        }
        super.onEvent(event);
    }

    public boolean aUK() {
        switch (this.bKT) {
            case CORRECT_PANES: 
            case TIMING: {
                return true;
            }
        }
        return aiP.getSkyblockAddons().terminalSolvers.aUK();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aUL() {
        Object object = this.lock;
        synchronized (object) {
            this.aUN();
        }
    }

    private void aUM() {
        if (this.bKT == d.CORRECT_PANES || this.bKT == d.TIMING) {
            this.bKU = this.bKT;
            this.bKT = d.NONE;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aUN() {
        Object object = this.lock;
        synchronized (object) {
            UZ uZ2;
            String string;
            UP uP2 = db.minecraft.UP();
            if (uP2 == null) {
                return;
            }
            Va va2 = uP2.Zb();
            if (va2 instanceof UZ && (string = WY.getTextWithoutFormattingCodes((uZ2 = (UZ)va2).ZQ())) != null && !string.isEmpty()) {
                d d2 = string.equals("Correct all the panes!") ? d.CORRECT_PANES : (string.equals("Click the button on time!") ? d.TIMING : d.NONE);
                if (this.bKV != null) {
                    if (d2 != d.NONE && (this.bKT == d.ARROWS || this.bKT == d.SIMON_SAYS)) {
                        this.bKU = d.NONE;
                    }
                    if (d2 != d.NONE && d2 != this.bKU) {
                        this.bKT = d2;
                    } else if (d2 == this.bKU && !this.bKV.equals(string)) {
                        this.bKT = d2;
                    } else if (this.bKV.equals(string)) {
                        this.bKT = d2;
                    }
                }
                this.bKV = string;
            }
        }
    }

    private void aUO() {
        if (++this.tick % 5L == 0L && this.bKL != null) {
            if (this.bKX == null) {
                this.bKX = this.bKL.T(-2, 120, 75);
                this.bKY = this.bKL.T(-2, 124, 79);
            }
            db.jp.l(() -> {
                Object object = this.lock;
                synchronized (object) {
                    if (this.bKT == d.ARROWS && db.minecraft.UP().b(this.bKY) > 100.0) {
                        this.bKT = d.NONE;
                    }
                    if (this.bKT == d.SIMON_SAYS && db.minecraft.UP().b(this.bKY) < 100.0) {
                        this.bKT = d.NONE;
                    }
                    if (this.bKT == d.NONE) {
                        this.aUP();
                    }
                }
            });
        }
    }

    public void cM(float f2) {
        if (!this.bKR.isEmpty()) {
            this.dj(f2);
        }
        if (this.bKT == d.ARROWS) {
            this.aUQ();
        } else if (this.bKQ == c.PLAYER_PHASE && this.bKO.size() > this.bKP) {
            for (int i2 = this.bKP; i2 < this.bKO.size(); ++i2) {
                Xk xk2 = this.bKO.get(i2);
                this.a(xk2, i2 - this.bKP);
            }
        }
    }

    private void dj(float f2) {
        for (Xk xk2 : this.bKR) {
            XX xX2 = this.qA.k(xk2);
            if (xX2 == null || xX2.alW().akU() || xX2.akK()) continue;
            ci.a(xk2, bro, true, true, f2);
        }
    }

    private void aUP() {
        this.qA = db.minecraft.kA();
        UP uP2 = db.minecraft.UP();
        if (this.qA == null || uP2 == null) {
            return;
        }
        if (uP2.b(this.bKY) <= 100.0) {
            if (this.bKM.size() < 25) {
                int n2;
                Vector2i vector2i;
                Vector2i vector2i2;
                Object object;
                Object object2;
                List<UI> list = this.qA.e(this.bKY.getX(), this.bKY.getY() + 1, this.bKY.getZ() + 1, this.bKX.getX() + 1, this.bKX.getY(), this.bKX.getZ());
                ArrayList<a> arrayList = new ArrayList<a>();
                ArrayList<a> arrayList2 = new ArrayList<a>();
                Iterator<XH> iterator = XH.b(this.bKX, this.bKY).iterator();
                int n3 = 0;
                while (iterator.hasNext()) {
                    int n4 = n3 % 5;
                    int n5 = n3 / 5;
                    object2 = new Vector2i(n4, n5);
                    XH xH2 = iterator.next();
                    Object object3 = null;
                    for (UI uI2 : list) {
                        if (!uI2.Xa() || xH2.getX() != (int)Math.floor(uI2.lO()) || xH2.getY() != (int)Math.floor(uI2.lP()) || xH2.getZ() != (int)Math.floor(uI2.lQ())) continue;
                        object3 = uI2;
                        break;
                    }
                    object = b.NONE;
                    if (object3 != null) {
                        object = this.a(this.qA, (UI)object3, xH2);
                        if (object == null) continue;
                        a i4 = new a((UI)object3, xH2.P(-1, 0, 0), (b)((Object)object), (Vector2i)object2);
                        if (object != null) {
                            switch (ar.bLa[((Enum)object).ordinal()]) {
                                case 1: {
                                    arrayList2.add(i4);
                                    break;
                                }
                                case 2: {
                                    arrayList.add(i4);
                                }
                            }
                        }
                    }
                    this.bKM.put((Vector2i)object2, new a((UI)object3, xH2.P(-1, 0, 0), (b)((Object)object), (Vector2i)object2));
                    this.bKN[n4][n5] = object3 != null ? 1 : 0;
                    ++n3;
                }
                LinkedList<Vector2i> linkedList = new LinkedList<Vector2i>();
                ArrayList arrayList3 = new ArrayList();
                for (Object object3 : arrayList) {
                    for (a a2 : arrayList2) {
                        vector2i2 = new Vector2i[5][5];
                        linkedList.addLast(((a)object3).bLe);
                        vector2i2[((a)object3).bLe.x][((a)object3).bLe.y] = ((a)object3).bLe;
                        block14: while (!linkedList.isEmpty()) {
                            vector2i = (Vector2i)linkedList.poll();
                            for (Xe xe2 : Xe.values()) {
                                Vector2i vector2i3 = null;
                                if (xe2.equals((Object)Xe.NORTH) || xe2.equals((Object)Xe.SOUTH)) continue;
                                Vector3i vector3i = xe2.getVector();
                                int n4 = n2 = vector2i.x + vector3i.x() >= 0 && vector2i.x + vector3i.x() < 5 && vector2i.y + vector3i.y() >= 0 && vector2i.y + vector3i.y() < 5 && this.bKN[vector2i.x + vector3i.x()][vector2i.y + vector3i.y()] != 0 ? 1 : 0;
                                if (vector2i2[vector2i.x + n2 * vector3i.x()][vector2i.y + n2 * vector3i.y()] == null) {
                                    vector2i3 = new Vector2i(vector2i.x + n2 * vector3i.x(), vector2i.y + n2 * vector3i.y());
                                }
                                if (vector2i3 == null) continue;
                                linkedList.addLast(vector2i3);
                                vector2i2[vector2i3.x][vector2i3.y] = new Vector2i(vector2i.x, vector2i.y);
                                if (!a2.bLe.equals((Object)vector2i3)) continue;
                                ArrayList<Vector2i> arrayList4 = new ArrayList<Vector2i>();
                                Vector2i vector2i4 = vector2i;
                                arrayList4.add(vector2i3);
                                arrayList4.add(vector2i);
                                while (!vector2i4.equals((Object)((a)object3).bLe)) {
                                    vector2i4 = vector2i2[vector2i4.x][vector2i4.y];
                                    arrayList4.add(vector2i4);
                                }
                                arrayList3.add(arrayList4);
                                linkedList.clear();
                                continue block14;
                            }
                        }
                    }
                }
                object2 = new ArrayList();
                if (this.bKN[0][4] == 1 && this.bKN[1][0] == 1 && this.bKN[2][4] == 1 && this.bKN[3][0] == 1 && this.bKN[4][4] == 1) {
                    for (int i2 = 0; i2 < arrayList3.size(); ++i2) {
                        if (((List)arrayList3.get(i2)).size() != 8) continue;
                        object2.add(i2);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList3.size(); ++i3) {
                        if (object2.contains(i3)) continue;
                        object = (List)arrayList3.get(i3);
                        block19: for (int i2 = 0; i2 < object.size() - 1; ++i2) {
                            vector2i2 = (Vector2i)object.get(i2);
                            vector2i = (Vector2i)object.get(i2 + 1);
                            int n5 = vector2i2.x - vector2i.x;
                            int n6 = vector2i2.y - vector2i.y;
                            for (Xe xe3 : Xe.values()) {
                                if (xe3.equals((Object)Xe.NORTH) || xe3.equals((Object)Xe.SOUTH)) continue;
                                n2 = xe3.getVector().x();
                                int n7 = xe3.getVector().y();
                                if (n5 != n2 || n6 != n7) continue;
                                int n8 = 0;
                                switch (xe3) {
                                    case EAST: {
                                        n8 = 3;
                                        break;
                                    }
                                    case WEST: {
                                        n8 = 7;
                                        break;
                                    }
                                    case DOWN: {
                                        n8 = 5;
                                        break;
                                    }
                                    case UP: {
                                        n8 = 1;
                                    }
                                }
                                a a3 = this.bKM.get(vector2i2);
                                if (a3 == null) continue block19;
                                a3.bLf = n8;
                                continue block19;
                            }
                        }
                    }
                }
            } else {
                this.bKT = d.ARROWS;
            }
        }
        if (XG.d(uP2.lO(), uP2.lP(), uP2.lQ(), 111.0, 120.0, 92.0) <= 225.0) {
            this.bKT = d.SIMON_SAYS;
        }
    }

    private void aUQ() {
        for (a a2 : this.bKM.values()) {
            int n2;
            if (!a2.bLd.equals((Object)b.ARROW_FALSE) || a2.bLc == null || (n2 = a2.aUS()) <= 0) continue;
            this.a(a2.bLc, -1);
            this.a(new Vector3d((double)a2.bLc.getX(), (double)a2.bLc.getY(), (double)a2.bLc.getZ()), String.valueOf(n2));
        }
    }

    public boolean S(UI uI2) {
        if (this.bKT != d.ARROWS || aiP.getSkyblockAddons().terminalSolverArrowPuzzleCancelMisclicks.isFalse() || !uI2.Xa() || ais.bhn.aGB() && aP.bBE()) {
            return false;
        }
        int n2 = (int)(Math.floor(uI2.lO()) - (double)this.bKX.getX());
        int n3 = (int)(Math.floor(uI2.lP()) - (double)this.bKX.getY());
        int n4 = (int)(Math.floor(uI2.lQ()) - (double)this.bKX.getZ());
        if (n2 != 0) {
            return false;
        }
        Vector2i vector2i = new Vector2i(n3, n4);
        a a2 = this.bKM.get(vector2i);
        if (a2 == null) {
            return false;
        }
        return a2.aUT();
    }

    public void e(XX xX2, Xk xk2) {
        if (xk2.getY() >= 120 && xk2.getY() < 124 && xk2.getZ() >= 92 && xk2.getZ() < 96) {
            if (xk2.getX() == 111) {
                if (xX2.alW().akD().a(bKy) && !this.bKO.contains(xk2)) {
                    this.bKO.add(xk2);
                }
            } else if (xk2.getX() == 110) {
                if (xX2.alW().akK()) {
                    this.bKQ = c.SIMON_PHASE;
                    this.bKP = 0;
                } else if (xX2.alW().akD().a(bKz)) {
                    this.bKQ = c.PLAYER_PHASE;
                }
            }
        }
        if (xk2.getY() >= 126 && xk2.getY() < 132 && xk2.getX() >= 64 && xk2.getX() < 70 && xk2.getZ() == 50 && this.qA.k(xk2).alW().akU()) {
            if (this.bKR.contains(xk2)) {
                this.bKR.clear();
            }
            this.bKR.add(xk2);
        }
    }

    public void C(Xk xk2) {
        if (this.qA != null && xk2 != null && this.qA.k(xk2) != null && bKz.a(this.qA.k(xk2).alW().akD()) && xk2.getX() == 110 && xk2.getY() == 121 && xk2.getZ() == 91) {
            this.bKP = 0;
            this.bKO.clear();
            return;
        }
        if (this.bKQ == c.PLAYER_PHASE && this.qA != null && xk2 != null && this.qA.k(xk2) != null && bKz.a(this.qA.k(xk2).alW().akD())) {
            if (this.bKP >= this.bKO.size()) {
                return;
            }
            Xk xk3 = this.bKO.get(this.bKP);
            Xk xk4 = xk2.M(1, 0, 0);
            if (xk4.getX() == xk3.getX() && xk4.getY() == xk3.getY() && xk4.getZ() == xk3.getZ()) {
                this.bKP = (short)(this.bKP + 1);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void gt(int n2) {
        Object object = this.lock;
        synchronized (object) {
            if (!this.bKW && this.bKS != null && n2 == this.bKS[this.currentIndex] && this.currentIndex > this.bKS.length - 1) {
                this.bKW = true;
            }
        }
    }

    private void a(Vector3d vector3d, String string) {
        db.iW.aes();
        Vector3d vector3d2 = bi.l(db.ja.afe());
        db.iW.b((Vector3dc)vector3d2.negate());
        db.iW.z(vector3d.x + 1.0, vector3d.y + 0.6, vector3d.z + 0.5);
        db.iW.adX();
        if (!db.getInstance().fr().is1_17AndUp()) {
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        }
        float f2 = 1.6f;
        float f3 = f2 * 0.016666668f;
        Vw vw2 = db.minecraft.getRenderManager();
        Vt vt2 = db.minecraft.UO();
        float f4 = -vw2.getPlayerViewY();
        float f5 = vw2.getPlayerViewX();
        int n2 = db.minecraft.UO().cq(string) / 2;
        db.iW.A(f4, 0.0f, 1.0f, 0.0f);
        db.iW.A(f5, 1.0f, 0.0f, 0.0f);
        db.iW.r(-f3, -f3, -f3);
        db.iW.adZ();
        db.iW.adW();
        db.iW.n(770, 771, 1, 0);
        vt2.a(string, -n2, 0, db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().terminalSolverArrowPuzzleTextColor, false, true);
        db.iW.aea();
        db.iW.adY();
        db.iW.aet();
    }

    private void a(Xk xk2, int n2) {
        Vector3d vector3d = bi.l(db.ja.afe());
        db.iW.aes();
        db.iW.b((Vector3dc)vector3d.negate());
        db.iW.aen();
        db.iW.adZ();
        db.iW.adS();
        db.iW.n(770, 771, 1, 0);
        Vector3d vector3d2 = new Vector3d((double)xk2.getX(), (double)xk2.getY() + 0.25, (double)xk2.getZ());
        Vector3d vector3d3 = new Vector3d((double)xk2.getX(), (double)xk2.getY() + 0.75, (double)xk2.getZ());
        if (this.bKT == d.ARROWS) {
            vector3d2.add(1.25, 0.0, 0.75);
            vector3d3.add(1.0, 0.0, 0.25);
        } else {
            vector3d2.add(0.0, 0.0, 0.75);
            vector3d3.add(-0.25, 0.0, 0.25);
        }
        switch (n2) {
            case -1: {
                W.a(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().terminalSolverIndicatorColor.Ay());
                break;
            }
            case 0: {
                W.bindHexColorRGBA(-1727987968);
                break;
            }
            case 1: {
                W.bindHexColorRGBA(0x66FFFF00);
                break;
            }
            default: {
                W.bindHexColorRGBA(0x33FF0000);
            }
        }
        this.c((Vector3dc)vector3d2, (Vector3dc)vector3d3);
        db.iW.aem();
        db.iW.aea();
        db.iW.adT();
        db.iW.aet();
    }

    private void c(Vector3dc vector3dc, Vector3dc vector3dc2) {
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3dc2.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        wf2.A(vector3dc.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        wf2.A(vector3dc.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        wf2.A(vector3dc.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc.y(), vector3dc.z()).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3dc.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        wf2.A(vector3dc.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3dc.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        wf2.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc.y(), vector3dc.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3dc2.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc.y(), vector3dc.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        wf2.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        wf2.A(vector3dc.x(), vector3dc.y(), vector3dc2.z()).endVertex();
        wf2.A(vector3dc.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        wf2.A(vector3dc.x(), vector3dc2.y(), vector3dc.z()).endVertex();
        wf2.RH();
    }

    private b a(Yc yc2, UI uI2, Xk xk2) {
        Vg vg2 = uI2.Xb();
        if (bKA.a(vg2.kC())) {
            switch (uI2.Xc()) {
                case NORTH: {
                    xk2 = xk2.M(0, 0, 1);
                    break;
                }
                case SOUTH: {
                    xk2 = xk2.M(0, 0, -1);
                    break;
                }
                case WEST: {
                    xk2 = xk2.M(1, 0, 0);
                    break;
                }
                case EAST: {
                    xk2 = xk2.M(-1, 0, 0);
                }
            }
            if (yc2.k(xk2).alW().akD().a(bKy)) {
                return b.ARROW_TRUE;
            }
            return b.ARROW_FALSE;
        }
        if (vg2.aaI() == 14) {
            return b.GREEN_WOOL;
        }
        if (vg2.aaI() == 5) {
            return b.RED_WOOL;
        }
        return null;
    }

    private static class a {
        public final UI bLb;
        public final Xk bLc;
        public final b bLd;
        public final Vector2i bLe;
        public int bLf;
        public int bLg;
        public long bLh;

        public a(UI uI2, Xk xk2, b b2, Vector2i vector2i) {
            this.bLb = uI2;
            this.bLc = xk2;
            this.bLd = b2;
            this.bLe = vector2i;
        }

        public int aUS() {
            if (this.bLb == null) {
                return -1;
            }
            int n2 = this.bLf - this.aUU();
            if (n2 < 0) {
                n2 += 8;
            }
            return n2;
        }

        public boolean aUT() {
            if (this.bLb == null) {
                return false;
            }
            if (this.aUS() == 0) {
                return true;
            }
            this.bLg = (this.aUU() + 1) % 8;
            this.bLh = System.currentTimeMillis();
            return false;
        }

        private int aUU() {
            if (System.currentTimeMillis() - this.bLh < 500L) {
                return this.bLg;
            }
            return this.bLb.Xd();
        }
    }

    public static enum d {
        SIMON_SAYS,
        ARROWS,
        CORRECT_PANES,
        TIMING,
        NONE;

    }

    private static enum c {
        PLAYER_PHASE,
        SIMON_PHASE,
        NONE;

    }

    private static enum b {
        RED_WOOL,
        GREEN_WOOL,
        ARROW_TRUE,
        ARROW_FALSE,
        NONE;

    }
}

