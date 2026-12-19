/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Supplier;
import net.badlion.a.UA;
import net.badlion.a.XG;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xx;
import net.badlion.a.Yg;
import net.badlion.a.Yh;
import net.badlion.a.adT;
import net.badlion.a.adV;
import net.badlion.a.adW;
import net.badlion.a.adX;
import net.badlion.a.adZ;
import net.badlion.a.aen;
import net.badlion.a.aep;
import net.badlion.a.aet;
import net.badlion.a.aeu;
import net.badlion.a.db;
import net.badlion.clientcommon.util.W;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aeq {
    private static final Logger LOGGER = LogManager.getLogger(aeq.class);
    private static final Object lock = new Object();
    private static Color aYB;
    private static final Map<XX, Optional<Color>> aYC;
    private static final Map<UA, Map<XX, Optional<Color>>> aYD;
    private static final List<Byte> aYE;
    private static final Color aYF;
    private static final Color aYG;
    public static final int aYH = 382;
    public static final int aYI = -68;
    private final Supplier<Boolean> aYJ;

    public aeq(Supplier<Boolean> supplier) {
        this.aYJ = supplier;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<adZ> a(adW adW2, Executor executor, aen aen2, int n2, int n3) {
        Yh[] yhArray;
        Semaphore semaphore;
        try {
            semaphore = adT.aXq;
            if (!semaphore.tryAcquire(n3, TimeUnit.SECONDS)) throw new adX();
            try {
                yhArray = this.a(adW2.auV(), executor, aen2);
            }
            finally {
                semaphore.release();
            }
        }
        catch (InterruptedException interruptedException) {
            throw new adX();
        }
        if (yhArray == null) return null;
        if (this.aYJ.get().booleanValue()) {
            return null;
        }
        try {
            semaphore = adT.aXp;
            if (!semaphore.tryAcquire(n3, TimeUnit.SECONDS)) throw new adX();
            try {
                byte by2;
                Object object;
                ArrayList<adZ> arrayList;
                Function<Xk, XX> function;
                Function<Xk, Yh> function2;
                aet aet2 = new aet(yhArray, adW2.auV());
                aet2.avc();
                boolean[] blArray = new boolean[1847296];
                boolean[] blArray2 = new boolean[1847296];
                Xx xx2 = db.minecraft.Vr().U(0, 0, 0);
                int n4 = 382;
                while (true) {
                    if (n4 >= -68) {
                    } else {
                        function2 = xk2 -> {
                            int n2 = xk2.getX() & (1 << 4 + adT.aXg) - 1;
                            int n3 = xk2.getZ() & (1 << 4 + adT.aXg) - 1;
                            int n4 = n2 >> 4 & 3;
                            int n5 = n3 >> 4 & 3;
                            return yhArray[n4 * 4 + n5];
                        };
                        Xx xx3 = db.minecraft.Vr().U(0, 0, 0);
                        function = xk2 -> ((Yh)function2.apply((Xk)xk2)).k(xx3.N(xk2.getX() & 0xF, xk2.getY(), xk2.getZ() & 0xF));
                        arrayList = new ArrayList<adZ>();
                        object = aYE.iterator();
                        break;
                    }
                    for (int i2 = 0; i2 < 64; ++i2) {
                        for (int i3 = 0; i3 < 64; ++i3) {
                            int n5 = i2 & (1 << 4 + adT.aXg) - 1;
                            int n6 = XG.O(n4, -68, 382);
                            by2 = i3 & (1 << 4 + adT.aXg) - 1;
                            int n7 = n5 >> 4 & 3;
                            int n8 = by2 >> 4 & 3;
                            int n9 = (n6 - -68 << 8 + (adT.aXg << 1)) + (n5 << 4 + adT.aXg) + by2;
                            Yh yh2 = yhArray[n7 * 4 + n8];
                            XX xX2 = yh2.k(xx2.N(n5 & 0xF, n6, by2 & 0xF));
                            blArray[n9] = this.f(xX2);
                            blArray2[n9] = xX2.amE();
                        }
                    }
                    --n4;
                }
                while (object.hasNext()) {
                    by2 = object.next();
                    if (this.aYJ.get().booleanValue()) {
                        List<adZ> list = null;
                        return list;
                    }
                    if (by2 < n2) continue;
                    arrayList.add(this.a(by2, function, function2, blArray, blArray2, aet2, adW2.auV()));
                }
                object = arrayList;
                return object;
            }
            finally {
                semaphore.release();
            }
        }
        catch (InterruptedException interruptedException) {
            throw new adX();
        }
    }

    private adZ a(byte n2, Function<Xk, XX> function, Function<Xk, Yh> function2, boolean[] blArray, boolean[] blArray2, aet aet2, adV adV2) {
        Xx xx2 = db.minecraft.Vr().U(0, 0, 0);
        adZ adZ2 = new adZ((byte)n2, adV2);
        aeu aeu2 = new aeu();
        aeu aeu3 = new aeu();
        ArrayList<Color> arrayList = new ArrayList<Color>();
        ArrayList<Color> arrayList2 = new ArrayList<Color>();
        ArrayList<Color> arrayList3 = new ArrayList<Color>();
        ArrayList<Color> arrayList4 = new ArrayList<Color>();
        for (int i2 = 382; i2 > -68; i2 -= n2) {
            for (int i3 = 0; i3 < 64; i3 += n2) {
                for (int i4 = 0; i4 < 64; i4 += n2) {
                    Color color;
                    byte by2;
                    byte by3;
                    byte by4;
                    byte by5;
                    byte by6;
                    byte by7;
                    Color color2;
                    int n3;
                    int n4;
                    int n5;
                    Color color3;
                    int n6;
                    boolean bl2 = false;
                    boolean bl3 = false;
                    boolean bl4 = false;
                    boolean bl5 = false;
                    boolean bl6 = false;
                    boolean bl7 = false;
                    if (n2 == 1) {
                        Object object;
                        n6 = this.u(i3, i2, i4);
                        if (!blArray[n6]) {
                            if (!blArray2[n6]) continue;
                            xx2.N(i3, i2, i4);
                            object = function2.apply(xx2);
                            int n7 = this.a((Yh)object, xx2);
                            adZ2.a(i3 + adV2.auO(), i2, i4 + adV2.auP(), n7, n7, n7, aet2.Z(i3, i2 + 1, i4), aet2.Z(i3, i2 - 1, i4), aet2.Z(i3, i2, i4 - 1), aet2.Z(i3, i2, i4 + 1), aet2.Z(i3 + 1, i2, i4), aet2.Z(i3 - 1, i2, i4), i2 + n2 > 382 || !blArray2[this.u(i3, i2 + n2, i4)] && !blArray[this.u(i3, i2 + n2, i4)], !blArray2[this.u(i3, i2 - n2, i4)] && !blArray[this.u(i3, i2 - n2, i4)], !blArray2[this.u(i3, i2, i4 - n2)] && !blArray[this.u(i3, i2, i4 - n2)], !blArray2[this.u(i3, i2, i4 + n2)] && !blArray[this.u(i3, i2, i4 + n2)], !blArray2[this.u(i3 + n2, i2, i4)] && !blArray[this.u(i3 + n2, i2, i4)], !blArray2[this.u(i3 - n2, i2, i4)] && !blArray[this.u(i3 - n2, i2, i4)], true);
                            continue;
                        }
                        object = function.apply(xx2.N(i3, i2, i4));
                        Yh yh2 = function2.apply(xx2);
                        color3 = this.a(yh2, xx2, (XX)object, UA.UP);
                        if (blArray2[n6] && !blArray2[this.u(i3, i2 + 1, i4)]) {
                            n5 = this.a(yh2, xx2);
                            n4 = W.getAlpha(n5);
                            n3 = 255 - n4;
                            int n8 = W.getRed(n5);
                            int n9 = W.getGreen(n5);
                            int n10 = W.getBlue(n5);
                            color3 = new Color(n8 * n4 / 255 + color3.getRed() * n3 / 255, n9 * n4 / 255 + color3.getGreen() * n3 / 255, n10 * n4 / 255 + color3.getBlue() * n3 / 255);
                        }
                        color2 = this.a(yh2, xx2, (XX)object, UA.DOWN);
                        by7 = aet2.Z(i3, i2 + 1, i4);
                        by6 = aet2.Z(i3, i2 - 1, i4);
                        by5 = aet2.Z(i3, i2, i4 - 1);
                        by4 = aet2.Z(i3, i2, i4 + 1);
                        by3 = aet2.Z(i3 + 1, i2, i4);
                        by2 = aet2.Z(i3 - 1, i2, i4);
                        arrayList.clear();
                        if (!blArray[this.u(i3, i2, i4 - 1)]) {
                            arrayList.add(this.a(yh2, xx2.N(i3, i2, i4), (XX)object, UA.NORTH));
                        }
                        if (!blArray[this.u(i3, i2, i4 + 1)]) {
                            arrayList.add(this.a(yh2, xx2.N(i3, i2, i4), (XX)object, UA.SOUTH));
                        }
                        if (!blArray[this.u(i3 + 1, i2, i4)]) {
                            arrayList.add(this.a(yh2, xx2.N(i3, i2, i4), (XX)object, UA.EAST));
                        }
                        if (!blArray[this.u(i3 - 1, i2, i4)]) {
                            arrayList.add(this.a(yh2, xx2.N(i3, i2, i4), (XX)object, UA.WEST));
                        }
                        color = aep.K(arrayList);
                        bl2 = blArray[this.u(i3, i2 + 1, i4)];
                        bl3 = blArray[this.u(i3, i2 - 1, i4)];
                        bl4 = blArray[this.u(i3, i2, i4 - 1)];
                        bl5 = blArray[this.u(i3, i2, i4 + 1)];
                        bl6 = blArray[this.u(i3 + 1, i2, i4)];
                        bl7 = blArray[this.u(i3 - 1, i2, i4)];
                    } else {
                        aeu2.reset();
                        aeu3.reset();
                        arrayList.clear();
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        n6 = 0;
                        boolean bl8 = false;
                        for (int i5 = 0; i5 < n2; ++i5) {
                            for (n5 = 0; n5 < n2; ++n5) {
                                for (n4 = 0; n4 < n2; ++n4) {
                                    Object object;
                                    n3 = this.u(i3 + n5, i2 - i5, i4 + n4);
                                    if (blArray2[n3]) {
                                        n6 = 1;
                                        aeu3.e(aet2.Z(i3 + n5, i2 - i5, i4 + n4));
                                        object = function2.apply(xx2.N(i3 + n5, i2 - i5, i4 + n4));
                                        arrayList4.add(new Color(this.a((Yh)object, xx2), true));
                                    }
                                    if (blArray2[this.u(i3 + n5, i2 - i5 + n2, i4 + n4)]) {
                                        bl8 = true;
                                    }
                                    bl2 |= blArray[this.u(i3 + n5, i2 - i5 + n2, i4 + n4)];
                                    bl3 |= blArray[this.u(i3 + n5, i2 - i5 - n2, i4 + n4)];
                                    bl4 |= blArray[this.u(i3 + n5, i2 - i5, i4 + n4 - n2)];
                                    bl5 |= blArray[this.u(i3 + n5, i2 - i5, i4 + n4 + n2)];
                                    bl6 |= blArray[this.u(i3 + n5 + n2, i2 - i5, i4 + n4)];
                                    bl7 |= blArray[this.u(i3 + n5 - n2, i2 - i5, i4 + n4)];
                                    if (!blArray[n3]) continue;
                                    object = function.apply(xx2.N(i3 + n5, i2 - i5, i4 + n4));
                                    Yh yh3 = function2.apply(xx2.N(i3 + n5, i2 - i5, i4 + n4));
                                    if (i2 - i5 >= 382 || !blArray[this.u(i3 + n5, i2 - i5 + 1, i4 + n4)]) {
                                        arrayList.add(this.a(yh3, xx2.N(i3 + n5, i2 - i5, i4 + n4), (XX)object, UA.UP));
                                        aeu2.e(aet2.Z(i3 + n5, i2 - i5 + 1, i4 + n4));
                                    }
                                    if (!blArray[this.u(i3 + n5, i2 - i5 - 1, i4 + n4)]) {
                                        arrayList2.add(this.a(yh3, xx2.N(i3 + n5, i2 - i5, i4 + n4), (XX)object, UA.DOWN));
                                        aeu2.f(aet2.Z(i3 + n5, i2 - i5 - 1, i4 + n4));
                                    }
                                    if (!blArray[this.u(i3 + n5, i2 - i5, i4 + n4 - 1)]) {
                                        arrayList3.add(this.a(yh3, xx2.N(i3 + n5, i2 - i5, i4 + n4), (XX)object, UA.NORTH));
                                        aeu2.g(aet2.Z(i3 + n5, i2 - i5, i4 + n4 - 1));
                                    }
                                    if (!blArray[this.u(i3 + n5, i2 - i5, i4 + n4 + 1)]) {
                                        arrayList3.add(this.a(yh3, xx2.N(i3 + n5, i2 - i5, i4 + n4), (XX)object, UA.SOUTH));
                                        aeu2.h(aet2.Z(i3 + n5, i2 - i5, i4 + n4 + 1));
                                    }
                                    if (!blArray[this.u(i3 + n5 + 1, i2 - i5, i4 + n4)]) {
                                        arrayList3.add(this.a(yh3, xx2.N(i3 + n5, i2 - i5, i4 + n4), (XX)object, UA.EAST));
                                        aeu2.i(aet2.Z(i3 + n5 + 1, i2 - i5, i4 + n4));
                                    }
                                    if (blArray[this.u(i3 + n5 - 1, i2 - i5, i4 + n4)]) continue;
                                    arrayList3.add(this.a(yh3, xx2.N(i3 + n5, i2 - i5, i4 + n4), (XX)object, UA.WEST));
                                    aeu2.j(aet2.Z(i3 + n5 - 1, i2 - i5, i4 + n4));
                                }
                            }
                        }
                        by7 = aeu2.avf();
                        by6 = aeu2.avg();
                        by5 = aeu2.avh();
                        by4 = aeu2.avi();
                        by3 = aeu2.avj();
                        by2 = aeu2.avk();
                        if (arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
                            if (n6 == 0) continue;
                            xx2.N(i3 + (n2 >> 1), i2 - (n2 >> 1), i4 + (n2 >> 1));
                            Color color4 = aep.K(arrayList4);
                            n5 = W.S(color4.getAlpha(), color4.getRed(), color4.getGreen(), color4.getBlue());
                            adZ2.a(i3 + adV2.auO(), i2 - n2 + 1, i4 + adV2.auP(), n5, n5, n5, aeu3.avf(), aeu3.avf(), aeu3.avf(), aeu3.avf(), aeu3.avf(), aeu3.avf(), i2 + n2 > 382 || !blArray2[this.u(i3, i2 + n2, i4)] && !bl2, !blArray2[this.u(i3, i2 - n2, i4)] && !bl3, !blArray2[this.u(i3, i2, i4 - n2)] && !bl4, !blArray2[this.u(i3, i2, i4 + n2)] && !bl5, !blArray2[this.u(i3 + n2, i2, i4)] && !bl6, !blArray2[this.u(i3 - n2, i2, i4)] && !bl7, true);
                            continue;
                        }
                        color3 = aep.K(arrayList);
                        if (n6 != 0 && !bl8) {
                            Color color5 = aep.K(arrayList4);
                            n5 = color5.getAlpha();
                            n4 = 255 - n5;
                            n3 = color5.getRed();
                            int n11 = color5.getGreen();
                            int n12 = color5.getBlue();
                            color3 = new Color(n3 * n5 / 255 + color3.getRed() * n4 / 255, n11 * n5 / 255 + color3.getGreen() * n4 / 255, n12 * n5 / 255 + color3.getBlue() * n4 / 255);
                        }
                        color = aep.K(arrayList3);
                        color2 = aep.K(arrayList2);
                    }
                    adZ2.a(i3 + adV2.auO(), i2 - n2 + 1, i4 + adV2.auP(), W.S(color3.getAlpha(), color3.getRed(), color3.getGreen(), color3.getBlue()), W.S(color2.getAlpha(), color2.getRed(), color2.getGreen(), color2.getBlue()), W.S(color.getAlpha(), color.getRed(), color.getGreen(), color.getBlue()), by7, by6, by5, by4, by3, by2, i2 + n2 > 382 || !bl2, !bl3, !bl4, !bl5, !bl6, !bl7, false);
                }
            }
        }
        return adZ2;
    }

    private int u(int n2, int n3, int n4) {
        int n5 = n2 & (1 << 4 + adT.aXg) - 1;
        int n6 = XG.O(n3, -68, 382);
        int n7 = n4 & (1 << 4 + adT.aXg) - 1;
        return (n6 - -68 << 8 + (adT.aXg << 1)) + (n5 << 4 + adT.aXg) + n7;
    }

    public static int ava() {
        Color color = aYB;
        if (color == null) {
            aYB = color = db.minecraft.UM().acN();
        }
        return color.getAlpha();
    }

    private int a(Yh yh2, Xk xk2) {
        Color color = aYB;
        if (color == null) {
            aYB = color = db.minecraft.UM().acN();
        }
        int n2 = yh2.p(xk2);
        return W.S(color.getAlpha(), color.getRed() * W.getRed(n2) / 255, color.getGreen() * W.getGreen(n2) / 255, color.getBlue() * W.getBlue(n2) / 255);
    }

    private Yh[] a(adV adV2, Executor executor, aen aen2) {
        if (this.aYJ.get().booleanValue()) {
            return null;
        }
        Yh[] yhArray = new Yh[16];
        Xx xx2 = db.minecraft.Vr().U(adV2.auO(), 0, adV2.auP());
        try {
            for (int i2 = 0; i2 < 4; ++i2) {
                xx2.dO(adV2.auO() + (i2 << 4));
                for (int i3 = 0; i3 < 4; ++i3) {
                    if (this.aYJ.get().booleanValue()) {
                        return null;
                    }
                    xx2.dQ(adV2.auP() + (i3 << 4));
                    Yg yg2 = aen2.kA().m(xx2);
                    aen.a a2 = aen2.bj(adV2.auM() + i2, adV2.auN() + i3);
                    yg2.a(a2, executor);
                    yhArray[i2 * 4 + i3] = a2.auZ();
                    if (yhArray[i2 * 4 + i3] != null) continue;
                    return null;
                }
            }
        }
        catch (Exception exception) {
            if (!this.aYJ.get().booleanValue()) {
                LOGGER.throwing((Throwable)exception);
            }
            return null;
        }
        return yhArray;
    }

    private boolean f(XX xX2) {
        return !xX2.akK() && !xX2.alW().akr() && this.a(xX2, null) != null;
    }

    private Color a(Yh yh2, Xk xk2, XX xX2, UA uA2) {
        int n2 = yh2.a(xX2, xk2);
        Color color = this.a(xX2, uA2);
        if (color == null) {
            return Color.BLACK;
        }
        if (n2 != -1) {
            return new Color(W.getRed(n2) * color.getRed() / 255, W.getGreen(n2) * color.getGreen() / 255, W.getBlue(n2) * color.getBlue() / 255, 255);
        }
        return color;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Color a(XX xX2, UA uA2) {
        if (xX2.alW().aks()) {
            return aYF;
        }
        if (xX2.alW().akM()) {
            return aYG;
        }
        Map<XX, Optional<Color>> map = uA2 == null ? aYC : aYD.get((Object)uA2);
        Optional<Color> optional = map.get(xX2);
        if (optional == null) {
            Object object = lock;
            synchronized (object) {
                optional = map.get(xX2);
                if (optional == null) {
                    optional = Optional.ofNullable(xX2.a(uA2));
                    map.put(xX2, optional);
                }
            }
        }
        if (!optional.isPresent() && uA2 != null) {
            return this.a(xX2, null);
        }
        return optional.orElse(null);
    }

    static {
        aYC = new HashMap<XX, Optional<Color>>();
        aYD = new EnumMap<UA, Map<XX, Optional<Color>>>(UA.class);
        aYD.put(UA.UP, new HashMap());
        aYD.put(UA.DOWN, new HashMap());
        aYD.put(UA.NORTH, new HashMap());
        aYD.put(UA.SOUTH, new HashMap());
        aYD.put(UA.EAST, new HashMap());
        aYD.put(UA.WEST, new HashMap());
        aYE = new ArrayList<Byte>();
        aYF = new Color(15224342);
        aYG = new Color(720926);
        aYE.add((byte)64);
        aYE.add((byte)32);
        aYE.add((byte)16);
        aYE.add((byte)8);
        aYE.add((byte)4);
        aYE.add((byte)2);
        aYE.add((byte)1);
    }
}

