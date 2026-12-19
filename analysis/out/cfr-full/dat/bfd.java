/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  avd
 *  bmu
 *  bmv
 *  bmv$b
 *  cj
 *  com.google.common.primitives.Floats
 *  ns
 *  org.apache.logging.log4j.LogManager
 */
import com.google.common.primitives.Floats;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import net.badlion.clientcommon.util.bE;
import org.apache.logging.log4j.LogManager;

public class bfd {
    protected ByteBuffer a;
    protected IntBuffer b;
    private ShortBuffer c;
    private FloatBuffer d;
    protected int e;
    private bmv f;
    private int g;
    private boolean h;
    private int i;
    private double j;
    private double k;
    private double l;
    private bmu m;
    public boolean n;
    public cj currentFluid;

    public bfd(int n2) {
        this.a = avd.c((int)(n2 * 4));
        this.b = this.a.asIntBuffer();
        this.c = this.a.asShortBuffer();
        this.d = this.a.asFloatBuffer();
    }

    public void b(int n2) {
        if (n2 > this.b.remaining()) {
            int n3 = this.a.capacity();
            int n4 = n3 % 0x200000;
            int n5 = n4 + (((this.b.position() + n2) * 4 - n4) / 0x200000 + 1) * 0x200000;
            LogManager.getLogger().warn("Needed to grow BufferBuilder buffer: Old size " + n3 + " bytes, new size " + n5 + " bytes.");
            int n6 = this.b.position();
            ByteBuffer byteBuffer = avd.c((int)n5);
            this.a.position(0);
            byteBuffer.put(this.a);
            byteBuffer.rewind();
            this.a = byteBuffer;
            this.d = this.a.asFloatBuffer().asReadOnlyBuffer();
            this.b = this.a.asIntBuffer();
            this.b.position(n6);
            this.c = this.a.asShortBuffer();
            this.c.position(n6 << 1);
        }
    }

    public void a(float f2, float f3, float f4) {
        int n2 = this.e / 4;
        final float[] fArray = new float[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            fArray[i2] = bfd.a(this.d, (float)((double)f2 + this.j), (float)((double)f3 + this.k), (float)((double)f4 + this.l), this.m.f(), i2 * this.m.g());
        }
        Integer[] integerArray = new Integer[n2];
        for (int i3 = 0; i3 < integerArray.length; ++i3) {
            integerArray[i3] = i3;
        }
        Arrays.sort(integerArray, new Comparator<Integer>(){

            public int a(Integer n2, Integer n3) {
                return Floats.compare((float)fArray[n3], (float)fArray[n2]);
            }

            @Override
            public /* synthetic */ int compare(Object object, Object object2) {
                return this.a((Integer)object, (Integer)object2);
            }
        });
        BitSet bitSet = new BitSet();
        int n3 = this.m.g();
        int[] nArray = new int[n3];
        int n4 = 0;
        while ((n4 = bitSet.nextClearBit(n4)) < integerArray.length) {
            int n5 = integerArray[n4];
            if (n5 != n4) {
                this.b.limit(n5 * n3 + n3);
                this.b.position(n5 * n3);
                this.b.get(nArray);
                int n6 = n5;
                int n7 = integerArray[n5];
                while (n6 != n4) {
                    this.b.limit(n7 * n3 + n3);
                    this.b.position(n7 * n3);
                    IntBuffer intBuffer = this.b.slice();
                    this.b.limit(n6 * n3 + n3);
                    this.b.position(n6 * n3);
                    this.b.put(intBuffer);
                    bitSet.set(n6);
                    n6 = n7;
                    n7 = integerArray[n7];
                }
                this.b.limit(n4 * n3 + n3);
                this.b.position(n4 * n3);
                this.b.put(nArray);
            }
            bitSet.set(n4);
            ++n4;
        }
    }

    public a a() {
        this.b.rewind();
        int n2 = this.j();
        this.b.limit(n2);
        int[] nArray = new int[n2];
        this.b.get(nArray);
        this.b.limit(this.b.capacity());
        this.b.position(n2);
        return new a(nArray, new bmu(this.m));
    }

    private int j() {
        return this.e * this.m.f();
    }

