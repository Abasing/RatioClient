/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.commons.lang3.ObjectUtils
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.commons.lang3.ObjectUtils;

public class pz {
    private final pk a;
    private boolean b = true;
    private static final Map<Class<?>, Integer> c = Maps.newHashMap();
    private final Map<Integer, a> d = Maps.newHashMap();
    private boolean e;
    private ReadWriteLock f = new ReentrantReadWriteLock();

    public pz(pk pk2) {
        this.a = pk2;
    }

    public <T> void a(int n2, T t2) {
        Integer n3 = c.get(t2.getClass());
        if (n3 == null) {
            throw new IllegalArgumentException("Unknown data type: " + t2.getClass());
        }
        if (n2 > 31) {
            throw new IllegalArgumentException("Data value id is too big with " + n2 + "! (Max is " + 31 + ")");
        }
        if (this.d.containsKey(n2)) {
            throw new IllegalArgumentException("Duplicate id value for " + n2 + "!");
        }
        a cfr_renamed_0 = new a(n3, n2, t2);
        this.f.writeLock().lock();
        this.d.put(n2, cfr_renamed_0);
        this.f.writeLock().unlock();
        this.b = false;
    }

    public void a(int n2, int n3) {
        a a2 = new a(n3, n2, null);
        this.f.writeLock().lock();
        this.d.put(n2, a2);
        this.f.writeLock().unlock();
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

    private a j(int n2) {
        this.f.readLock().lock();
        try {
            a a2 = this.d.get(n2);
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Getting synched entity data");
            c cfr_renamed_0 = b2.a("Synched entity data");
            cfr_renamed_0.a("Data ID", n2);
            throw new e(b2);
        }
        this.f.readLock().unlock();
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
        this.j(n2).d = true;
        this.e = true;
    }

    public boolean a() {
        return this.e;
    }

    public static void a(List<a> list, em em22) throws IOException {
        em em22;
        if (list != null) {
            for (a a2 : list) {
                pz.a(em22, a2);
            }
        }
        em22.writeByte(127);
    }

    public List<a> b() {
        ArrayList arrayList = null;
        if (this.e) {
            this.f.readLock().lock();
            for (a a2 : this.d.values()) {
                if (!a2.d()) continue;
                a2.a(false);
                if (arrayList == null) {
                    arrayList = Lists.newArrayList();
                }
                arrayList.add(a2);
            }
            this.f.readLock().unlock();
        }
        this.e = false;
        return arrayList;
    }

    public void a(em em22) throws IOException {
        em em22;
        this.f.readLock().lock();
        for (a a2 : this.d.values()) {
            pz.a(em22, a2);
        }
        this.f.readLock().unlock();
        em22.writeByte(127);
    }

    public List<a> c() {
        ArrayList arrayList = null;
        this.f.readLock().lock();
        for (a a2 : this.d.values()) {
            if (arrayList == null) {
                arrayList = Lists.newArrayList();
            }
            arrayList.add(a2);
        }
        this.f.readLock().unlock();
        return arrayList;
    }

    private static void a(em em2, a a22) throws IOException {
        int n2 = (a22.c() << 5 | a22.a() & 0x1F) & 0xFF;
        em2.writeByte(n2);
        switch (a22.c()) {
            case 0: {
                em2.writeByte(((Byte)a22.b()).byteValue());
                break;
            }
            case 1: {
                em2.writeShort(((Short)a22.b()).shortValue());
                break;
            }
            case 2: {
                em2.writeInt((Integer)a22.b());
                break;
            }
            case 3: {
                em2.writeFloat(((Float)a22.b()).floatValue());
                break;
            }
            case 4: {
                em2.a((String)a22.b());
                break;
            }
            case 5: {
                zx zx2 = (zx)a22.b();
                em2.a(zx2);
                break;
            }
            case 6: {
                a a22;
                cj cfr_renamed_0 = (cj)a22.b();
                em2.writeInt(cfr_renamed_0.n());
                em2.writeInt(cfr_renamed_0.o());
                em2.writeInt(cfr_renamed_0.p());
                break;
            }
            case 7: {
                dc cfr_renamed_2 = (dc)a22.b();
                em2.writeFloat(cfr_renamed_2.b());
                em2.writeFloat(cfr_renamed_2.c());
                em2.writeFloat(cfr_renamed_2.d());
            }
        }
    }

    public static List<a> b(em em2) throws IOException {
        ArrayList arrayList = null;
        byte cfr_renamed_0 = em2.readByte();
        while (cfr_renamed_0 != 127) {
            if (arrayList == null) {
                arrayList = Lists.newArrayList();
            }
            int n2 = (cfr_renamed_0 & 0xE0) >> 5;
            cfr_renamed_1 = cfr_renamed_0 & 0x1F;
            a cfr_renamed_2 = null;
            switch (n2) {
                case 0: {
                    cfr_renamed_2 = new a(n2, cfr_renamed_1, em2.readByte());
                    break;
                }
                case 1: {
                    cfr_renamed_2 = new a(n2, cfr_renamed_1, em2.readShort());
                    break;
                }
                case 2: {
                    cfr_renamed_2 = new a(n2, cfr_renamed_1, em2.readInt());
                    break;
                }
                case 3: {
                    cfr_renamed_2 = new a(n2, cfr_renamed_1, Float.valueOf(em2.readFloat()));
                    break;
                }
                case 4: {
                    cfr_renamed_2 = new a(n2, cfr_renamed_1, em2.c(Short.MAX_VALUE));
                    break;
                }
                case 5: {
                    cfr_renamed_2 = new a(n2, cfr_renamed_1, em2.i());
                    break;
                }
                case 6: {
                    cfr_renamed_1 = em2.readInt();
                    cfr_renamed_1 = em2.readInt();
                    cfr_renamed_1 = em2.readInt();
                    cfr_renamed_2 = new a(n2, cfr_renamed_1, new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1));
                    break;
                }
                case 7: {
                    float f2 = em2.readFloat();
                    cfr_renamed_1 = em2.readFloat();
                    cfr_renamed_1 = em2.readFloat();
                    cfr_renamed_2 = new a(n2, cfr_renamed_1, new dc(f2, cfr_renamed_1, cfr_renamed_1));
                }
            }
            arrayList.add(cfr_renamed_2);
            cfr_renamed_0 = em2.readByte();
        }
        return arrayList;
    }

    public void a(List<a> list) {
        this.f.writeLock().lock();
        for (a a2 : list) {
            cfr_renamed_1 = this.d.get(a2.a());
            if (cfr_renamed_1 == null) continue;
            cfr_renamed_1.a(a2.b());
            this.a.i(a2.a());
        }
        this.f.writeLock().unlock();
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
        private final int a;
        private final int b;
        private Object c;
        private boolean d;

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

