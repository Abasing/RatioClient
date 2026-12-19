/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Wf;
import net.badlion.a.XH;
import net.badlion.a.XW;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Yk;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.at;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class as {
    private static final int bLi = 9;
    private static final int bLj = 3;
    private static final int bLk = 3;
    private static final int bLl = 6;
    private static final int bLm = 72;
    private static final int bLn = 114;
    private static final int bLo = 33;
    private transient Vector3d bLp;
    private transient Vector3d bLq;
    private transient int axv = 0;
    private transient int bLr = 1;
    private transient Xe bLs;
    private transient boolean bBj = false;
    private transient Xk bLt;
    private transient char[][] bLu = new char[3][3];

    public void run() {
        if (++this.axv % 20 != 0) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        Yc yc2 = db.minecraft.kA();
        if (uP2 == null || yc2 == null) {
            return;
        }
        List<UI> list = this.a(yc2, (Vector3dc)uP2.Zm());
        if (list.isEmpty()) {
            if (this.bLs != null) {
                this.reset();
            }
            return;
        }
        if (list.size() == 9) {
            return;
        }
        if (this.gu(list.size())) {
            boolean bl2 = false;
            for (UI uI2 : list) {
                Vg vg2 = uI2.Xb();
                Yk yk2 = vg2.aba();
                this.bLs = uI2.Xc();
                if (this.bLs != null && (uI2.Xc() == Xe.SOUTH || uI2.Xc() == Xe.WEST)) {
                    this.bLr = -1;
                }
                bl2 = this.ag(uI2.lO());
                int n2 = this.a(yc2, uI2, bl2);
                int n3 = this.T(uI2);
                if (n2 == -1 || n3 == -1) {
                    return;
                }
                this.bLu[n3][n2] = this.c(yk2);
            }
            int n4 = this.aRc() - 1;
            if (this.bLt != null) {
                double d2 = bl2 ? (double)(this.bLt.getX() - this.bLr * (n4 % 3)) : (double)this.bLt.getX();
                double d3 = 72.0 - Math.floor(n4 / 3);
                double d4 = !bl2 ? (double)(this.bLt.getZ() - this.bLr * (n4 % 3)) : (double)this.bLt.getZ();
                switch (this.bLs) {
                    case NORTH: {
                        d4 += 0.5;
                        break;
                    }
                    case EAST: {
                        d2 -= 0.5;
                        break;
                    }
                    case WEST: {
                        d2 += 0.5;
                        break;
                    }
                    case SOUTH: {
                        d4 -= 0.5;
                    }
                }
                this.bLp = new Vector3d(d2 + 0.15, d3 + 0.15, d4 + 0.15);
                this.bLq = new Vector3d(d2 + 0.85, d3 + 0.85, d4 + 0.85);
                this.bBj = true;
            }
        } else {
            this.bBj = false;
        }
    }

    private char c(Yk yk2) {
        int n2 = yk2.eb(8256);
        if (n2 == 114) {
            return 'X';
        }
        if (n2 == 33) {
            return 'O';
        }
        return '\u0000';
    }

    private boolean ag(double d2) {
        return d2 % 0.5 == 0.0;
    }

    private int a(Yc yc2, UI uI2, boolean bl2) {
        XH xH2 = new XH((int)Math.floor(uI2.lO()), (int)uI2.lP(), (int)Math.floor(uI2.lQ()));
        for (int i2 = 2; i2 >= 0; --i2) {
            Xk xk2 = bl2 ? xH2.M(this.bLr * i2, 0, 0) : xH2.M(0, 0, this.bLr * i2);
            XW xW2 = yc2.k(xk2).alW();
            if (!xW2.akK() && !db.minecraft.UW().b(UX.STONE_BUTTON).kC().a(xW2.akD())) continue;
            this.bLt = xk2;
            return i2;
        }
        return -1;
    }

    private int T(UI uI2) {
        for (int i2 = 0; i2 < 3; ++i2) {
            if (uI2.lP() != (double)(72 - i2) + 0.5) continue;
            return i2;
        }
        return -1;
    }

    private boolean gu(int n2) {
        return n2 != 9 && n2 % 2 == 1;
    }

    public void reset() {
        this.bLu = new char[3][3];
        this.bLs = null;
        this.bBj = false;
    }

    private List<UI> a(Yc yc2, Vector3dc vector3dc) {
        List<UI> list = yc2.e(vector3dc.x() - 6.0, vector3dc.y() - 6.0, vector3dc.z() - 6.0, vector3dc.x() + 6.0, vector3dc.y() + 6.0, vector3dc.z() + 6.0);
        ArrayList<UI> arrayList = new ArrayList<UI>();
        for (UI uI2 : list) {
            Yk yk2;
            Vg vg2;
            if (!uI2.Xa() || (vg2 = uI2.Xb()) == null || !vg2.kC().aau() || (yk2 = vg2.aba()) == null) continue;
            arrayList.add(uI2);
        }
        return arrayList;
    }

    public void render() {
        if (!this.bBj || this.bLp == null || this.bLq == null) {
            return;
        }
        Vector3d vector3d = bi.l(db.ja.afe());
        db.iW.aes();
        db.iW.b((Vector3dc)vector3d.negate());
        db.iW.aen();
        db.iW.adZ();
        db.iW.adS();
        db.iW.n(770, 771, 1, 0);
        GL11.glLineWidth((float)2.0f);
        this.c(this.bLp, this.bLq);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aem();
        db.iW.aea();
        db.iW.adT();
        db.iW.aet();
    }

    private void c(Vector3d vector3d, Vector3d vector3d2) {
        W.a(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().tictactoeIndicatorColor.Ay());
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3d2.x, vector3d.y, vector3d2.z).endVertex();
        wf2.A(vector3d2.x, vector3d2.y, vector3d2.z).endVertex();
        wf2.A(vector3d.x, vector3d2.y, vector3d2.z).endVertex();
        wf2.A(vector3d.x, vector3d.y, vector3d2.z).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3d.x, vector3d.y, vector3d.z).endVertex();
        wf2.A(vector3d.x, vector3d2.y, vector3d.z).endVertex();
        wf2.A(vector3d2.x, vector3d2.y, vector3d.z).endVertex();
        wf2.A(vector3d2.x, vector3d.y, vector3d.z).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3d.x, vector3d2.y, vector3d.z).endVertex();
        wf2.A(vector3d.x, vector3d2.y, vector3d2.z).endVertex();
        wf2.A(vector3d2.x, vector3d2.y, vector3d2.z).endVertex();
        wf2.A(vector3d2.x, vector3d2.y, vector3d.z).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3d.x, vector3d.y, vector3d2.z).endVertex();
        wf2.A(vector3d.x, vector3d.y, vector3d.z).endVertex();
        wf2.A(vector3d2.x, vector3d.y, vector3d.z).endVertex();
        wf2.A(vector3d2.x, vector3d.y, vector3d2.z).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3d2.x, vector3d.y, vector3d2.z).endVertex();
        wf2.A(vector3d2.x, vector3d.y, vector3d.z).endVertex();
        wf2.A(vector3d2.x, vector3d2.y, vector3d.z).endVertex();
        wf2.A(vector3d2.x, vector3d2.y, vector3d2.z).endVertex();
        wf2.RH();
        wf2.a(7, Wf.a.POSITION);
        wf2.A(vector3d.x, vector3d.y, vector3d.z).endVertex();
        wf2.A(vector3d.x, vector3d.y, vector3d2.z).endVertex();
        wf2.A(vector3d.x, vector3d2.y, vector3d2.z).endVertex();
        wf2.A(vector3d.x, vector3d2.y, vector3d.z).endVertex();
        wf2.RH();
    }

    private int aRc() {
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        for (int i2 = 0; i2 < this.bLu.length; ++i2) {
            for (int i3 = 0; i3 < this.bLu[i2].length; ++i3) {
                if (this.bLu[i2][i3] != '\u0000') continue;
                this.bLu[i2][i3] = 79;
                int n2 = this.a(this.bLu, false, 0);
                this.bLu[i2][i3] = '\u0000';
                hashMap.put(i2 * 3 + i3 + 1, n2);
            }
        }
        if (hashMap.isEmpty()) {
            return 0;
        }
        return Collections.max(hashMap.entrySet(), new at(this)).getKey();
    }

    private boolean a(char[][] cArray) {
        char[][] cArray2 = cArray;
        int n2 = cArray2.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            char[] cArray3;
            for (char c2 : cArray3 = cArray2[i2]) {
                if (c2 != '\u0000') continue;
                return true;
            }
        }
        return false;
    }

    private int b(char[][] cArray) {
        int n2;
        for (n2 = 0; n2 < 3; ++n2) {
            if (cArray[n2][0] != cArray[n2][1] || cArray[n2][0] != cArray[n2][2]) continue;
            if (cArray[n2][0] == 'X') {
                return -10;
            }
            if (cArray[n2][0] != 'O') continue;
            return 10;
        }
        for (n2 = 0; n2 < 3; ++n2) {
            if (cArray[0][n2] != cArray[1][n2] || cArray[0][n2] != cArray[2][n2]) continue;
            if (cArray[0][n2] == 'X') {
                return -10;
            }
            if (cArray[0][n2] != 'O') continue;
            return 10;
        }
        if (cArray[0][0] == cArray[1][1] && cArray[0][0] == cArray[2][2]) {
            if (cArray[0][0] == 'X') {
                return -10;
            }
            if (cArray[0][0] == 'O') {
                return 10;
            }
        } else if (cArray[0][2] == cArray[1][1] && cArray[0][2] == cArray[2][0]) {
            if (cArray[0][2] == 'X') {
                return -10;
            }
            if (cArray[0][2] == 'O') {
                return 10;
            }
        }
        return 0;
    }

    private int a(char[][] cArray, boolean bl2, int n2) {
        int n3 = this.b(cArray);
        if (n3 == 10 || n3 == -10) {
            return n3;
        }
        if (!this.a(cArray)) {
            return 0;
        }
        if (bl2) {
            int n4 = -1000;
            for (int i2 = 0; i2 < 3; ++i2) {
                for (int i3 = 0; i3 < 3; ++i3) {
                    if (cArray[i2][i3] != '\u0000') continue;
                    cArray[i2][i3] = 79;
                    n4 = Math.max(n4, this.a(cArray, false, n2 + 1));
                    cArray[i2][i3] = '\u0000';
                }
            }
            return n4;
        }
        int n5 = 1000;
        for (int i4 = 0; i4 < 3; ++i4) {
            for (int i5 = 0; i5 < 3; ++i5) {
                if (cArray[i4][i5] != '\u0000') continue;
                cArray[i4][i5] = 88;
                n5 = Math.min(n5, this.a(cArray, true, n2 + 1));
                cArray[i4][i5] = '\u0000';
            }
        }
        return n5;
    }
}

