import com.google.common.primitives.Floats;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import org.apache.logging.log4j.LogManager;

public class bfd {
   private ByteBuffer a;
   private IntBuffer b;
   private ShortBuffer c;
   private FloatBuffer d;
   private int e;
   private bmv f;
   private int g;
   private boolean h;
   private int i;
   private double j;
   private double k;
   private double l;
   private bmu m;
   private boolean n;

   public bfd(int var1) {
      this.a = avd.c(☃ * 4);
      this.b = this.a.asIntBuffer();
      this.c = this.a.asShortBuffer();
      this.d = this.a.asFloatBuffer();
   }

   private void b(int var1) {
      if (☃ > this.b.remaining()) {
         int ☃ = this.a.capacity();
         int ☃x = ☃ % 2097152;
         int ☃xx = ☃x + (((this.b.position() + ☃) * 4 - ☃x) / 2097152 + 1) * 2097152;
         LogManager.getLogger().warn("Needed to grow BufferBuilder buffer: Old size " + ☃ + " bytes, new size " + ☃xx + " bytes.");
         int ☃xxx = this.b.position();
         ByteBuffer ☃xxxx = avd.c(☃xx);
         ((Buffer)this.a).position(0);
         ☃xxxx.put(this.a);
         ((Buffer)☃xxxx).rewind();
         this.a = ☃xxxx;
         this.d = this.a.asFloatBuffer().asReadOnlyBuffer();
         this.b = this.a.asIntBuffer();
         ((Buffer)this.b).position(☃xxx);
         this.c = this.a.asShortBuffer();
         ((Buffer)this.c).position(☃xxx << 1);
      }
   }

   public void a(float var1, float var2, float var3) {
      int ☃ = this.e / 4;
      final float[] ☃x = new float[☃];

      for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
         ☃x[☃xx] = a(this.d, (float)(☃ + this.j), (float)(☃ + this.k), (float)(☃ + this.l), this.m.f(), ☃xx * this.m.g());
      }

      Integer[] ☃xx = new Integer[☃];

      for (int ☃xxx = 0; ☃xxx < ☃xx.length; ☃xxx++) {
         ☃xx[☃xxx] = ☃xxx;
      }

      Arrays.sort(☃xx, new Comparator<Integer>() {
         public int a(Integer var1, Integer var2x) {
            return Floats.compare(☃[var2x], ☃[☃]);
         }
      });
      BitSet ☃xxx = new BitSet();
      int ☃xxxx = this.m.g();
      int[] ☃xxxxx = new int[☃xxxx];

