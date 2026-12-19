/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.lwjgl.BufferUtils
 */
import com.google.common.collect.Maps;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.BufferUtils;

public class blt {
    private final a a;
    private final String b;
    private int c;
    private int d = 0;

    private blt(a a2, int n2, String string) {
        this.a = a2;
        this.c = n2;
        this.b = string;
    }

    public void a(blq blq2) {
        ++this.d;
        bqs.b(blq2.h(), this.c);
    }

    public void b(blq blq2) {
        --this.d;
        if (this.d <= 0) {
            bqs.a(this.c);
            this.a.d().remove(this.b);
        }
    }

    public String a() {
        return this.b;
    }

    public static blt a(bni bni2, a a2, String string) throws IOException {
        blt blt2 = a2.d().get(string);
        if (blt2 == null) {
            jy jy2 = new jy("shaders/program/" + string + a2.b());
            BufferedInputStream cfr_renamed_0 = new BufferedInputStream(bni2.a(jy2).b());
            byte[] cfr_renamed_2 = blt.a(cfr_renamed_0);
            ByteBuffer cfr_renamed_4 = BufferUtils.createByteBuffer((int)cfr_renamed_2.length);
            cfr_renamed_4.put(cfr_renamed_2);
            cfr_renamed_4.position(0);
            int cfr_renamed_5 = bqs.b(a2.c());
            bqs.a(cfr_renamed_5, cfr_renamed_4);
            bqs.c(cfr_renamed_5);
            if (bqs.c(cfr_renamed_5, bqs.n) == 0) {
                String string2 = StringUtils.trim((String)bqs.d(cfr_renamed_5, 32768));
                kc cfr_renamed_6 = new kc("Couldn't compile " + a2.a() + " program: " + string2);
                cfr_renamed_6.b(jy2.a());
                throw cfr_renamed_6;
            }
            blt2 = new blt(a2, cfr_renamed_5, string);
            a2.d().put(string, blt2);
        }
        return blt2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected static byte[] a(BufferedInputStream bufferedInputStream) throws IOException {
        try {
            byte[] byArray = IOUtils.toByteArray((InputStream)bufferedInputStream);
            return byArray;
        }
        finally {
            bufferedInputStream.close();
        }
    }

    public static enum a {
        a("vertex", ".vsh", bqs.o),
        b("fragment", ".fsh", bqs.p);

        private final String c;
        private final String d;
        private final int e;
        private final Map<String, blt> f = Maps.newHashMap();

        private a(String string2, String string3, int n3) {
            this.c = string2;
            this.d = string3;
            this.e = n3;
        }

        public String a() {
            return this.c;
        }

        protected String b() {
            return this.d;
        }

        protected int c() {
            return this.e;
        }

        protected Map<String, blt> d() {
            return this.f;
        }
    }
}