    private static float a(FloatBuffer floatBuffer, float f2, float f3, float f4, int n2, int n3) {
        float f5 = floatBuffer.get(n3 + n2 * 0 + 0);
        float f6 = floatBuffer.get(n3 + n2 * 0 + 1);
        float f7 = floatBuffer.get(n3 + n2 * 0 + 2);
        float f8 = floatBuffer.get(n3 + n2 * 1 + 0);
        float f9 = floatBuffer.get(n3 + n2 * 1 + 1);
        float f10 = floatBuffer.get(n3 + n2 * 1 + 2);
        float f11 = floatBuffer.get(n3 + n2 * 2 + 0);
        float f12 = floatBuffer.get(n3 + n2 * 2 + 1);
        float f13 = floatBuffer.get(n3 + n2 * 2 + 2);
        float f14 = floatBuffer.get(n3 + n2 * 3 + 0);
        float f15 = floatBuffer.get(n3 + n2 * 3 + 1);
        float f16 = floatBuffer.get(n3 + n2 * 3 + 2);
        float f17 = (f5 + f8 + f11 + f14) * 0.25f - f2;
        float f18 = (f6 + f9 + f12 + f15) * 0.25f - f3;
        float f19 = (f7 + f10 + f13 + f16) * 0.25f - f4;
        return f17 * f17 + f18 * f18 + f19 * f19;
    }

    public void a(a a2) {
        this.b.clear();
        this.b(a2.a().length);
        this.b.put(a2.a());
        this.e = a2.b();
        this.m = new bmu(a2.c());
    }

    public void b() {
        this.e = 0;
        this.f = null;
        this.g = 0;
    }

    public void a(int n2, bmu bmu2) {
        if (this.n) {
            throw new IllegalStateException("Already building!");
        }
        this.n = true;
        this.b();
        this.i = n2;
        this.m = bmu2;
        this.f = bmu2.c(this.g);
        this.h = false;
        this.a.limit(this.a.capacity());
    }

    public bfd a(double d2, double d3) {
        if (bE.R(this)) {
            bE.af((float)d2, (float)d3);
            return this;
        }
        int n2 = this.e * this.m.g() + this.m.d(this.g);
        switch (this.f.a()) {
            case a: {
                this.a.putFloat(n2, (float)d2);
                this.a.putFloat(n2 + 4, (float)d3);
                break;
            }
            case f: 
            case g: {
                this.a.putInt(n2, (int)d2);
                this.a.putInt(n2 + 4, (int)d3);
                break;
            }
            case d: 
            case e: {
                this.a.putShort(n2, (short)d3);
                this.a.putShort(n2 + 2, (short)d2);
                break;
            }
            case b: 
            case c: {
                this.a.put(n2, (byte)d3);
                this.a.put(n2 + 1, (byte)d2);
            }
        }
        this.k();
        return this;
    }

    public bfd a(int n2, int n3) {
        if (bE.R(this)) {
            bE.cd(n2, n3);
            return this;
        }
        int n4 = this.e * this.m.g() + this.m.d(this.g);
        switch (this.f.a()) {
            case a: {
                this.a.putFloat(n4, n2);
                this.a.putFloat(n4 + 4, n3);
                break;
            }
            case f: 
            case g: {
                this.a.putInt(n4, n2);
                this.a.putInt(n4 + 4, n3);
                break;
            }
            case d: 
            case e: {
                this.a.putShort(n4, (short)n3);
                this.a.putShort(n4 + 2, (short)n2);
                break;
            }
            case b: 
            case c: {
                this.a.put(n4, (byte)n3);
                this.a.put(n4 + 1, (byte)n2);
            }
        }
        this.k();
        return this;
    }

    public void a(int n2, int n3, int n4, int n5) {
        int n6 = (this.e - 4) * this.m.f() + this.m.b(1) / 4;
        int n7 = this.m.g() >> 2;
        this.b.put(n6, n2);
        this.b.put(n6 + n7, n3);
        this.b.put(n6 + n7 * 2, n4);
        this.b.put(n6 + n7 * 3, n5);
    }

    public void a(double d2, double d3, double d4) {
        int n2 = this.m.f();
        int n3 = (this.e - 4) * n2;
        for (int i2 = 0; i2 < 4; ++i2) {
            int n4 = n3 + i2 * n2;
            int n5 = n4 + 1;
            int n6 = n5 + 1;
            this.b.put(n4, Float.floatToRawIntBits((float)(d2 + this.j) + Float.intBitsToFloat(this.b.get(n4))));
            this.b.put(n5, Float.floatToRawIntBits((float)(d3 + this.k) + Float.intBitsToFloat(this.b.get(n5))));
            this.b.put(n6, Float.floatToRawIntBits((float)(d4 + this.l) + Float.intBitsToFloat(this.b.get(n6))));
        }
    }

    private int c(int n2) {
        return ((this.e - n2) * this.m.g() + this.m.e()) / 4;
    }

