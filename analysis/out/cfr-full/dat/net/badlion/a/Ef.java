/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Matrix4f
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eC;
import net.badlion.a.eD;
import net.badlion.a.eE;
import net.badlion.a.eG;
import net.badlion.a.ez;
import net.badlion.clientcommon.util.aL;
import net.badlion.clientcommon.util.bx;
import net.badlion.clientcommon.util.cl;
import net.badlion.clientcommon.util.x;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class eF {
    public static void a(a a2, List<a> list) {
        for (a a3 : list) {
            int n2 = a2.pX.size();
            int n3 = a2.pZ.size();
            int n4 = a2.pY.size();
            a2.pX.addAll(a3.pX);
            a2.pZ.addAll(a3.pZ);
            a2.pY.addAll(a3.pY);
            a2.qb.putAll(a3.qb);
            for (b b2 : a3.oZ) {
                b b3 = b2.j(n2, n3, n4);
                b3.pc = a2.qb.get(b3.qd);
                a2.oZ.add(b3);
            }
        }
    }

    public static a c(InputStream inputStream) {
        ArrayList<f> arrayList = new ArrayList<f>();
        ArrayList<Vector2f> arrayList2 = new ArrayList<Vector2f>();
        ArrayList<Vector3f> arrayList3 = new ArrayList<Vector3f>();
        ArrayList<b> arrayList4 = new ArrayList<b>();
        HashMap<String, ez> hashMap = new HashMap<String, ez>();
        HashMap<String, eA> hashMap2 = new HashMap<String, eA>();
        b b2 = null;
        ez ez2 = null;
        eD eD2 = null;
        eC eC2 = null;
        eA eA2 = null;
        f f2 = null;
        int n2 = 0;
        MutableInt mutableInt = new MutableInt();
        ArrayList<cl> arrayList5 = new ArrayList<cl>(8);
        cl cl2 = new cl();
        try (BufferedReader bufferedReader = x.j(inputStream);){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                mutableInt.setValue(-1);
                switch (eG.a(string, mutableInt)) {
                    case "o": {
                        b2 = new b(eG.a(string, mutableInt));
                        arrayList4.add(b2);
                        eA2 = null;
                        f2 = null;
                        break;
                    }
                    case "o_arm": {
                        b2.qd = eG.a(string, mutableInt);
                        break;
                    }
                    case "v": {
                        if (f2 != null) {
                            f2.kq();
                        }
                        cl2.mG(string);
                        f2 = new f(eG.a(cl2, mutableInt).bDg(), eG.a(cl2, mutableInt).bDg(), eG.a(cl2, mutableInt).bDg());
                        arrayList.add(f2);
                        break;
                    }
                    case "vw": {
                        cl2.mG(string);
                        eG.a(cl2, mutableInt);
                        int n3 = cl2.startIndex;
                        int n4 = cl2.endIndex;
                        float f3 = eG.a(cl2, mutableInt).bDg();
                        if (f3 == 0.0f) break;
                        f2.qp.add(new g(string.substring(n3, n4), f3));
                        break;
                    }
                    case "vt": {
                        cl2.mG(string);
                        arrayList2.add(new Vector2f(eG.a(cl2, mutableInt).bDg(), eG.a(cl2, mutableInt).bDg()));
                        break;
                    }
                    case "vn": {
                        cl2.mG(string);
                        arrayList3.add(new Vector3f(eG.a(cl2, mutableInt).bDg(), eG.a(cl2, mutableInt).bDg(), eG.a(cl2, mutableInt).bDg()));
                        break;
                    }
                    case "f": {
                        b2.qc.add(new d(eG.a(string, mutableInt), eG.a(string, mutableInt), eG.a(string, mutableInt)));
                        break;
                    }
                    case "arm_name": {
                        n2 = 0;
                        eA2 = new eA(eG.a(string, mutableInt));
                        hashMap2.put(eA2.name, eA2);
                        break;
                    }
                    case "arm_action": {
                        eA2.action = eG.a(string, mutableInt);
                        break;
                    }
                    case "arm_bone": {
                        cl2.mG(string);
                        String string2 = eG.a(string, mutableInt);
                        String string3 = eG.a(string, mutableInt);
                        Vector3f vector3f = new Vector3f(eG.a(cl2, mutableInt).bDg(), eG.a(cl2, mutableInt).bDg(), eG.a(cl2, mutableInt).bDg());
                        Matrix4f matrix4f = new Matrix4f();
                        float[] fArray = new float[16];
                        for (int i2 = 6; i2 < 22; ++i2) {
                            fArray[i2 - 6] = eG.a(cl2, mutableInt).bDg();
                        }
                        matrix4f.set(fArray).transpose();
                        eA2.b(new eB(n2++, string2, string3, vector3f, matrix4f));
                        break;
                    }
                    case "an": {
                        if (ez2 != null) {
                            ez2.pD.trimToSize();
                        }
                        String string4 = eG.a(string, mutableInt);
                        ez2 = new ez();
                        hashMap.put(string4, ez2);
                        break;
                    }
                    case "ao": {
                        String string5 = eG.a(string, mutableInt);
                        eD2 = new eD(string5);
                        ez2.pD.add(eD2);
                        break;
                    }
                    case "ag": {
                        cl2.mG(string);
                        eC2 = new eC(eG.a(string, mutableInt), eG.a(cl2, mutableInt).parseInt());
                        eD2.channels.add(eC2);
                        break;
                    }
                    case "kf": {
                        arrayList5.clear();
                        eG.a(string, arrayList5);
                        eC2.pS.add(eE.d(arrayList5));
                    }
                }
            }
        }
        return new a(arrayList, arrayList2, arrayList3, arrayList4, hashMap, hashMap2);
    }

    public static Map<String, c> c(a a2) {
        HashMap<String, c> hashMap = new HashMap<String, c>();
        for (b b2 : a2.oZ) {
            aL aL2 = new aL();
            List<d> list = b2.qc;
            int[] nArray = new int[list.size() * 3 * 4];
            float[] fArray = new float[list.size() * 3 * 4];
            float[] fArray2 = new float[list.size() * 3 * 4];
            float[] fArray3 = new float[list.size() * 3 * 2];
            float[] fArray4 = new float[list.size() * 3 * 3];
            Arrays.fill(nArray, -1);
            Arrays.fill(fArray, -1.0f);
            int n2 = 0;
            for (d d2 : list) {
                for (e e2 : d2.qk) {
                    eF.a(n2, e2, b2, a2, aL2, fArray2, fArray3, fArray4, fArray, nArray);
                    ++n2;
                }
            }
            Object object = aL2.toArray();
            hashMap.put(b2.name, new c(fArray2, fArray3, fArray4, fArray, nArray, (int[])object, b2));
        }
        return hashMap;
    }

    public static c d(a a2) {
        aL aL2 = new aL();
        ArrayList<d> arrayList = new ArrayList<d>();
        for (b object2 : a2.oZ) {
            arrayList.addAll(object2.qc);
        }
        Object object3 = new float[arrayList.size() * 3 * 4];
        float[] fArray = new float[arrayList.size() * 3 * 2];
        float[] fArray2 = new float[arrayList.size() * 3 * 3];
        int n2 = 0;
        for (d d2 : arrayList) {
            for (e e2 : d2.qk) {
                eF.a(n2, e2, null, a2, aL2, (float[])object3, fArray, fArray2, null, null);
                ++n2;
            }
        }
        Object object = aL2.toArray();
        return new c((float[])object3, fArray, fArray2, null, null, (int[])object, null);
    }

    private static void a(int n2, e e2, b b2, a a2, aL aL2, float[] fArray, float[] fArray2, float[] fArray3, float[] fArray4, int[] nArray) {
        f f2;
        aL2.add(n2);
        if (e2.qm >= 0) {
            f2 = a2.pX.get(e2.qm);
            fArray[n2 * 4] = f2.x;
            fArray[n2 * 4 + 1] = f2.y;
            fArray[n2 * 4 + 2] = f2.z;
            fArray[n2 * 4 + 3] = 1.0f;
            if (b2 != null) {
                int n3 = Math.min(f2.qp.size(), 4);
                for (int i2 = 0; i2 < n3; ++i2) {
                    g g2 = f2.qp.get(i2);
                    eB eB2 = b2.pc.pF.get(g2.name);
                    fArray4[n2 * 4 + i2] = g2.qq;
                    nArray[n2 * 4 + i2] = eB2.index;
                }
            }
        }
        if (e2.qn >= 0) {
            f2 = a2.pY.get(e2.qn);
            fArray2[n2 * 2] = ((Vector2f)f2).x;
            fArray2[n2 * 2 + 1] = 1.0f - ((Vector2f)f2).y;
        }
        if (e2.qo >= 0) {
            f2 = a2.pZ.get(e2.qo);
            fArray3[n2 * 3] = ((Vector3f)f2).x;
            fArray3[n2 * 3 + 1] = ((Vector3f)f2).y;
            fArray3[n2 * 3 + 2] = ((Vector3f)f2).z;
        }
    }

    public static class c {
        private final float[] qe;
        private final float[] qf;
        private float[] qg;
        private float[] qh;
        private int[] qi;
        private int[] qj;
        private eA pc;

        public c(float[] fArray, float[] fArray2, float[] fArray3, float[] fArray4, int[] nArray, int[] nArray2, b b2) {
            this.qe = fArray;
            this.qg = fArray2;
            this.qf = fArray3;
            this.qh = fArray4;
            this.qi = nArray;
            this.qj = nArray2;
            this.pc = b2.pc;
        }

        public void free() {
            this.qg = null;
            this.qh = null;
            this.qi = null;
            this.qj = null;
            this.pc = null;
        }

        public float[] kj() {
            return this.qe;
        }

        public float[] kk() {
            return this.qg;
        }

        public float[] kl() {
            return this.qf;
        }

        public float[] km() {
            return this.qh;
        }

        public int[] kn() {
            return this.qi;
        }

        public int[] ko() {
            return this.qj;
        }

        public eA kp() {
            return this.pc;
        }
    }

    public static class a {
        public List<f> pX;
        public List<Vector2f> pY;
        public List<Vector3f> pZ;
        public List<b> oZ;
        public Map<String, ez> qa;
        public Map<String, eA> qb;

        public a(List<f> list, List<Vector2f> list2, List<Vector3f> list3, List<b> list4, Map<String, ez> map, Map<String, eA> map2) {
            this.pX = list;
            this.pY = list2;
            this.pZ = list3;
            this.oZ = list4;
            this.qa = map;
            this.qb = map2;
            for (b b2 : list4) {
                b2.pc = map2.get(b2.qd);
            }
        }

        public boolean ki() {
            return !this.oZ.isEmpty();
        }

        public void release() {
            this.pX = null;
            this.pY = null;
            this.pZ = null;
            this.oZ = null;
        }
    }

    public static class g {
        public String name;
        public float qq;

        public g(String string, float f2) {
            this.name = string;
            this.qq = f2;
        }
    }

    public static class f {
        public float x;
        public float y;
        public float z;
        public List<g> qp = new ArrayList<g>();

        public f(float f2, float f3, float f4) {
            this.x = f2;
            this.y = f3;
            this.z = f4;
        }

        public void kq() {
            List<g> list = this.qp;
            Iterator<g> iterator = list.iterator();
            while (iterator.hasNext()) {
                g g2 = iterator.next();
                if (!((double)g2.qq < 0.05)) continue;
                iterator.remove();
            }
            if (list.size() > 0) {
                float f2 = 0.0f;
                int n2 = list.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    f2 += list.get((int)i2).qq;
                }
                if (f2 < 1.0f) {
                    list.get((int)(list.size() - 1)).qq += 1.0f - f2;
                }
            }
        }
    }

    public static class e {
        public static final int ql = -1;
        public int qm = -1;
        public int qn = -1;
        public int qo = -1;

        public e(int n2, int n3, int n4) {
            this.qm = n2;
            this.qn = n3;
            this.qo = n4;
        }

        public e() {
        }
    }

    public static class d {
        public final e[] qk;

        public d(String string, String string2, String string3) {
            this.qk = new e[]{this.al(string), this.al(string2), this.al(string3)};
        }

        public d() {
            this.qk = new e[3];
        }

        private e al(String string) {
            e e2 = new e();
            int n2 = string.indexOf(47);
            e2.qm = bx.parseInt(string, 0, n2) - 1;
            int n3 = string.indexOf(47, n2 + 1);
            if (n3 != -1) {
                int n4;
                if (n3 != n2 + 1) {
                    e2.qn = bx.parseInt(string, n2 + 1, n3) - 1;
                }
                if ((n4 = string.indexOf(47, n3)) != -1) {
                    e2.qo = bx.parseInt(string, n4 + 1, string.length()) - 1;
                }
            }
            return e2;
        }

        public d k(int n2, int n3, int n4) {
            d d2 = new d();
            for (int i2 = 0; i2 < d2.qk.length; ++i2) {
                e e2 = this.qk[i2];
                d2.qk[i2] = new e(e2.qm + n2, e2.qn + n4, e2.qo + n3);
            }
            return d2;
        }
    }

    public static class b {
        public String name;
        public List<d> qc = new ArrayList<d>();
        public String qd;
        public eA pc;

        public b(String string) {
            this.name = string;
        }

        public b j(int n2, int n3, int n4) {
            b b2 = new b(this.name);
            b2.qd = this.qd;
            b2.pc = this.pc;
            for (d d2 : this.qc) {
                b2.qc.add(d2.k(n2, n3, n4));
            }
            return b2;
        }
    }
}

