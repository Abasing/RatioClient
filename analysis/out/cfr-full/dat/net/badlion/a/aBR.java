/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 *  org.joml.Vector4i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.UA;
import net.badlion.a.aBm;
import org.joml.Vector2i;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class aBr {
    public static final String[] crB = new String[]{"layer0", "layer1", "layer2", "layer3", "layer4"};

    public static void a(a a2, int n2, int n3, BitSet bitSet) {
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n3; ++i3) {
                if (a2.isTransparent(i2, i3)) continue;
                bitSet.set(aBr.ao(n2, i2, i3));
            }
        }
    }

    public static BitSet a(BitSet[] bitSetArray, int n2, int n3) {
        BitSet bitSet = new BitSet(n2 * n3);
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n3; ++i3) {
                int n4 = 0;
                int n5 = aBr.ao(n2, i2, i3);
                for (BitSet bitSet2 : bitSetArray) {
                    if (bitSet2 == null || !bitSet2.get(n5)) continue;
                    ++n4;
                }
                if (n4 <= true) continue;
                bitSet.set(n5);
            }
        }
        return bitSet;
    }

    public static List<Vector4i> a(BitSet bitSet, int n2, int n3, BitSet bitSet2) {
        BitSet bitSet3 = new BitSet(n3 * n2);
        bitSet3.or(bitSet2);
        ArrayList<Vector4i> arrayList = new ArrayList<Vector4i>();
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n3; ++i3) {
                int n4;
                int n5 = aBr.ao(n2, i2, i3);
                if (!bitSet.get(n5)) continue;
                if (bitSet2.get(n5)) {
                    arrayList.add(new Vector4i(i2, i3, 1, 1));
                    continue;
                }
                if (bitSet3.get(n5)) continue;
                int n6 = 1;
                int n7 = 1;
                while (i2 + n6 < n2 && !bitSet3.get(n4 = aBr.ao(n2, i2 + n6, i3)) && bitSet.get(aBr.ao(n2, i2 + n6, i3))) {
                    bitSet3.set(n4);
                    ++n6;
                }
                block3: while (i3 + n7 < n3) {
                    for (n4 = 0; n4 < n6; ++n4) {
                        int n8 = aBr.ao(n2, n4 + i2, i3 + n7);
                        if (bitSet3.get(n8) || !bitSet.get(aBr.ao(n2, n4 + i2, i3 + n7))) break block3;
                    }
                    for (n4 = 0; n4 < n6; ++n4) {
                        bitSet3.set(aBr.ao(n2, n4 + i2, i3 + n7));
                    }
                    ++n7;
                }
                arrayList.add(new Vector4i(i2, i3, n6, n7));
            }
        }
        return arrayList;
    }

    public static List<aBm> a(BitSet[][] bitSetArray, int n2, int n3) {
        int n4;
        BitSet[] bitSetArray2 = new BitSet[bitSetArray.length];
        int n5 = 0;
        int n6 = bitSetArray.length;
        for (int i2 = 0; i2 < n6; ++i2) {
            if (bitSetArray[i2] == null) continue;
            ++n5;
            bitSetArray2[i2] = new BitSet(n2 * n3);
            BitSet[] bitSetArray3 = bitSetArray[i2];
            int n7 = bitSetArray3.length;
            for (n4 = 0; n4 < n7; ++n4) {
                BitSet bitSet = bitSetArray3[n4];
                if (bitSetArray2[i2] == null) {
                    bitSetArray2[i2] = bitSet;
                    continue;
                }
                bitSetArray2[i2].or(bitSet);
            }
        }
        BitSet bitSet = n5 > 1 ? aBr.a(bitSetArray2, n2, n3) : new BitSet(n2 * n3);
        ArrayList<aBm> arrayList = new ArrayList<aBm>();
        float f2 = 16.0f / (float)n2;
        float f3 = 16.0f / (float)n3;
        int n8 = crB.length;
        for (n4 = 0; n4 < n8; ++n4) {
            if (bitSetArray[n4] == null) continue;
            List<Vector4i> list2 = aBr.a(bitSetArray2[n4], n2, n3, bitSet);
            List<Vector4f> list3 = aBr.a(list2, n2, n3);
            for (Vector4f vector4f : list3) {
                Vector4f vector4f2 = aBr.e(vector4f);
                vector4f.y = 16.0f - vector4f.y;
                vector4f.w = 16.0f - vector4f.w;
                ArrayList<aBm.a> arrayList2 = new ArrayList<aBm.a>();
                aBm aBm2 = new aBm(new Vector3f(vector4f.z, vector4f.y, 7.5f), new Vector3f(vector4f.x, vector4f.w, 8.5f), arrayList2);
                arrayList2.add(new aBm.a(UA.NORTH, n4, new float[]{vector4f2.x, vector4f2.w, vector4f2.z, vector4f2.y}));
                arrayList2.add(new aBm.a(UA.SOUTH, n4, new float[]{vector4f2.z, vector4f2.w, vector4f2.x, vector4f2.y}));
                arrayList.add(aBm2);
            }
            EnumMap enumMap = new EnumMap(UA.class);
            for (BitSet bitSet2 : bitSetArray[n4]) {
                Map<UA, List<Vector2i>> map = aBr.a(bitSet2, n2, n3);
                map.forEach((uA3, list) -> enumMap.computeIfAbsent((UA)((Object)((Object)uA3)), uA2 -> new HashSet()).addAll(list));
            }
            for (Map.Entry entry : enumMap.entrySet()) {
                UA uA2 = (UA)((Object)entry.getKey());
                Set set = (Set)entry.getValue();
                for (Vector2i vector2i : set) {
                    float f4;
                    float f5;
                    float f6;
                    float f7;
                    switch (uA2) {
                        case EAST: {
                            f6 = f7 = (float)vector2i.x;
                            f5 = vector2i.y;
                            f4 = f5 + 1.0f;
                            break;
                        }
                        case WEST: {
                            f6 = f7 = (float)(vector2i.x + 1);
                            f5 = vector2i.y;
                            f4 = f5 + 1.0f;
                            break;
                        }
                        case UP: {
                            f7 = vector2i.x;
                            f6 = vector2i.x + 1;
                            f4 = f5 = (float)vector2i.y;
                            break;
                        }
                        case DOWN: {
                            f7 = vector2i.x;
                            f6 = vector2i.x + 1;
                            f4 = f5 = (float)(vector2i.y + 1);
                            break;
                        }
                        default: {
                            throw new RuntimeException("Invalid direction " + (Object)((Object)uA2));
                        }
                    }
                    f7 *= f2;
                    f6 *= f2;
                    f5 *= f3;
                    f4 *= f3;
                    f5 = 16.0f - f5;
                    f4 = 16.0f - f4;
                    Vector4f vector4f = aBr.R(vector2i.x, vector2i.y, n2, n3);
                    vector4f = aBr.e(vector4f);
                    ArrayList<aBm.a> arrayList3 = new ArrayList<aBm.a>();
                    aBm aBm3 = new aBm(new Vector3f(f7, f5, 7.5f), new Vector3f(f6, f4, 8.5f), arrayList3);
                    arrayList3.add(new aBm.a(uA2, n4, new float[]{vector4f.x, vector4f.y, vector4f.z, vector4f.w}));
                    arrayList.add(aBm3);
                }
            }
        }
        return arrayList;
    }

    public static int ao(int n2, int n3, int n4) {
        return n4 * n2 + n3;
    }

    public static Map<UA, List<Vector2i>> a(BitSet bitSet, int n2, int n3) {
        ArrayList<Vector2i> arrayList = new ArrayList<Vector2i>();
        ArrayList<Vector2i> arrayList2 = new ArrayList<Vector2i>();
        ArrayList<Vector2i> arrayList3 = new ArrayList<Vector2i>();
        ArrayList<Vector2i> arrayList4 = new ArrayList<Vector2i>();
        int n4 = n2 - 1;
        int n5 = n3 - 1;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n3; ++i3) {
                boolean bl2;
                if (!bitSet.get(aBr.ao(n2, i2, i3))) continue;
                boolean bl3 = i2 == 0 || !bitSet.get(aBr.ao(n2, i2 - 1, i3));
                boolean bl4 = i2 == n4 || !bitSet.get(aBr.ao(n2, i2 + 1, i3));
                boolean bl5 = i3 == 0 || !bitSet.get(aBr.ao(n2, i2, i3 - 1));
                boolean bl6 = bl2 = i3 == n5 || !bitSet.get(aBr.ao(n2, i2, i3 + 1));
                if (!bl3 && !bl4 && !bl5 && !bl2) continue;
                Vector2i vector2i = new Vector2i(i2, i3);
                if (bl3) {
                    arrayList.add(vector2i);
                }
                if (bl4) {
                    arrayList2.add(vector2i);
                }
                if (bl5) {
                    arrayList3.add(vector2i);
                }
                if (!bl2) continue;
                arrayList4.add(vector2i);
            }
        }
        EnumMap<UA, List<Vector2i>> enumMap = new EnumMap<UA, List<Vector2i>>(UA.class);
        enumMap.put(UA.EAST, arrayList);
        enumMap.put(UA.WEST, arrayList2);
        enumMap.put(UA.UP, arrayList3);
        enumMap.put(UA.DOWN, arrayList4);
        return enumMap;
    }

    public static List<Vector4f> a(Collection<Vector4i> collection, int n2, int n3) {
        ArrayList<Vector4f> arrayList = new ArrayList<Vector4f>(collection.size());
        float f2 = 16.0f / (float)n2;
        float f3 = 16.0f / (float)n3;
        for (Vector4i vector4i : collection) {
            arrayList.add(new Vector4f((float)vector4i.x * f2, (float)vector4i.y * f3, (float)(vector4i.x + vector4i.z) * f2, (float)(vector4i.y + vector4i.w) * f3));
        }
        return arrayList;
    }

    public static Vector4f R(int n2, int n3, int n4, int n5) {
        float f2 = 16.0f / (float)n4;
        float f3 = 16.0f / (float)n5;
        return new Vector4f((float)n2 * f2, (float)n3 * f3, (float)(n2 + 1) * f2, (float)(n3 + 1) * f3);
    }

    public static Vector4f e(Vector4f vector4f) {
        float f2 = 0.01f;
        float f3 = vector4f.z - vector4f.x;
        f3 *= f2 / f3;
        float f4 = f3 + vector4f.x;
        float f5 = -f3 + vector4f.z;
        float f6 = vector4f.w - vector4f.y;
        f6 *= f2 / f6;
        float f7 = f6 + vector4f.y;
        float f8 = -f6 + vector4f.w;
        return new Vector4f(f4, f7, f5, f8);
    }

    public static interface a {
        public boolean isTransparent(int var1, int var2);
    }
}