    public void a(float f2, float f3, float f4, int n2) {
        int n3 = this.c(n2);
        int n4 = -1;
        if (!this.h) {
            n4 = this.b.get(n3);
            if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                int n5 = (int)((float)(n4 & 0xFF) * f2);
                int n6 = (int)((float)(n4 >> 8 & 0xFF) * f3);
                int n7 = (int)((float)(n4 >> 16 & 0xFF) * f4);
                n4 &= 0xFF000000;
                n4 = n4 | n7 << 16 | n6 << 8 | n5;
            } else {
                int n8 = (int)((float)(n4 >> 24 & 0xFF) * f2);
                int n9 = (int)((float)(n4 >> 16 & 0xFF) * f3);
                int n10 = (int)((float)(n4 >> 8 & 0xFF) * f4);
                n4 &= 0xFF;
                n4 = n4 | n8 << 24 | n9 << 16 | n10 << 8;
            }
        }
        this.b.put(n3, n4);
    }

    private void b(int n2, int n3) {
        int n4 = this.c(n3);
        int n5 = n2 >> 16 & 0xFF;
        int n6 = n2 >> 8 & 0xFF;
        int n7 = n2 & 0xFF;
        int n8 = n2 >> 24 & 0xFF;
        this.a(n4, n5, n6, n7, n8);
    }

    public void b(float f2, float f3, float f4, int n2) {
        int n3 = this.c(n2);
        int n4 = ns.a((int)((int)(f2 * 255.0f)), (int)0, (int)255);
        int n5 = ns.a((int)((int)(f3 * 255.0f)), (int)0, (int)255);
        int n6 = ns.a((int)((int)(f4 * 255.0f)), (int)0, (int)255);
        this.a(n3, n4, n5, n6, 255);
    }

    private void a(int n2, int n3, int n4, int n5, int n6) {
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            this.b.put(n2, n6 << 24 | n5 << 16 | n4 << 8 | n3);
        } else {
            this.b.put(n2, n3 << 24 | n4 << 16 | n5 << 8 | n6);
        }
    }

    public void setColorRGBA_I(int n2, int n3) {
        int n4 = n2 >> 16 & 0xFF;
        int n5 = n2 >> 8 & 0xFF;
        int n6 = n2 & 0xFF;
        this.b((float)n4, (float)n5, (float)n6, n3);
    }

    public void c() {
        this.h = true;
    }

    public bfd a(float f2, float f3, float f4, float f5) {
        if (bE.R(this)) {
            bE.I(f2, f3, f4, f5);
            return this;
        }
        return this.b((int)(f2 * 255.0f), (int)(f3 * 255.0f), (int)(f4 * 255.0f), (int)(f5 * 255.0f));
    }

    public bfd b(int n2, int n3, int n4, int n5) {
        if (this.h) {
            return this;
        }
        int n6 = this.e * this.m.g() + this.m.d(this.g);
        switch (this.f.a()) {
            case a: {
                this.a.putFloat(n6, (float)n2 / 255.0f);
                this.a.putFloat(n6 + 4, (float)n3 / 255.0f);
                this.a.putFloat(n6 + 8, (float)n4 / 255.0f);
                this.a.putFloat(n6 + 12, (float)n5 / 255.0f);
                break;
            }
            case f: 
            case g: {
                this.a.putFloat(n6, n2);
                this.a.putFloat(n6 + 4, n3);
                this.a.putFloat(n6 + 8, n4);
                this.a.putFloat(n6 + 12, n5);
                break;
            }
            case d: 
            case e: {
                this.a.putShort(n6, (short)n2);
                this.a.putShort(n6 + 2, (short)n3);
                this.a.putShort(n6 + 4, (short)n4);
                this.a.putShort(n6 + 6, (short)n5);
                break;
            }
            case b: 
            case c: {
                if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                    this.a.put(n6, (byte)n2);
                    this.a.put(n6 + 1, (byte)n3);
                    this.a.put(n6 + 2, (byte)n4);
                    this.a.put(n6 + 3, (byte)n5);
                    break;
                }
                this.a.put(n6, (byte)n5);
                this.a.put(n6 + 1, (byte)n4);
                this.a.put(n6 + 2, (byte)n3);
                this.a.put(n6 + 3, (byte)n2);
            }
        }
        this.k();
        return this;
    }

    public void a(int[] nArray) {
        this.b(nArray.length);
        this.b.position(this.j());
        this.b.put(nArray);
        this.e += nArray.length / this.m.f();
    }

    public void d() {
        if (bE.R(this)) {
            if (bE.bCz()) {
                this.addParticleInfo(bE.bCA());
            }
            return;
        }
        ++this.e;
        this.b(this.m.f());
    }

    public bfd b(double d2, double d3, double d4) {
        if (bE.R(this)) {
            bE.O((float)d2, (float)d3, (float)d4);
            return this;
        }
        int n2 = this.e * this.m.g() + this.m.d(this.g);
        switch (this.f.a()) {
            case a: {
                this.a.putFloat(n2, (float)(d2 + this.j));
                this.a.putFloat(n2 + 4, (float)(d3 + this.k));
                this.a.putFloat(n2 + 8, (float)(d4 + this.l));
                break;
            }
            case f: 
            case g: {
                this.a.putInt(n2, Float.floatToRawIntBits((float)(d2 + this.j)));
                this.a.putInt(n2 + 4, Float.floatToRawIntBits((float)(d3 + this.k)));
                this.a.putInt(n2 + 8, Float.floatToRawIntBits((float)(d4 + this.l)));
                break;
            }
            case d: 
            case e: {
                this.a.putShort(n2, (short)(d2 + this.j));
                this.a.putShort(n2 + 2, (short)(d3 + this.k));
                this.a.putShort(n2 + 4, (short)(d4 + this.l));
                break;
            }
            case b: 
            case c: {
                this.a.put(n2, (byte)(d2 + this.j));
                this.a.put(n2 + 1, (byte)(d3 + this.k));
                this.a.put(n2 + 2, (byte)(d4 + this.l));
            }
        }
        this.k();
        return this;
    }

    public void b(float f2, float f3, float f4) {
        int n2 = (byte)(f2 * 127.0f) & 0xFF;
        int n3 = (byte)(f3 * 127.0f) & 0xFF;
        int n4 = (byte)(f4 * 127.0f) & 0xFF;
        int n5 = n2 | n3 << 8 | n4 << 16;
        int n6 = this.m.g() >> 2;
        int n7 = (this.e - 4) * n6 + this.m.c() / 4;
        this.b.put(n7, n5);
        this.b.put(n7 + n6, n5);
        this.b.put(n7 + n6 * 2, n5);
        this.b.put(n7 + n6 * 3, n5);
    }

    private void k() {
        ++this.g;
        this.g %= this.m.i();
        this.f = this.m.c(this.g);
        if (this.f.b() == bmv.b.g) {
            this.k();
        }
    }

    public bfd c(float f2, float f3, float f4) {
        int n2 = this.e * this.m.g() + this.m.d(this.g);
        switch (this.f.a()) {
            case a: {
                this.a.putFloat(n2, f2);
                this.a.putFloat(n2 + 4, f3);
                this.a.putFloat(n2 + 8, f4);
                break;
            }
            case f: 
            case g: {
                this.a.putInt(n2, (int)f2);
                this.a.putInt(n2 + 4, (int)f3);
                this.a.putInt(n2 + 8, (int)f4);
                break;
            }
            case d: 
            case e: {
                this.a.putShort(n2, (short)((int)f2 * Short.MAX_VALUE & 0xFFFF));
                this.a.putShort(n2 + 2, (short)((int)f3 * Short.MAX_VALUE & 0xFFFF));
                this.a.putShort(n2 + 4, (short)((int)f4 * Short.MAX_VALUE & 0xFFFF));
                break;
            }
            case b: 
            case c: {
                this.a.put(n2, (byte)((int)f2 * 127 & 0xFF));
                this.a.put(n2 + 1, (byte)((int)f3 * 127 & 0xFF));
                this.a.put(n2 + 2, (byte)((int)f4 * 127 & 0xFF));
            }
        }
        this.k();
        return this;
    }

    public void c(double d2, double d3, double d4) {
        this.j = d2;
        this.k = d3;
        this.l = d4;
    }

    public void e() {
        if (!this.n) {
            throw new IllegalStateException("Not building!");
        }
        this.n = false;
        this.a.position(0);
        this.a.limit(this.j() * 4);
    }

    public ByteBuffer f() {
        return this.a;
    }

    public bmu g() {
        return this.m;
    }

    public int h() {
        return this.e;
    }

    public int i() {
        return this.i;
    }

    public void a(int n2) {
        for (int i2 = 0; i2 < 4; ++i2) {
            this.b(n2, i2 + 1);
        }
    }

    public void d(float f2, float f3, float f4) {
        for (int i2 = 0; i2 < 4; ++i2) {
            this.b(f2, f3, f4, i2 + 1);
        }
    }

    public void addParticleInfo(float[] fArray) {
        this.d.position(this.j());
        this.d.put(fArray);
        this.e += fArray.length / this.m.f();
    }

    public static boolean modifiesChunkRendering() {
        return false;
    }

    public class a {
        private final int[] b;
        private final bmu c;

        public a(int[] nArray, bmu bmu2) {
            this.b = nArray;
            this.c = bmu2;
        }

        public int[] a() {
            return this.b;
        }

        public int b() {
            return this.b.length / this.c.f();
        }

        public bmu c() {
            return this.c;
        }
    }
}

