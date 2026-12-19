/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.Ve;
import net.badlion.a.XH;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.alH;
import net.badlion.a.alJ;
import net.badlion.a.alK;
import net.badlion.a.alw;
import net.badlion.a.ama;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ba;
import org.joml.Vector2i;

public class akS {
    public static final HashSet<Integer> btN = new HashSet<Integer>(Arrays.asList(100, 103, 104, 105, 106, 200, 300, 301, 400, 700, 1800, 3507, 4300, 4800, 7900, 8200, 9800, 9801, 9803, 15907, 15909, 15915));
    public static final double btO = Math.PI / 180;
    public static final double btP = 57.29577951308232;
    private static final Ve btQ = db.minecraft.UW().b(UX.OBSIDIAN).kC();
    private static final Ve btR = db.minecraft.UW().b(UX.STONE).kC();

    public static Vector2i a(alJ alJ2, List<ama> list) {
        if (alJ2 == null) {
            return null;
        }
        TreeSet<Integer> treeSet = new TreeSet<Integer>();
        TreeSet<Integer> treeSet2 = new TreeSet<Integer>();
        for (ama ama2 : list) {
            treeSet.add((int)ama2.aMa());
            treeSet2.add((int)ama2.aMb());
        }
        switch (alJ2) {
            case NORTH_WEST: {
                return new Vector2i(((Integer)treeSet.first()).intValue(), ((Integer)treeSet2.first()).intValue());
            }
            case NORTH_EAST: {
                return new Vector2i((Integer)treeSet.last() + 30, ((Integer)treeSet2.first()).intValue());
            }
            case SOUTH_EAST: {
                return new Vector2i((Integer)treeSet.last() + 30, (Integer)treeSet2.last() + 30);
            }
            case SOUTH_WEST: {
                return new Vector2i(((Integer)treeSet.first()).intValue(), (Integer)treeSet2.last() + 30);
            }
        }
        return null;
    }

    public static Xk a(Xk xk2, alJ alJ2, Vector2i vector2i) {
        double d2 = 0.0;
        double d3 = 0.0;
        switch (alJ2) {
            case NORTH_WEST: {
                d2 = xk2.getX() + vector2i.x();
                d3 = xk2.getZ() + vector2i.y();
                break;
            }
            case NORTH_EAST: {
                d2 = -(xk2.getZ() - vector2i.x());
                d3 = xk2.getX() + vector2i.y();
                break;
            }
            case SOUTH_EAST: {
                d2 = -(xk2.getX() - vector2i.x());
                d3 = -(xk2.getZ() - vector2i.y());
                break;
            }
            case SOUTH_WEST: {
                d2 = xk2.getZ() + vector2i.x();
                d3 = -(xk2.getX() - vector2i.y());
            }
        }
        return db.minecraft.Vr().T((int)d2, xk2.getY(), (int)d3);
    }

    public static Xk b(Xk xk2, alJ alJ2, Vector2i vector2i) {
        double d2 = 0.0;
        double d3 = 0.0;
        switch (alJ2) {
            case NORTH_WEST: {
                d2 = xk2.getX() - vector2i.x();
                d3 = xk2.getZ() - vector2i.y();
                break;
            }
            case NORTH_EAST: {
                d2 = xk2.getZ() - vector2i.y();
                d3 = -(xk2.getX() - vector2i.x());
                break;
            }
            case SOUTH_EAST: {
                d2 = -(xk2.getX() - vector2i.x());
                d3 = -(xk2.getZ() - vector2i.y());
                break;
            }
            case SOUTH_WEST: {
                d2 = -(xk2.getZ() - vector2i.y());
                d3 = xk2.getX() - vector2i.x();
            }
        }
        return db.minecraft.Vr().T((int)d2, xk2.getY(), (int)d3);
    }

    public static long a(short s2, short s3, short s4, short s5) {
        return (long)(s2 << 16 | s3 & 0xFFFF) << 32 | (long)(s4 << 16 | s5 & 0xFFFF) & 0xFFFFFFFFL;
    }

