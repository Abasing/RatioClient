/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;

public class go
implements ff<fj> {
    private int a;
    private int b;
    private a c;
    private boolean d;

    public go() {
    }

    public go(amy amy2, boolean bl2, int n2) {
        this.a = amy2.a;
        this.b = amy2.b;
        this.d = bl2;
        this.c = go.a(amy2, bl2, !amy2.p().t.o(), n2);
    }

    @Override
    public void a(em em2) throws IOException {
        this.a = em2.readInt();
        this.b = em2.readInt();
        this.d = em2.readBoolean();
        this.c = new a();
        this.c.b = em2.readShort();
        this.c.a = em2.a();
    }

    @Override
    public void b(em em2) throws IOException {
        em2.writeInt(this.a);
        em2.writeInt(this.b);
        em2.writeBoolean(this.d);
        em2.writeShort((short)(this.c.b & 0xFFFF));
        em2.a(this.c.a);
    }

    @Override
    public void a(fj fj2) {
        fj2.a(this);
    }

    public byte[] a() {
        return this.c.a;
    }

    protected static int a(int n2, boolean bl2, boolean bl3) {
        int n3 = n2 * 2 * 16 * 16 * 16;
        cfr_renamed_1 = n2 * 16 * 16 * 16 / 2;
        cfr_renamed_1 = bl2 ? n2 * 16 * 16 * 16 / 2 : 0;
        cfr_renamed_1 = bl3 ? 256 : 0;
        return n3 + cfr_renamed_1 + cfr_renamed_1 + cfr_renamed_1;
    }

    public static a a(amy amy2, boolean bl22, boolean bl32, int n2) {
        boolean bl22;
        boolean bl32;
        int cfr_renamed_4;
        amz[] amzArray = amy2.h();
        a cfr_renamed_0 = new a();
        ArrayList cfr_renamed_2 = Lists.newArrayList();
        for (cfr_renamed_4 = 0; cfr_renamed_4 < amzArray.length; ++cfr_renamed_4) {
            amz amz2 = amzArray[cfr_renamed_4];
            if (amz2 == null || bl22 && amz2.a() || (n2 & 1 << cfr_renamed_4) == 0) continue;
            cfr_renamed_0.b |= 1 << cfr_renamed_4;
            cfr_renamed_2.add(amz2);
        }
        cfr_renamed_0.a = new byte[go.a(Integer.bitCount(cfr_renamed_0.b), bl32, bl22)];
        cfr_renamed_4 = 0;
        for (amz amz3 : cfr_renamed_2) {
            for (char c2 : cfr_renamed_1 = amz3.g()) {
                cfr_renamed_0.a[cfr_renamed_4++] = (byte)(c2 & 0xFF);
                cfr_renamed_0.a[cfr_renamed_4++] = (byte)(c2 >> 8 & 0xFF);
            }
        }
        for (amz amz3 : cfr_renamed_2) {
            cfr_renamed_4 = go.a(amz3.h().a(), cfr_renamed_0.a, cfr_renamed_4);
        }
        if (bl32) {
            for (amz amz3 : cfr_renamed_2) {
                cfr_renamed_4 = go.a(amz3.i().a(), cfr_renamed_0.a, cfr_renamed_4);
            }
        }
        if (bl22) {
            go.a(amy2.k(), cfr_renamed_0.a, cfr_renamed_4);
        }
        return cfr_renamed_0;
    }

    private static int a(byte[] byArray, byte[] byArray2, int n2) {
        System.arraycopy(byArray, 0, byArray2, n2, byArray.length);
        return n2 + byArray.length;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.c.b;
    }

    public boolean e() {
        return this.d;
    }

    public static class a {
        public byte[] a;
        public int b;
    }
}