      for (int ☃xxxxxx = 0; (☃xxxxxx = ☃xxx.nextClearBit(☃xxxxxx)) < ☃xx.length; ☃xxxxxx++) {
         int ☃xxxxxxx = ☃xx[☃xxxxxx];
         if (☃xxxxxxx != ☃xxxxxx) {
            ((Buffer)this.b).limit(☃xxxxxxx * ☃xxxx + ☃xxxx);
            ((Buffer)this.b).position(☃xxxxxxx * ☃xxxx);
            this.b.get(☃xxxxx);
            int ☃xxxxxxxx = ☃xxxxxxx;

            for (int ☃xxxxxxxxx = ☃xx[☃xxxxxxx]; ☃xxxxxxxx != ☃xxxxxx; ☃xxxxxxxxx = ☃xx[☃xxxxxxxxx]) {
               ((Buffer)this.b).limit(☃xxxxxxxxx * ☃xxxx + ☃xxxx);
               ((Buffer)this.b).position(☃xxxxxxxxx * ☃xxxx);
               IntBuffer ☃xxxxxxxxxx = this.b.slice();
               ((Buffer)this.b).limit(☃xxxxxxxx * ☃xxxx + ☃xxxx);
               ((Buffer)this.b).position(☃xxxxxxxx * ☃xxxx);
               this.b.put(☃xxxxxxxxxx);
               ☃xxx.set(☃xxxxxxxx);
               ☃xxxxxxxx = ☃xxxxxxxxx;
            }

            ((Buffer)this.b).limit(☃xxxxxx * ☃xxxx + ☃xxxx);
            ((Buffer)this.b).position(☃xxxxxx * ☃xxxx);
            this.b.put(☃xxxxx);
         }

         ☃xxx.set(☃xxxxxx);
      }
   }

   public bfd.a a() {
      ((Buffer)this.b).rewind();
      int ☃ = this.j();
      ((Buffer)this.b).limit(☃);
      int[] ☃x = new int[☃];
      this.b.get(☃x);
      ((Buffer)this.b).limit(this.b.capacity());
      ((Buffer)this.b).position(☃);
      return new bfd.a(☃x, new bmu(this.m));
   }

   private int j() {
      return this.e * this.m.f();
   }

   private static float a(FloatBuffer var0, float var1, float var2, float var3, int var4, int var5) {
      float ☃ = ☃.get(☃ + ☃ * 0 + 0);
      float ☃x = ☃.get(☃ + ☃ * 0 + 1);
      float ☃xx = ☃.get(☃ + ☃ * 0 + 2);
      float ☃xxx = ☃.get(☃ + ☃ * 1 + 0);
      float ☃xxxx = ☃.get(☃ + ☃ * 1 + 1);
      float ☃xxxxx = ☃.get(☃ + ☃ * 1 + 2);
      float ☃xxxxxx = ☃.get(☃ + ☃ * 2 + 0);
      float ☃xxxxxxx = ☃.get(☃ + ☃ * 2 + 1);
      float ☃xxxxxxxx = ☃.get(☃ + ☃ * 2 + 2);
      float ☃xxxxxxxxx = ☃.get(☃ + ☃ * 3 + 0);
      float ☃xxxxxxxxxx = ☃.get(☃ + ☃ * 3 + 1);
      float ☃xxxxxxxxxxx = ☃.get(☃ + ☃ * 3 + 2);
      float ☃xxxxxxxxxxxx = (☃ + ☃xxx + ☃xxxxxx + ☃xxxxxxxxx) * 0.25F - ☃;
      float ☃xxxxxxxxxxxxx = (☃x + ☃xxxx + ☃xxxxxxx + ☃xxxxxxxxxx) * 0.25F - ☃;
      float ☃xxxxxxxxxxxxxx = (☃xx + ☃xxxxx + ☃xxxxxxxx + ☃xxxxxxxxxxx) * 0.25F - ☃;
      return ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxx * ☃xxxxxxxxxxxxx + ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx;
   }

   public void a(bfd.a var1) {
      ((Buffer)this.b).clear();
      this.b(☃.a().length);
      this.b.put(☃.a());
      this.e = ☃.b();
      this.m = new bmu(☃.c());
   }

   public void b() {
      this.e = 0;
      this.f = null;
      this.g = 0;
   }

   public void a(int var1, bmu var2) {
      if (this.n) {
         throw new IllegalStateException("Already building!");
      } else {
         this.n = true;
         this.b();
         this.i = ☃;
         this.m = ☃;
         this.f = ☃.c(this.g);
         this.h = false;
         ((Buffer)this.a).limit(this.a.capacity());
      }
   }

   public bfd a(double var1, double var3) {
      int ☃ = this.e * this.m.g() + this.m.d(this.g);
      switch (this.f.a()) {
         case a:
            this.a.putFloat(☃, (float)☃);
            this.a.putFloat(☃ + 4, (float)☃);
            break;
         case f:
         case g:
            this.a.putInt(☃, (int)☃);
            this.a.putInt(☃ + 4, (int)☃);
            break;
         case d:
         case e:
            this.a.putShort(☃, (short)☃);
            this.a.putShort(☃ + 2, (short)☃);
            break;
         case b:
         case c:
            this.a.put(☃, (byte)☃);
            this.a.put(☃ + 1, (byte)☃);
      }

      this.k();
      return this;
   }

   public bfd a(int var1, int var2) {
      int ☃ = this.e * this.m.g() + this.m.d(this.g);
      switch (this.f.a()) {
         case a:
            this.a.putFloat(☃, ☃);
            this.a.putFloat(☃ + 4, ☃);
            break;
         case f:
         case g:
            this.a.putInt(☃, ☃);
            this.a.putInt(☃ + 4, ☃);
            break;
         case d:
         case e:
            this.a.putShort(☃, (short)☃);
            this.a.putShort(☃ + 2, (short)☃);
            break;
         case b:
         case c:
            this.a.put(☃, (byte)☃);
            this.a.put(☃ + 1, (byte)☃);
      }

      this.k();
      return this;
   }

   public void a(int var1, int var2, int var3, int var4) {
      int ☃ = (this.e - 4) * this.m.f() + this.m.b(1) / 4;
      int ☃x = this.m.g() >> 2;
      this.b.put(☃, ☃);
      this.b.put(☃ + ☃x, ☃);
      this.b.put(☃ + ☃x * 2, ☃);
      this.b.put(☃ + ☃x * 3, ☃);
   }

   public void a(double var1, double var3, double var5) {
      int ☃ = this.m.f();
      int ☃x = (this.e - 4) * ☃;

      for (int ☃xx = 0; ☃xx < 4; ☃xx++) {
         int ☃xxx = ☃x + ☃xx * ☃;
         int ☃xxxx = ☃xxx + 1;
         int ☃xxxxx = ☃xxxx + 1;
         this.b.put(☃xxx, Float.floatToRawIntBits((float)(☃ + this.j) + Float.intBitsToFloat(this.b.get(☃xxx))));
         this.b.put(☃xxxx, Float.floatToRawIntBits((float)(☃ + this.k) + Float.intBitsToFloat(this.b.get(☃xxxx))));
         this.b.put(☃xxxxx, Float.floatToRawIntBits((float)(☃ + this.l) + Float.intBitsToFloat(this.b.get(☃xxxxx))));
      }
   }

   private int c(int var1) {
      return ((this.e - ☃) * this.m.g() + this.m.e()) / 4;
   }

   public void a(float var1, float var2, float var3, int var4) {
      int ☃ = this.c(☃);
      int ☃x = -1;
      if (!this.h) {
         ☃x = this.b.get(☃);
         if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            int ☃xx = (int)((☃x & 0xFF) * ☃);
            int ☃xxx = (int)((☃x >> 8 & 0xFF) * ☃);
            int ☃xxxx = (int)((☃x >> 16 & 0xFF) * ☃);
            ☃x &= -16777216;
            ☃x |= ☃xxxx << 16 | ☃xxx << 8 | ☃xx;
         } else {
            int ☃xx = (int)((☃x >> 24 & 0xFF) * ☃);
            int ☃xxx = (int)((☃x >> 16 & 0xFF) * ☃);
            int ☃xxxx = (int)((☃x >> 8 & 0xFF) * ☃);
            ☃x &= 255;
            ☃x |= ☃xx << 24 | ☃xxx << 16 | ☃xxxx << 8;
         }
      }

      this.b.put(☃, ☃x);
   }

   private void b(int var1, int var2) {
      int ☃ = this.c(☃);
      int ☃x = ☃ >> 16 & 0xFF;
      int ☃xx = ☃ >> 8 & 0xFF;
      int ☃xxx = ☃ & 0xFF;
      int ☃xxxx = ☃ >> 24 & 0xFF;
      this.a(☃, ☃x, ☃xx, ☃xxx, ☃xxxx);
   }

   public void b(float var1, float var2, float var3, int var4) {
      int ☃ = this.c(☃);
      int ☃x = ns.a((int)(☃ * 255.0F), 0, 255);
      int ☃xx = ns.a((int)(☃ * 255.0F), 0, 255);
      int ☃xxx = ns.a((int)(☃ * 255.0F), 0, 255);
      this.a(☃, ☃x, ☃xx, ☃xxx, 255);
   }

   private void a(int var1, int var2, int var3, int var4, int var5) {
      if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
         this.b.put(☃, ☃ << 24 | ☃ << 16 | ☃ << 8 | ☃);
      } else {
         this.b.put(☃, ☃ << 24 | ☃ << 16 | ☃ << 8 | ☃);
      }
   }

   public void c() {
      this.h = true;
   }

   public bfd a(float var1, float var2, float var3, float var4) {
      return this.b((int)(☃ * 255.0F), (int)(☃ * 255.0F), (int)(☃ * 255.0F), (int)(☃ * 255.0F));
   }

   public bfd b(int var1, int var2, int var3, int var4) {
      if (this.h) {
         return this;
      } else {
         int ☃ = this.e * this.m.g() + this.m.d(this.g);
         switch (this.f.a()) {
            case a:
               this.a.putFloat(☃, ☃ / 255.0F);
               this.a.putFloat(☃ + 4, ☃ / 255.0F);
               this.a.putFloat(☃ + 8, ☃ / 255.0F);
               this.a.putFloat(☃ + 12, ☃ / 255.0F);
               break;
            case f:
            case g:
               this.a.putFloat(☃, ☃);
               this.a.putFloat(☃ + 4, ☃);
               this.a.putFloat(☃ + 8, ☃);
               this.a.putFloat(☃ + 12, ☃);
               break;
            case d:
            case e:
               this.a.putShort(☃, (short)☃);
               this.a.putShort(☃ + 2, (short)☃);
               this.a.putShort(☃ + 4, (short)☃);
               this.a.putShort(☃ + 6, (short)☃);
               break;
            case b:
            case c:
               if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                  this.a.put(☃, (byte)☃);
                  this.a.put(☃ + 1, (byte)☃);
                  this.a.put(☃ + 2, (byte)☃);
                  this.a.put(☃ + 3, (byte)☃);
               } else {
                  this.a.put(☃, (byte)☃);
                  this.a.put(☃ + 1, (byte)☃);
                  this.a.put(☃ + 2, (byte)☃);
                  this.a.put(☃ + 3, (byte)☃);
               }
         }

         this.k();
         return this;
      }
   }

   public void a(int[] var1) {
      this.b(☃.length);
      ((Buffer)this.b).position(this.j());
      this.b.put(☃);
      this.e = this.e + ☃.length / this.m.f();
   }

   public void d() {
      this.e++;
      this.b(this.m.f());
   }

   public bfd b(double var1, double var3, double var5) {
      int ☃ = this.e * this.m.g() + this.m.d(this.g);
      switch (this.f.a()) {
         case a:
            this.a.putFloat(☃, (float)(☃ + this.j));
            this.a.putFloat(☃ + 4, (float)(☃ + this.k));
            this.a.putFloat(☃ + 8, (float)(☃ + this.l));
            break;
         case f:
         case g:
            this.a.putInt(☃, Float.floatToRawIntBits((float)(☃ + this.j)));
            this.a.putInt(☃ + 4, Float.floatToRawIntBits((float)(☃ + this.k)));
            this.a.putInt(☃ + 8, Float.floatToRawIntBits((float)(☃ + this.l)));
            break;
         case d:
         case e:
            this.a.putShort(☃, (short)(☃ + this.j));
            this.a.putShort(☃ + 2, (short)(☃ + this.k));
            this.a.putShort(☃ + 4, (short)(☃ + this.l));
            break;
         case b:
         case c:
            this.a.put(☃, (byte)(☃ + this.j));
            this.a.put(☃ + 1, (byte)(☃ + this.k));
            this.a.put(☃ + 2, (byte)(☃ + this.l));
      }

      this.k();
      return this;
   }

   public void b(float var1, float var2, float var3) {
      int ☃ = (byte)(☃ * 127.0F) & 255;
      int ☃x = (byte)(☃ * 127.0F) & 255;
      int ☃xx = (byte)(☃ * 127.0F) & 255;
      int ☃xxx = ☃ | ☃x << 8 | ☃xx << 16;
      int ☃xxxx = this.m.g() >> 2;
      int ☃xxxxx = (this.e - 4) * ☃xxxx + this.m.c() / 4;
      this.b.put(☃xxxxx, ☃xxx);
      this.b.put(☃xxxxx + ☃xxxx, ☃xxx);
      this.b.put(☃xxxxx + ☃xxxx * 2, ☃xxx);
      this.b.put(☃xxxxx + ☃xxxx * 3, ☃xxx);
   }

   private void k() {
      this.g++;
      this.g = this.g % this.m.i();
      this.f = this.m.c(this.g);
      if (this.f.b() == bmv.b.g) {
         this.k();
      }
   }

   public bfd c(float var1, float var2, float var3) {
      int ☃ = this.e * this.m.g() + this.m.d(this.g);
      switch (this.f.a()) {
         case a:
            this.a.putFloat(☃, ☃);
            this.a.putFloat(☃ + 4, ☃);
            this.a.putFloat(☃ + 8, ☃);
            break;
         case f:
         case g:
            this.a.putInt(☃, (int)☃);
            this.a.putInt(☃ + 4, (int)☃);
            this.a.putInt(☃ + 8, (int)☃);
            break;
         case d:
         case e:
            this.a.putShort(☃, (short)((int)☃ * 32767 & 65535));
            this.a.putShort(☃ + 2, (short)((int)☃ * 32767 & 65535));
            this.a.putShort(☃ + 4, (short)((int)☃ * 32767 & 65535));
            break;
         case b:
         case c:
            this.a.put(☃, (byte)((int)☃ * 127 & 0xFF));
            this.a.put(☃ + 1, (byte)((int)☃ * 127 & 0xFF));
            this.a.put(☃ + 2, (byte)((int)☃ * 127 & 0xFF));
      }

      this.k();
      return this;
   }

   public void c(double var1, double var3, double var5) {
      this.j = ☃;
      this.k = ☃;
      this.l = ☃;
   }

   public void e() {
      if (!this.n) {
         throw new IllegalStateException("Not building!");
      } else {
         this.n = false;
         ((Buffer)this.a).position(0);
         ((Buffer)this.a).limit(this.j() * 4);
      }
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

   public void a(int var1) {
      for (int ☃ = 0; ☃ < 4; ☃++) {
         this.b(☃, ☃ + 1);
      }
   }

   public void d(float var1, float var2, float var3) {
      for (int ☃ = 0; ☃ < 4; ☃++) {
         this.b(☃, ☃, ☃, ☃ + 1);
      }
   }

   public class a {
      private final int[] b;
      private final bmu c;

      public a(int[] var2, bmu var3) {
         this.b = ☃;
         this.c = ☃;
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