    public static List<alJ> a(alK alK2, List<Vector2i> list) {
        ArrayList<alJ> arrayList = new ArrayList<alJ>();
        if (alK2 == alK.ONE_BY_ONE || alK2 == alK.ONE_BY_TWO || alK2 == alK.TWO_BY_TWO) {
            arrayList.add(alJ.NORTH_WEST);
            arrayList.add(alJ.NORTH_EAST);
            arrayList.add(alJ.SOUTH_EAST);
            arrayList.add(alJ.SOUTH_WEST);
        } else {
            TreeSet<Integer> treeSet = new TreeSet<Integer>();
            TreeSet<Integer> treeSet2 = new TreeSet<Integer>();
            for (Vector2i object : list) {
                treeSet.add(object.x);
                treeSet2.add(object.y);
            }
            if (alK2 == alK.L_SHAPE) {
                ArrayList arrayList2 = new ArrayList(treeSet);
                ArrayList arrayList3 = new ArrayList(treeSet2);
                if (arrayList2.size() == 1 || arrayList3.size() == 1) {
                    return arrayList;
                }
                if (!list.contains(new Vector2i(((Integer)arrayList2.get(0)).intValue(), ((Integer)arrayList3.get(0)).intValue()))) {
                    arrayList.add(alJ.SOUTH_WEST);
                } else if (!list.contains(new Vector2i(((Integer)arrayList2.get(0)).intValue(), ((Integer)arrayList3.get(1)).intValue()))) {
                    arrayList.add(alJ.SOUTH_EAST);
                } else if (!list.contains(new Vector2i(((Integer)arrayList2.get(1)).intValue(), ((Integer)arrayList3.get(0)).intValue()))) {
                    arrayList.add(alJ.NORTH_WEST);
                } else if (!list.contains(new Vector2i(((Integer)arrayList2.get(1)).intValue(), ((Integer)arrayList3.get(1)).intValue()))) {
                    arrayList.add(alJ.NORTH_EAST);
                }
            } else if (alK2.toString().startsWith("ONE")) {
                if (treeSet.size() >= 2 && treeSet2.size() == 1) {
                    arrayList.add(alJ.NORTH_WEST);
                    arrayList.add(alJ.SOUTH_EAST);
                } else if (treeSet.size() == 1 && treeSet2.size() >= 2) {
                    arrayList.add(alJ.NORTH_EAST);
                    arrayList.add(alJ.SOUTH_WEST);
                }
            }
        }
        return arrayList;
    }

