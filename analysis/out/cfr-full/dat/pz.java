/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c
 *  cj
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  dc
 *  e
 *  em
 *  org.apache.commons.lang3.ObjectUtils
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.ck;
import net.badlion.clientcommon.util.bN;
import org.apache.commons.lang3.ObjectUtils;

public class pz {
    private final pk a;
    private boolean b = true;
    private static final Map<Class<?>, Integer> c = Maps.newIdentityHashMap();
    private final a[] watchedObjects = new a[32];
    private boolean e;
    private int maxId;

    public pz(pk pk2) {
        this.a = pk2;
    }

    public <T> void a(int n2, T t2) {
        a a2;
        Integer n3 = c.get(t2.getClass());
        if (n3 == null) {
            throw new IllegalArgumentException("Unknown data type: " + t2.getClass());
        }
        if (n2 > 31) {
            throw new IllegalArgumentException("Data value id is too big with " + n2 + "! (Max is " + 31 + ")");
        }
        if (this.watchedObjects[n2] != null) {
            throw new IllegalArgumentException("Duplicate id value for " + n2 + "!");
        }
        this.watchedObjects[n2] = a2 = new a(n3, n2, t2);
        this.maxId = Math.max(this.maxId, n2);
        this.b = false;
    }

    public void a(int n2, int n3) {
        a a2;
        this.watchedObjects[n2] = a2 = new a(n3, n2, null);
        this.maxId = Math.max(this.maxId, n2);
        this.b = false;
    }

    public byte a(int n2) {
        return (Byte)this.j(n2).b();
    }

    public short b(int n2) {
        return (Short)this.j(n2).b();
    }

    public int c(int n2) {
        return (Integer)this.j(n2).b();
    }

    public float d(int n2) {
        return ((Float)this.j(n2).b()).floatValue();
    }

    public String e(int n2) {
        return (String)this.j(n2).b();
    }

    public zx f(int n2) {
        return (zx)this.j(n2).b();
    }

    public a j(int n2) {
        a a2;
        try {
            a2 = this.watchedObjects[n2];
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Getting synched entity data");
            c c2 = b2.a("Synched entity data");
            c2.a("Data ID", (Object)n2);
            throw new e(b2);
        }
        return a2;
    }

    public dc h(int n2) {
        return (dc)this.j(n2).b();
    }

    public <T> void b(int n2, T t2) {
        a a2 = this.j(n2);
        if (ObjectUtils.notEqual(t2, (Object)a2.b())) {
            a2.a(t2);
            this.a.i(n2);
            a2.a(true);
            this.e = true;
        }
    }

    public void i(int n2) {
        this.j((int)n2).d = true;
        this.e = true;
    }

    public boolean a() {
        return this.e;
    }

    public static void a(List<a> list, em em2) {
        if (list != null) {
            for (a a2 : list) {
                pz.a(em2, a2);
            }
        }
        em2.writeByte(127);
    }

    public List<a> b() {
        ArrayList arrayList = null;
        if (this.e) {
            for (a a2 : this.watchedObjects) {
                if (a2 == null || !a2.d()) continue;
                a2.a(false);
                if (arrayList == null) {
                    arrayList = Lists.newArrayList();
                }
                arrayList.add(a2);
            }
        }
        this.e = false;
        return arrayList;
    }

    public void a(em em2) {
        for (a a2 : this.watchedObjects) {
            if (a2 == null) continue;
            pz.a(em2, a2);
        }
        em2.writeByte(127);
    }

    public List<a> c() {
        ArrayList<a> arrayList = null;
        a[] aArray = this.watchedObjects;
        int n2 = this.maxId;
        for (int i2 = 0; i2 <= n2; ++i2) {
            a a2 = aArray[i2];
            if (a2 == null) continue;
            if (arrayList == null) {
                arrayList = new ArrayList<a>();
            }
            arrayList.add(a2);
        }
        return arrayList;
    }

