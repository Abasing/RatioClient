/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Wf;
import net.badlion.a.XH;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aj;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class ai {
    private static final int bJY = 3;
    private static final int bJZ = 19;
    private static final int bKa = 9;
    private final transient Wf ja;
    private transient boolean bKb = false;
    private transient boolean bKc = false;
    private transient Xe bKd;
    private transient Xk bKe;
    private transient Xk bKf;
    private transient List<b> bKg = new ArrayList<b>();
    private final transient Color lineColor = Color.RED;
    private final transient Color bKh = Color.GREEN;
    private transient UI bKi;
    private transient boolean bKj = false;
    private transient int adj = 0;

    public ai() {
        this.ja = db.ja;
    }

    public void run() {
        if (++this.adj % 20 != 0) {
            return;
        }
        this.adj = 0;
        UP uP2 = db.minecraft.UP();
        Yc yc2 = db.minecraft.kA();
        if (uP2 != null && yc2 != null) {
            db.jp.l(() -> {
                this.bKb = this.bKc;
                boolean bl2 = false;
                ArrayList<UI> arrayList = new ArrayList<UI>();
                ArrayList<UI> arrayList2 = new ArrayList<UI>();
                Object object = yc2.e(uP2.lO() - 25.0, 67.0, uP2.lQ() - 25.0, uP2.lO() + 25.0, 68.0, uP2.lQ() + 25.0).iterator();
                while (object.hasNext()) {
                    UI uI2 = object.next();
                    if (uI2.WV()) {
                        arrayList.add(uI2);
                        continue;
                    }
                    if (!uI2.WW()) continue;
                    arrayList2.add(uI2);
                }
                if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                    this.bKi = object = (UI)arrayList.get(0);
                    this.bKf = new XH((int)Math.floor(object.lO()), 67, (int)Math.floor(object.lQ()));
                    for (UI uI3 : arrayList2) {
                        if (!this.R(uI3)) continue;
                        Iterable<XH> iterable = XH.b(new XH((int)uP2.lO() - 27, 67, (int)uP2.lQ() - 27), new XH((int)uP2.lO() + 27, 67, (int)uP2.lQ() + 27));
                        for (Xk xk2 : iterable) {
                            int n2;
                            Xk xk3 = xk2.M(0, 2, 0);
                            if (!yc2.k(xk2).alW().afN() || !yc2.k(xk3).alW().akD().aar()) continue;
                            bl2 = true;
                            this.bKc = true;
                            if (this.bKb) continue;
                            this.bKe = xk2;
                            b b2 = null;
                            this.bKd = yc2.k(xk3).kD();
                            char[][] cArray = new char[19][19];
                            switch (this.bKd) {
                                case NORTH: {
                                    XH xH2;
                                    int n3;
                                    int n4;
                                    int n5 = this.bKe.getZ() + 3;
                                    for (n2 = 0; n2 < 19; ++n2) {
                                        n4 = this.bKe.getX() - 9;
                                        for (n3 = 0; n3 < 19; ++n3) {
                                            xH2 = new XH(n4, 67, n5);
                                            if (!yc2.k(xH2).alW().akK()) {
                                                cArray[n2][n3] = 88;
                                            } else if (this.bKf.getX() == xH2.getX() && this.bKf.getZ() == xH2.getZ()) {
                                                b2 = new b(n2, n3, null);
                                            }
                                            ++n4;
                                        }
                                        ++n5;
                                    }
                                    break;
                                }
                                case EAST: {
                                    XH xH2;
                                    int n3;
                                    int n4;
                                    int n6 = this.bKe.getX() - 3;
                                    for (n2 = 0; n2 < 19; ++n2) {
                                        n4 = this.bKe.getZ() - 9;
                                        for (n3 = 0; n3 < 19; ++n3) {
                                            xH2 = new XH(n6, 67, n4);
                                            if (!yc2.k(xH2).alW().akK()) {
                                                cArray[n2][n3] = 88;
                                            } else if (this.bKf.getX() == xH2.getX() && this.bKf.getZ() == xH2.getZ()) {
                                                b2 = new b(n2, n3, null);
                                            }
                                            ++n4;
                                        }
                                        --n6;
                                    }
                                    break;
                                }
                                case SOUTH: {
                                    XH xH2;
                                    int n3;
                                    int n4;
                                    int n7 = this.bKe.getZ() - 3;
                                    for (n2 = 0; n2 < 19; ++n2) {
                                        n4 = this.bKe.getX() + 9;
                                        for (n3 = 0; n3 < 19; ++n3) {
                                            xH2 = new XH(n4, 67, n7);
                                            if (!yc2.k(xH2).alW().akK()) {
                                                cArray[n2][n3] = 88;
                                            } else if (this.bKf.getX() == xH2.getX() && this.bKf.getZ() == xH2.getZ()) {
                                                b2 = new b(n2, n3, null);
                                            }
                                            --n4;
                                        }
                                        --n7;
                                    }
                                    break;
                                }
                                case WEST: {
                                    XH xH2;
                                    int n3;
                                    int n4;
                                    int n8 = this.bKe.getX() + 3;
                                    for (n2 = 0; n2 < 19; ++n2) {
                                        n4 = this.bKe.getZ() + 9;
                                        for (n3 = 0; n3 < 19; ++n3) {
                                            xH2 = new XH(n8, 67, n4);
                                            if (!yc2.k(xH2).alW().akK()) {
                                                cArray[n2][n3] = 88;
                                            } else if (this.bKf.getX() == xH2.getX() && this.bKf.getZ() == xH2.getZ()) {
                                                b2 = new b(n2, n3, null);
                                            }
                                            --n4;
                                        }
                                        ++n8;
                                    }
                                    break;
                                }
                            }
                            ArrayList<b> arrayList3 = new ArrayList<b>();
                            for (n2 = 0; n2 < 19; ++n2) {
                                if (cArray[0][n2] == 'X') continue;
                                arrayList3.add(new b(0, n2, null));
                            }
                            if (b2 == null) continue;
                            this.bKg = this.a(cArray, b2, arrayList3);
                        }
                    }
                }
                if (!bl2) {
                    this.reset();
                }
            });
        }
    }

    private boolean R(UI uI2) {
        return uI2.WX().ZZ() && Math.abs(uI2.lO() - (double)this.bKf.getX()) < 1.0 && Math.abs(uI2.lQ() - (double)this.bKf.getZ()) < 1.0;
    }

    public void reset() {
        this.bKc = false;
        this.bKe = null;
        this.bKd = null;
        this.bKb = false;
        if (this.bKg != null) {
            this.bKg.clear();
        }
    }

    public void render() {
        if (this.bKg == null || this.bKg.isEmpty()) {
            this.bKc = false;
            return;
        }
        this.bKj = false;
        for (int i2 = 0; i2 < this.bKg.size() - 1; ++i2) {
            Vector3d vector3d = null;
            Vector3d vector3d2 = null;
            b b2 = this.bKg.get(i2);
            b b3 = this.bKg.get(i2 + 1);
            switch (this.bKd) {
                case NORTH: {
                    vector3d = bi.Z((double)this.bKe.getX() - 8.5 + (double)b2.column, 67.5, (double)this.bKe.getZ() + 3.5 + (double)b2.row);
                    vector3d2 = bi.Z((double)this.bKe.getX() - 8.5 + (double)b3.column, 67.5, (double)this.bKe.getZ() + 3.5 + (double)b3.row);
                    break;
                }
                case EAST: {
                    vector3d = bi.Z((double)this.bKe.getX() - 2.5 - (double)b2.row, 67.5, (double)this.bKe.getZ() - 8.5 + (double)b2.column);
                    vector3d2 = bi.Z((double)this.bKe.getX() - 2.5 - (double)this.bKg.get((int)(i2 + 1)).row, 67.5, (double)this.bKe.getZ() - 8.5 + (double)b3.column);
                    break;
                }
                case SOUTH: {
                    vector3d = bi.Z((double)this.bKe.getX() + 9.5 - (double)b2.column, 67.5, (double)this.bKe.getZ() - 2.5 - (double)b2.row);
                    vector3d2 = bi.Z((double)this.bKe.getX() + 9.5 - (double)this.bKg.get((int)(i2 + 1)).column, 67.5, (double)this.bKe.getZ() - 2.5 - (double)b3.row);
                    break;
                }
                case WEST: {
                    vector3d = bi.Z((double)this.bKe.getX() + 3.5 + (double)b2.row, 67.5, (double)this.bKe.getZ() + 9.5 - (double)b2.column);
                    vector3d2 = bi.Z((double)this.bKe.getX() + 3.5 + (double)b3.row, 67.5, (double)this.bKe.getZ() + 9.5 - (double)b3.column);
                }
            }
            if (this.a((Vector3dc)vector3d, (Vector3dc)vector3d2, i2)) continue;
            this.a((Vector3dc)vector3d, (Vector3dc)vector3d2, b2.bKl ? this.bKh : this.lineColor, 5, true);
        }
        if (!this.bKj && this.bKi.lO() == this.bKi.Xu() && this.bKi.lQ() == this.bKi.Xw()) {
            this.reset();
            return;
        }
    }

    private boolean a(Vector3dc vector3dc, Vector3dc vector3dc2, int n2) {
        if (this.b(vector3dc, vector3dc2)) {
            this.bKj = true;
        }
        if (Math.floor(this.bKi.lO()) == Math.floor(vector3dc.x()) && Math.floor(this.bKi.lQ()) == Math.floor(vector3dc.z())) {
            this.bKg.get((int)n2).bKl = true;
        } else if (Math.floor(this.bKi.lO()) == Math.floor(vector3dc2.x()) && Math.floor(this.bKi.lQ()) == Math.floor(vector3dc2.z())) {
            this.bKg.remove(n2);
            return true;
        }
        return false;
    }

    private boolean b(Vector3dc vector3dc, Vector3dc vector3dc2) {
        if (vector3dc.x() > vector3dc2.x()) {
            return this.bKi.lO() >= vector3dc2.x() && this.bKi.lO() <= vector3dc.x() && this.bKi.lQ() == vector3dc.z();
        }
        if (vector3dc.x() < vector3dc2.x()) {
            return this.bKi.lO() <= vector3dc2.x() && this.bKi.lO() >= vector3dc.x() && this.bKi.lQ() == vector3dc.z();
        }
        if (vector3dc.z() > vector3dc2.z()) {
            return this.bKi.lQ() <= vector3dc.z() && this.bKi.lQ() >= vector3dc2.z() && this.bKi.lO() == vector3dc.x();
        }
        if (vector3dc.z() < vector3dc2.z()) {
            return this.bKi.lQ() >= vector3dc.z() && this.bKi.lQ() <= vector3dc2.z() && this.bKi.lO() == vector3dc.x();
        }
        return false;
    }

    private void a(Vector3dc vector3dc, Vector3dc vector3dc2, Color color, int n2, boolean bl2) {
        Vector3d vector3d = bi.l(db.ja.afe());
        db.iW.aes();
        db.iW.b((Vector3dc)vector3d.negate());
        db.iW.aen();
        db.iW.adS();
        db.iW.aea();
        db.iW.n(770, 771, 1, 0);
        GL11.glLineWidth((float)n2);
        if (!bl2) {
            GL11.glDisable((int)2929);
            db.iW.dM(false);
        }
        db.iW.color((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, (float)color.getAlpha() / 255.0f);
        this.ja.a(3, Wf.a.POSITION);
        this.ja.A(vector3dc.x(), vector3dc.y(), vector3dc.z()).endVertex();
        this.ja.A(vector3dc2.x(), vector3dc2.y(), vector3dc2.z()).endVertex();
        this.ja.RH();
        if (!bl2) {
            GL11.glEnable((int)2929);
            db.iW.dM(true);
        }
        db.iW.adZ();
        db.iW.adT();
        db.iW.aem();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aet();
    }

    private List<b> a(char[][] cArray, b b2, List<b> list) {
        HashMap<b, b> hashMap = new HashMap<b, b>();
        LinkedList<b> linkedList = new LinkedList<b>();
        hashMap.put(b2, null);
        linkedList.add(b2);
        while (!linkedList.isEmpty() && linkedList.size() <= 1000000) {
            b b3 = (b)linkedList.poll();
            for (a a2 : a.values()) {
                b b4 = this.a(cArray, b3, a2);
                if (hashMap.containsKey(b4) || b4 == null) continue;
                linkedList.add(b4);
                hashMap.put(b4, b3);
                for (b b5 : list) {
                    if (b4.column != b5.column) continue;
                    ArrayList<b> arrayList = new ArrayList<b>();
                    b b6 = b4;
                    arrayList.add(new b(0, b4.column, null));
                    while (b6 != null) {
                        arrayList.add(0, b6);
                        b6 = (b)hashMap.get(b6);
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    private b a(char[][] cArray, b b2, a a2) {
        switch (a2) {
            case UP: {
                for (int i2 = b2.row; i2 >= 0; --i2) {
                    if (cArray[i2][b2.column] != 'X') continue;
                    return new b(i2 + 1, b2.column, null);
                }
                return new b(0, b2.column, null);
            }
            case DOWN: {
                for (int i3 = b2.row; i3 <= 18; ++i3) {
                    if (cArray[i3][b2.column] != 'X') continue;
                    return new b(i3 - 1, b2.column, null);
                }
                return new b(cArray.length, b2.column, null);
            }
            case LEFT: {
                for (int i4 = b2.column; i4 >= 0; --i4) {
                    if (cArray[b2.row][i4] != 'X') continue;
                    return new b(b2.row, i4 + 1, null);
                }
                return new b(b2.row, 0, null);
            }
            case RIGHT: {
                for (int i5 = b2.column; i5 <= 18; ++i5) {
                    if (cArray[b2.row][i5] != 'X') continue;
                    return new b(b2.row, i5 - 1, null);
                }
                return new b(b2.row, 18, null);
            }
        }
        return null;
    }

    private static class b {
        public int row;
        public int column;
        public boolean bKl = false;

        private b(int n2, int n3) {
            this.row = n2;
            this.column = n3;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            b b2 = (b)object;
            return this.row == b2.row && this.column == b2.column && this.bKl == b2.bKl;
        }

        public int hashCode() {
            return Objects.hash(this.row, this.column, this.bKl);
        }

        /* synthetic */ b(int n2, int n3, aj aj2) {
            this(n2, n3);
        }
    }

    private static enum a {
        UP,
        DOWN,
        LEFT,
        RIGHT;

    }
}