    public static boolean v(Xk xk2) {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null || yc2.k(xk2).akK()) {
            return false;
        }
        if (xk2.getY() < 66 || xk2.getY() > 73) {
            return false;
        }
        int n2 = akS.bo(xk2.getX() - 8, 32);
        int n3 = akS.bo(xk2.getZ() - 8, 32);
        if (n2 >= 13 && n2 <= 17) {
            if (n3 <= 2) {
                return true;
            }
            if (n3 >= 28) {
                return true;
            }
        }
        if (n3 >= 13 && n3 <= 17) {
            if (n2 <= 2) {
                return true;
            }
            return n2 >= 28;
        }
        return false;
    }

    public static int mod(int n2, int n3) {
        return n2 < 0 ? (n2 % n3 + n3) % n3 : n2 % n3;
    }

    public static int bo(int n2, int n3) {
        return n3 < 0 ? -akS.bo(-n2, -n3) : akS.mod(n2, n3);
    }

    public static int c(XX xX2, Xk xk2) {
        int n2 = xX2.amf();
        if (n2 == -1) {
            if (db.getInstance().fr().is1_14AndUp()) {
                String string = xX2.alW().e(xk2);
                if (xX2.alW().alP()) {
                    return 15900;
                }
                if (string.equals("Smooth Stone Slab")) {
                    return 4300;
                }
                try {
                    return ba.valueOf(xX2.alW().e(xk2).replace(" ", "_").toUpperCase(Locale.ROOT)).getID() * 100;
                }
                catch (Exception exception) {
                    return -1;
                }
            }
            return xX2.alW().akD().aap() * 100;
        }
        if (db.getInstance().fr().is1_14AndUp()) {
            String string = xX2.alW().e(xk2);
            if (xX2.alW().alP()) {
                return 15900 + n2;
            }
            if (string.equals("Smooth Stone Slab")) {
                return 4300;
            }
            try {
                return ba.valueOf(xX2.alW().e(xk2).replace(" ", "_").toUpperCase(Locale.ROOT)).getID() * 100 + n2;
            }
            catch (Exception exception) {
                return -1;
            }
        }
        return xX2.alW().akD().aap() * 100 + xX2.amf();
    }

    public static int bp(int n2, int n3) {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return -1;
        }
        return akS.b(yc2, n2, n3) - akS.a(yc2, n2, n3);
    }

    public static int a(Yc yc2, int n2, int n3) {
        XH xH2 = new XH();
        for (int i2 = 0; i2 < 69; ++i2) {
            XH xH3 = xH2.Q(n2, i2, n3);
            XW xW2 = yc2.k(xH3).alW();
            if (xW2.akD() != btR && xW2.akD() != btQ) continue;
            return i2;
        }
        return -1;
    }

    public static int a(Yc yc2, Vector2i vector2i) {
        return akS.b(yc2, vector2i.x, vector2i.y);
    }

    public static int b(Yc yc2, int n2, int n3) {
        XH xH2 = new XH();
        for (int i2 = 254; i2 > 77; --i2) {
            XH xH3 = xH2.Q(n2, i2, n3);
            XX xX2 = yc2.k(xH3);
            if (xX2 == null) {
                return -1;
            }
            XW xW2 = xX2.alW();
            if (xW2.akK() || !akS.a(yc2, n2, i2, n3)) continue;
            return i2;
        }
        return -1;
    }

    public static Vector2i a(alw alw2, int n2, int n3) {
        return new Vector2i(alw2.bvj.x + (n2 * 32 + 15), alw2.bvj.y + (n3 * 32 + 15));
    }

    public static Vector2i a(alw alw2, Vector2i vector2i) {
        return new Vector2i(alw2.bvj.x + (vector2i.x * 32 + 15), alw2.bvj.y + (vector2i.y * 32 + 15));
    }

    public static Vector2i b(alw alw2, int n2, int n3) {
        return akS.a(alw2, (200 + n2) / 32, (200 + n3) / 32);
    }

    public static Vector2i b(alw alw2, Vector2i vector2i) {
        return akS.a(alw2, (200 + vector2i.x) / 32, (200 + vector2i.y) / 32);
    }

    public static Vector2i w(Xk xk2) {
        return new Vector2i((200 + xk2.getX()) / 32, (200 + xk2.getZ()) / 32);
    }

    public static Vector2i bq(int n2, int n3) {
        return new Vector2i((200 + n2) / 32, (200 + n3) / 32);
    }

    public static Vector2i aKk() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return null;
        }
        return akS.bq((int)uP2.lO(), (int)uP2.lQ());
    }

    public static Vector2i c(alw alw2, Vector2i vector2i) {
        int n2 = vector2i.x * 32 + alw2.bvj.x();
        int n3 = vector2i.y * 32 + alw2.bvj.y();
        if (n2 < -200) {
            n2 = -201;
        }
        if (n3 < -200) {
            n3 = -201;
        }
        return new Vector2i(n2, n3);
    }

    private static boolean a(Yc yc2, int n2, int n3, int n4) {
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        Xk xk2 = db.minecraft.Vr().T(n2, n3, n4);
        for (int i2 = 0; i2 < 10; ++i2) {
            if (!yc2.k(xk2.M(0, 0, -i2)).alW().akK()) {
                ++n5;
            }
            if (!yc2.k(xk2.M(0, 0, i2)).alW().akK()) {
                ++n6;
            }
            if (!yc2.k(xk2.M(i2, 0, 0)).alW().akK()) {
                ++n7;
            }
            if (yc2.k(xk2.M(-i2, 0, 0)).alW().akK()) continue;
            ++n8;
        }
        return n5 == 10 || n6 == 10 || n7 == 10 || n8 == 10;
    }

    public static List<alJ> e(alH alH2) {
        ArrayList<Vector2i> arrayList = new ArrayList<Vector2i>();
        for (ama ama2 : alH2.getComponents()) {
            arrayList.add(new Vector2i(ama2.aMc(), ama2.aMd()));
        }
        return akS.a(alH2.aLH(), arrayList);
    }

    public static Map<alJ, Vector2i> a(List<alJ> list, alH alH2) {
        HashMap<alJ, Vector2i> hashMap = new HashMap<alJ, Vector2i>();
        for (alJ alJ2 : list) {
            hashMap.put(alJ2, akS.a(alJ2, alH2.getComponents()));
        }
        return hashMap;
    }
}

