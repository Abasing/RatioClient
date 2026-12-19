/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.Wf;
import net.badlion.a.aCL;
import net.badlion.a.aCN;
import net.badlion.a.aCU;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.clientcommon.util.W;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LH {
    private static final Logger LOGGER = LogManager.getLogger(LH.class);
    private static final boolean asy = db.getInstance().fr().is1_17AndUp();
    private static float[] asz;
    private static int asA;
    private static UUID asB;
    private static float asC;
    private static boolean asD;

    public static void bC(float f2) {
        asC = f2;
        asD = true;
    }

    public static void Mo() {
        asC = 1.0f;
        asD = false;
    }

    public static int a(float[] fArray, int n2, float f2, float f3, float f4, float f5, float f6, aCL aCL2) {
        asz = fArray;
        asA = n2;
        LH.a(f2, f3, f4, f5, f6, aCL2);
        asz = null;
        return asA;
    }

    public static void a(UUID uUID, int n2, int n3, int n4, int n5) {
        List<aCU> list;
        if (!db.getInstance().getWrapper().getActiveModProfile().getNameTags().awP()) {
            return;
        }
        if (uUID == null) {
            uUID = asB;
        }
        if ((list = db.getInstance().eY().a(uUID, aNH.INSIDER_NAMETAG_BORDER)) == null || list.size() == 0) {
            return;
        }
        aCU aCU2 = list.get(0);
        if (aCU2 != null && aCU2.isActive()) {
            db.iW.dg(7425);
            LH.a(n2, n3, n4, n5, list.get(0).brz());
            db.iW.dg(7424);
        }
    }

    public static void a(int n2, int n3, int n4, int n5, aCL aCL2) {
        if (aCL2 == null) {
            return;
        }
        aCL2.hK((n3 + n5 - n2 - n4) * 2);
        db.iW.aen();
        if (aCL2.bqO() == aCL.a.GRADIENT) {
            db.iW.dg(7425);
        }
        Wf wf2 = db.ja;
        wf2.a(7, asy ? Wf.a.POSITION_COLOR_FOG : Wf.a.POSITION_COLOR);
        LH.a((float)n2, (float)n3, (float)n4, (float)n5, 1.0f, aCL2);
        wf2.RH();
        if (aCL2.bqO() == aCL.a.GRADIENT) {
            db.iW.dg(7424);
        }
    }

    private static void a(float f2, float f3, float f4, float f5, float f6, aCL aCL2) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getNameTags().awP()) {
            return;
        }
        b b2 = new b(aCL2);
        if (aCL2.bqO() != aCL.a.MOD_COLOR) {
            int n2 = aCL2.bqJ();
            float f7 = aCL2.bqK();
            if (aCL2.bqR() == aCL.b.DIAGONAL) {
                b2.bC(n2);
                b2.asH = f7;
                LH.a(f2 - 1.0f, f4 - 1.0f, f3 - f2 + 1.0f, f6, a.RIGHT, b2);
                LH.a(f3 + 0.0f, f4 - 1.0f, f5 - f4 + 1.0f, f6, a.DOWN, b2);
                b2.bC(n2);
                b2.asH = f7;
                LH.a(f2 - 1.0f, f4 + 0.0f, f5 - f4 + 1.0f, f6, a.DOWN, b2);
                LH.a(f2 + 0.0f, f5 + 0.0f, f3 - f2 + 1.0f, f6, a.RIGHT, b2);
            } else {
                b2.bC(n2);
                b2.asH = f7;
                LH.a(f2 - 1.0f, f4 - 1.0f, f3 - f2 + 1.0f, f6, a.RIGHT, b2);
                LH.a(f3 + 0.0f, f4 - 1.0f, f5 - f4 + 1.0f, f6, a.DOWN, b2);
                LH.a(f3 + 1.0f, f5 + 0.0f, f3 - f2 + 1.0f, f6, a.LEFT, b2);
                LH.a(f2 - 1.0f, f5 + 1.0f, f5 - f4 + 1.0f, f6, a.UP, b2);
            }
        } else {
            aCN aCN2 = b2.getColor();
            LH.a(f2 - 1.0f, f4 - 1.0f, f3 + 0.0f, f4 - 1.0f, f6, a.UP, aCN2, aCN2);
            LH.a(f2 + 0.0f, f5 + 0.0f, f3 + 1.0f, f5 + 0.0f, f6, a.UP, aCN2, aCN2);
            LH.a(f2 - 1.0f, f4 + 0.0f, f2 - 1.0f, f5 + 1.0f, f6, a.UP, aCN2, aCN2);
            LH.a(f3 + 0.0f, f4 - 1.0f, f3 + 0.0f, f5 + 0.0f, f6, a.UP, aCN2, aCN2);
        }
    }

    private static void a(float f2, float f3, float f4, float f5, a a2, b b2) {
        float f6 = f2;
        float f7 = f3;
        float f8 = b2.asF.bqP();
        boolean bl2 = true;
        while (bl2) {
            if (b2.asH <= 0.0f) {
                b2.asH = f8;
                b2.Mr();
            }
            float f9 = f6 + (float)a2.dx * b2.asH;
            float f10 = f7 + (float)a2.dy * b2.asH;
            f4 -= b2.asH;
            b2.asH = f8;
            if (f4 < 0.0f) {
                b2.asH = -f4;
                f9 += (float)a2.dx * f4;
                f10 += (float)a2.dy * f4;
                bl2 = false;
            }
            aCN aCN2 = b2.asF.bqO() == aCL.a.GRADIENT ? b2.Mq() : b2.getColor();
            LH.a(f6, f7, f9, f10, f5, a2, b2.getColor(), aCN2);
            if (bl2) {
                b2.Mr();
            }
            f6 = f9;
            f7 = f10;
        }
        if (b2.asF.bqO() == aCL.a.GRADIENT) {
            b2.Mr();
        }
    }

    private static void a(float f2, float f3, float f4, float f5, float f6, a a2, aCN aCN2, aCN aCN3) {
        aCN aCN4;
        aCN aCN5;
        aCN aCN6;
        aCN aCN7;
        float f7;
        if (f4 < f2) {
            f7 = f2;
            f2 = f4;
            f4 = f7;
        }
        if (f5 < f3) {
            f7 = f3;
            f3 = f5;
            f5 = f7;
        }
        if (f2 == f4) {
            f4 += 1.0f;
        } else {
            f5 += 1.0f;
        }
        f7 = f2 * f6;
        float f8 = f3 * f6;
        float f9 = f4 * f6;
        float f10 = f5 * f6;
        switch (a2) {
            case RIGHT: {
                aCN6 = aCN7 = aCN3;
                aCN4 = aCN5 = aCN2;
                break;
            }
            case DOWN: {
                aCN6 = aCN4 = aCN3;
                aCN7 = aCN5 = aCN2;
                break;
            }
            case LEFT: {
                aCN4 = aCN5 = aCN3;
                aCN6 = aCN7 = aCN2;
                break;
            }
            default: {
                aCN7 = aCN5 = aCN3;
                aCN6 = aCN4 = aCN2;
            }
        }
        int n2 = 0;
        n2 = LH.a(n2, f7, f8, aCN6.Z(f2, f3));
        n2 = LH.a(n2, f7, f10, aCN7.Z(f2, f5));
        n2 = LH.a(n2, f9, f10, aCN5.Z(f4, f5));
        n2 = LH.a(n2, f9, f8, aCN4.Z(f4, f3));
        ++asA;
    }

    private static int a(int n2, float f2, float f3, int n3) {
        float f4 = (float)W.getRed(n3) / 255.0f;
        float f5 = (float)W.getGreen(n3) / 255.0f;
        float f6 = (float)W.getBlue(n3) / 255.0f;
        float f7 = (float)W.getAlpha(n3) / 255.0f;
        if (asD) {
            f7 = asC;
        }
        return LH.a(n2, f2, f3, f4, f5, f6, f7);
    }

    private static int a(int n2, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (asz != null) {
            try {
                LH.asz[n2++ + LH.asA * 28] = f2;
                LH.asz[n2++ + LH.asA * 28] = f3;
                LH.asz[n2++ + LH.asA * 28] = 0.0f;
                LH.asz[n2++ + LH.asA * 28] = 0.0f;
                LH.asz[n2++ + LH.asA * 28] = -0.5f;
                LH.asz[n2++ + LH.asA * 28] = -0.5f;
                int n3 = (int)(f4 * 255.0f);
                int n4 = (int)(f5 * 255.0f);
                int n5 = (int)(f6 * 255.0f);
                int n6 = (int)(f7 * 255.0f);
                int n7 = n6 << 24 | n5 << 16 | n4 << 8 | n3;
                LH.asz[n2++ + LH.asA * 28] = Float.intBitsToFloat(n7);
            }
            catch (Exception exception) {
                LOGGER.error("Nametag border index out of bounds: " + (n2++ + asA * 40) + "/" + asz.length);
            }
        } else {
            db.ja.A(f2, f3, 0.0).B(f4, f5, f6, f7).endVertex();
        }
        return n2;
    }

    public static void f(UUID uUID) {
        asB = uUID;
    }

    public static boolean g(UUID uUID) {
        if (uUID == null) {
            return false;
        }
        List<aCU> list = db.getInstance().eY().a(uUID, aNH.INSIDER_NAMETAG_BORDER);
        return list != null && !list.isEmpty();
    }

    public static UUID Mp() {
        return asB;
    }

    private static class b {
        public final aCL asF;
        private int currentIndex;
        private int asG;
        public float asH;

        public b(aCL aCL2) {
            this.asF = aCL2;
        }

        public aCN getColor() {
            return this.asF.bqQ().get(this.currentIndex);
        }

        public aCN Mq() {
            return this.asF.bqQ().get(this.asG);
        }

        public void bC(int n2) {
            int n3 = this.asF.bqQ().size();
            this.currentIndex = n2;
            this.asG = (n3 + n2 - 1) % n3;
        }

        public void Mr() {
            this.asG = this.currentIndex;
            this.currentIndex = (this.currentIndex + 1) % this.asF.bqQ().size();
        }
    }

    private static enum a {
        UP(0, -1),
        DOWN(0, 1),
        LEFT(-1, 0),
        RIGHT(1, 0);

        public final int dx;
        public final int dy;

        private a(int n3, int n4) {
            this.dx = n3;
            this.dy = n4;
        }
    }
}