    private static void a(em em2, a a2) {
        int n2 = (a2.c() << 5 | a2.a() & 0x1F) & 0xFF;
        em2.writeByte(n2);
        switch (a2.c()) {
            case 0: {
                em2.writeByte((int)((Byte)a2.b()).byteValue());
                break;
            }
            case 1: {
                em2.writeShort((int)((Short)a2.b()).shortValue());
                break;
            }
            case 2: {
                em2.writeInt(((Integer)a2.b()).intValue());
                break;
            }
            case 3: {
                em2.writeFloat(((Float)a2.b()).floatValue());
                break;
            }
            case 4: {
                em2.a((String)a2.b());
                break;
            }
            case 5: {
                zx zx2 = (zx)a2.b();
                em2.a(zx2);
                break;
            }
            case 6: {
                cj cj2 = (cj)a2.b();
                em2.writeInt(cj2.n());
                em2.writeInt(cj2.o());
                em2.writeInt(cj2.p());
                break;
            }
            case 7: {
                dc dc2 = (dc)a2.b();
                em2.writeFloat(dc2.b());
                em2.writeFloat(dc2.c());
                em2.writeFloat(dc2.d());
            }
        }
    }

    public static List<a> b(em em2) {
        ArrayList arrayList = null;
        byte by2 = em2.readByte();
        while (by2 != 127) {
            if (arrayList == null) {
                arrayList = Lists.newArrayList();
            }
            int n2 = (by2 & 0xE0) >> 5;
            int n3 = by2 & 0x1F;
            ck ck2 = null;
            switch (n2) {
                case 0: {
                    ck2 = ck.a(n2, n3, em2.readByte());
                    break;
                }
                case 1: {
                    ck2 = ck.a(n2, n3, em2.readShort());
                    break;
                }
                case 2: {
                    ck2 = ck.a(n2, n3, em2.readInt());
                    break;
                }
                case 3: {
                    ck2 = ck.a(n2, n3, Float.valueOf(em2.readFloat()));
                    break;
                }
                case 4: {
                    ck2 = ck.a(n2, n3, em2.c(Short.MAX_VALUE));
                    break;
                }
                case 5: {
                    ck2 = ck.a(n2, n3, em2.i());
                    break;
                }
                case 6: {
                    int n4 = em2.readInt();
                    int n5 = em2.readInt();
                    int n6 = em2.readInt();
                    ck2 = ck.a(n2, n3, new cj(n4, n5, n6));
                    break;
                }
                case 7: {
                    float f2 = em2.readFloat();
                    float f3 = em2.readFloat();
                    float f4 = em2.readFloat();
                    ck2 = ck.a(n2, n3, new dc(f2, f3, f4));
                }
            }
            arrayList.add(ck2);
            by2 = em2.readByte();
        }
        return arrayList;
    }

    public void a(List<a> list) {
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            a a2 = list.get(i2);
            a a3 = this.watchedObjects[a2.a()];
            if (a3 != null) {
                Object object = a2.b();
                if (Objects.equals(object, a3.b())) {
                    bN.recycle(a2);
                    this.a.i(a2.a());
                    continue;
                }
                a3.a(object);
                this.a.i(a2.a());
            }
            bN.recycle(a2);
        }
        this.e = true;
    }

    public boolean d() {
        return this.b;
    }

    public void e() {
        this.e = false;
    }

    static {
        c.put(Byte.class, 0);
        c.put(Short.class, 1);
        c.put(Integer.class, 2);
        c.put(Float.class, 3);
        c.put(String.class, 4);
        c.put(zx.class, 5);
        c.put(cj.class, 6);
        c.put(dc.class, 7);
    }

    public static class a {
        protected int a;
        protected int b;
        protected Object c;
        protected boolean d;

        public a(int n2, int n3, Object object) {
            this.b = n3;
            this.c = object;
            this.a = n2;
            this.d = true;
        }

        public int a() {
            return this.b;
        }

        public void a(Object object) {
            this.c = object;
        }

        public Object b() {
            return this.c;
        }

        public int c() {
            return this.a;
        }

        public boolean d() {
            return this.d;
        }

        public void a(boolean bl2) {
            this.d = bl2;
        }
    }
}

