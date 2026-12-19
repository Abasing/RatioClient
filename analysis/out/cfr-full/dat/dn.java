/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c
 *  com.google.common.collect.Maps
 *  dl
 *  dm
 *  dp
 *  dr
 *  ds
 *  dt
 *  du
 *  dv
 *  dw
 *  dz
 *  e
 *  ea
 *  eb
 *  eb$a
 */
import com.google.common.collect.Maps;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

public class dn
extends eb {
    private Map<String, eb> b = Maps.newHashMap();

    void a(DataOutput dataOutput) {
        for (String string : this.b.keySet()) {
            eb eb2 = this.b.get(string);
            dn.a(string, eb2, dataOutput);
        }
        dataOutput.writeByte(0);
    }

    void a(DataInput dataInput, int n2, dw dw2) {
        byte by2;
        dw2.a(384L);
        if (n2 > 512) {
            throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
        }
        this.b.clear();
        while ((by2 = dn.a(dataInput, dw2)) != 0) {
            String string = dn.b(dataInput, dw2);
            dw2.a((long)(224 + 16 * string.length()));
            eb eb2 = dn.a(by2, string, dataInput, n2 + 1, dw2);
            if (this.b.put(string, eb2) == null) continue;
            dw2.a(288L);
        }
    }

    public Set<String> c() {
        return this.b.keySet();
    }

    public byte a() {
        return 10;
    }

    public void a(String string, eb eb2) {
        this.b.put(string, eb2);
    }

    public void a(String string, byte by2) {
        this.b.put(string, (eb)new dm(by2));
    }

    public void a(String string, short s2) {
        this.b.put(string, (eb)new dz(s2));
    }

    public void a(String string, int n2) {
        this.b.put(string, (eb)new dt(n2));
    }

    public void a(String string, long l2) {
        this.b.put(string, (eb)new dv(l2));
    }

    public void a(String string, float f2) {
        this.b.put(string, (eb)new dr(f2));
    }

    public void a(String string, double d2) {
        this.b.put(string, (eb)new dp(d2));
    }

    public void a(String string, String string2) {
        this.b.put(string, (eb)new ea(string2));
    }

    public void a(String string, byte[] byArray) {
        this.b.put(string, (eb)new dl(byArray));
    }

    public void a(String string, int[] nArray) {
        this.b.put(string, (eb)new ds(nArray));
    }

    public void a(String string, boolean bl2) {
        this.a(string, (byte)(bl2 ? 1 : 0));
    }

    public eb a(String string) {
        return this.b.get(string);
    }

    public byte b(String string) {
        eb eb2 = this.b.get(string);
        return eb2 != null ? eb2.a() : (byte)0;
    }

    public boolean c(String string) {
        return this.b.containsKey(string);
    }

    public boolean b(String string, int n2) {
        byte by2 = this.b(string);
        if (by2 == n2) {
            return true;
        }
        if (n2 != 99) {
            if (by2 > 0) {
                // empty if block
            }
            return false;
        }
        return by2 == 1 || by2 == 2 || by2 == 3 || by2 == 4 || by2 == 5 || by2 == 6;
    }

    public byte d(String string) {
        try {
            return !this.b(string, 99) ? (byte)0 : ((eb.a)this.b.get(string)).f();
        }
        catch (ClassCastException classCastException) {
            return 0;
        }
    }

    public short e(String string) {
        try {
            return !this.b(string, 99) ? (short)0 : ((eb.a)this.b.get(string)).e();
        }
        catch (ClassCastException classCastException) {
            return 0;
        }
    }

    public int f(String string) {
        try {
            return !this.b(string, 99) ? 0 : ((eb.a)this.b.get(string)).d();
        }
        catch (ClassCastException classCastException) {
            return 0;
        }
    }

    public long g(String string) {
        try {
            return !this.b(string, 99) ? 0L : ((eb.a)this.b.get(string)).c();
        }
        catch (ClassCastException classCastException) {
            return 0L;
        }
    }

    public float h(String string) {
        try {
            return !this.b(string, 99) ? 0.0f : ((eb.a)this.b.get(string)).h();
        }
        catch (ClassCastException classCastException) {
            return 0.0f;
        }
    }

    public double i(String string) {
        try {
            return !this.b(string, 99) ? 0.0 : ((eb.a)this.b.get(string)).g();
        }
        catch (ClassCastException classCastException) {
            return 0.0;
        }
    }

    public String j(String string) {
        try {
            return !this.b(string, 8) ? "" : this.b.get(string).a_();
        }
        catch (ClassCastException classCastException) {
            return "";
        }
    }

    public byte[] k(String string) {
        try {
            return !this.b(string, 7) ? new byte[]{} : ((dl)this.b.get(string)).c();
        }
        catch (ClassCastException classCastException) {
            throw new e(this.a(string, 7, classCastException));
        }
    }

    public int[] l(String string) {
        try {
            return !this.b(string, 11) ? new int[]{} : ((ds)this.b.get(string)).c();
        }
        catch (ClassCastException classCastException) {
            throw new e(this.a(string, 11, classCastException));
        }
    }

    public dn m(String string) {
        try {
            return !this.b(string, 10) ? new dn() : (dn)this.b.get(string);
        }
        catch (ClassCastException classCastException) {
            throw new e(this.a(string, 10, classCastException));
        }
    }

    public du c(String string, int n2) {
        try {
            if (this.b(string) != 9) {
                return new du();
            }
            du du2 = (du)this.b.get(string);
            return du2.c() > 0 && du2.f() != n2 ? new du() : du2;
        }
        catch (ClassCastException classCastException) {
            throw new e(this.a(string, 9, classCastException));
        }
    }

    public boolean n(String string) {
        return this.d(string) != 0;
    }

    public void o(String string) {
        this.b.remove(string);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        for (Map.Entry<String, eb> entry : this.b.entrySet()) {
            if (stringBuilder.length() != 1) {
                stringBuilder.append(',');
            }
            stringBuilder.append(entry.getKey()).append(':').append(entry.getValue());
        }
        return stringBuilder.append('}').toString();
    }

    public boolean c_() {
        return this.b.isEmpty();
    }

    private b a(final String string, final int n2, ClassCastException classCastException) {
        b b2 = b.a(classCastException, "Reading NBT data");
        c c2 = b2.a("Corrupt NBT tag", 1);
        c2.a("Tag type found", (Callable)new Callable<String>(){

            public String a() {
                return eb.a[((eb)dn.this.b.get(string)).a()];
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        c2.a("Tag type expected", (Callable)new Callable<String>(){

            public String a() {
                return eb.a[n2];
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        c2.a("Tag name", (Object)string);
        return b2;
    }

    public eb b() {
        dn dn2 = new dn();
        for (String string : this.b.keySet()) {
            dn2.a(string, this.b.get(string).b());
        }
        return dn2;
    }

    public boolean equals(Object object) {
        if (super.equals(object)) {
            dn dn2 = (dn)((Object)object);
            return this.b.entrySet().equals(dn2.b.entrySet());
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode() ^ this.b.hashCode();
    }

    public static void a(String string, eb eb2, DataOutput dataOutput) {
        dataOutput.writeByte(eb2.a());
        if (eb2.a() != 0) {
            dataOutput.writeUTF(string);
            eb2.a(dataOutput);
        }
    }

    private static byte a(DataInput dataInput, dw dw2) {
        return dataInput.readByte();
    }

    private static String b(DataInput dataInput, dw dw2) {
        return dataInput.readUTF();
    }

    static eb a(byte by2, String string, DataInput dataInput, int n2, dw dw2) {
        eb eb2 = eb.a((byte)by2);
        try {
            eb2.a(dataInput, n2, dw2);
            return eb2;
        }
        catch (IOException iOException) {
            b b2 = b.a(iOException, "Loading NBT data");
            c c2 = b2.a("NBT Tag");
            c2.a("Tag name", (Object)string);
            c2.a("Tag type", (Object)by2);
            throw new e(b2);
        }
    }

    public void a(dn dn2) {
        for (String string : dn2.b.keySet()) {
            eb eb2 = dn2.b.get(string);
            if (eb2.a() == 10) {
                if (this.b(string, 10)) {
                    dn dn3 = this.m(string);
                    dn3.a((dn)eb2);
                    continue;
                }
                this.a(string, eb2.b());
                continue;
            }
            this.a(string, eb2.b());
        }
    }
}

