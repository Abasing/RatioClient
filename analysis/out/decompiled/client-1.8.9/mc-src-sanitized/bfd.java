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
      this.a = avd.c(snowman * 4);
      this.b = this.a.asIntBuffer();
      this.c = this.a.asShortBuffer();
      this.d = this.a.asFloatBuffer();
   }

   private void b(int var1) {
      if (snowman > this.b.remaining()) {
         int snowman = this.a.capacity();
         int snowmanx = snowman % 2097152;
         int snowmanxx = snowmanx + (((this.b.position() + snowman) * 4 - snowmanx) / 2097152 + 1) * 2097152;
         LogManager.getLogger().warn("Needed to grow BufferBuilder buffer: Old size " + snowman + " bytes, new size " + snowmanxx + " bytes.");
         int snowmanxxx = this.b.position();
         ByteBuffer snowmanxxxx = avd.c(snowmanxx);
         ((Buffer)this.a).position(0);
         snowmanxxxx.put(this.a);
         ((Buffer)snowmanxxxx).rewind();
         this.a = snowmanxxxx;
         this.d = this.a.asFloatBuffer().asReadOnlyBuffer();
         this.b = this.a.asIntBuffer();
         ((Buffer)this.b).position(snowmanxxx);
         this.c = this.a.asShortBuffer();
         ((Buffer)this.c).position(snowmanxxx << 1);
      }
   }

   public void a(float var1, float var2, float var3) {
      int snowman = this.e / 4;
      final float[] snowmanx = new float[snowman];

      for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
         snowmanx[snowmanxx] = a(this.d, (float)(snowman + this.j), (float)(snowman + this.k), (float)(snowman + this.l), this.m.f(), snowmanxx * this.m.g());
      }

      Integer[] snowmanxx = new Integer[snowman];

      for (int snowmanxxx = 0; snowmanxxx < snowmanxx.length; snowmanxxx++) {
         snowmanxx[snowmanxxx] = snowmanxxx;
      }

      Arrays.sort(snowmanxx, new Comparator<Integer>() {
         public int a(Integer var1, Integer var2x) {
            return Floats.compare(snowman[var2x], snowman[snowman]);
         }
      });
      BitSet snowmanxxx = new BitSet();
      int snowmanxxxx = this.m.g();
      int[] snowmanxxxxx = new int[snowmanxxxx];

      for (int snowmanxxxxxx = 0; (snowmanxxxxxx = snowmanxxx.nextClearBit(snowmanxxxxxx)) < snowmanxx.length; snowmanxxxxxx++) {
         int snowmanxxxxxxx = snowmanxx[snowmanxxxxxx];
         if (snowmanxxxxxxx != snowmanxxxxxx) {
            ((Buffer)this.b).limit(snowmanxxxxxxx * snowmanxxxx + snowmanxxxx);
            ((Buffer)this.b).position(snowmanxxxxxxx * snowmanxxxx);
            this.b.get(snowmanxxxxx);
            int snowmanxxxxxxxx = snowmanxxxxxxx;

            for (int snowmanxxxxxxxxx = snowmanxx[snowmanxxxxxxx]; snowmanxxxxxxxx != snowmanxxxxxx; snowmanxxxxxxxxx = snowmanxx[snowmanxxxxxxxxx]) {
               ((Buffer)this.b).limit(snowmanxxxxxxxxx * snowmanxxxx + snowmanxxxx);
               ((Buffer)this.b).position(snowmanxxxxxxxxx * snowmanxxxx);
               IntBuffer snowmanxxxxxxxxxx = this.b.slice();
               ((Buffer)this.b).limit(snowmanxxxxxxxx * snowmanxxxx + snowmanxxxx);
               ((Buffer)this.b).position(snowmanxxxxxxxx * snowmanxxxx);
               this.b.put(snowmanxxxxxxxxxx);
               snowmanxxx.set(snowmanxxxxxxxx);
               snowmanxxxxxxxx = snowmanxxxxxxxxx;
            }

            ((Buffer)this.b).limit(snowmanxxxxxx * snowmanxxxx + snowmanxxxx);
            ((Buffer)this.b).position(snowmanxxxxxx * snowmanxxxx);
            this.b.put(snowmanxxxxx);
         }

         snowmanxxx.set(snowmanxxxxxx);
      }
   }

   public bfd.a a() {
      ((Buffer)this.b).rewind();
      int snowman = this.j();
      ((Buffer)this.b).limit(snowman);
      int[] snowmanx = new int[snowman];
      this.b.get(snowmanx);
      ((Buffer)this.b).limit(this.b.capacity());
      ((Buffer)this.b).position(snowman);
      return new bfd.a(snowmanx, new bmu(this.m));
   }

   private int j() {
      return this.e * this.m.f();
   }

   private static float a(FloatBuffer var0, float var1, float var2, float var3, int var4, int var5) {
      float snowman = snowman.get(snowman + snowman * 0 + 0);
      float snowmanx = snowman.get(snowman + snowman * 0 + 1);
      float snowmanxx = snowman.get(snowman + snowman * 0 + 2);
      float snowmanxxx = snowman.get(snowman + snowman * 1 + 0);
      float snowmanxxxx = snowman.get(snowman + snowman * 1 + 1);
      float snowmanxxxxx = snowman.get(snowman + snowman * 1 + 2);
      float snowmanxxxxxx = snowman.get(snowman + snowman * 2 + 0);
      float snowmanxxxxxxx = snowman.get(snowman + snowman * 2 + 1);
      float snowmanxxxxxxxx = snowman.get(snowman + snowman * 2 + 2);
      float snowmanxxxxxxxxx = snowman.get(snowman + snowman * 3 + 0);
      float snowmanxxxxxxxxxx = snowman.get(snowman + snowman * 3 + 1);
      float snowmanxxxxxxxxxxx = snowman.get(snowman + snowman * 3 + 2);
      float snowmanxxxxxxxxxxxx = (snowman + snowmanxxx + snowmanxxxxxx + snowmanxxxxxxxxx) * 0.25F - snowman;
      float snowmanxxxxxxxxxxxxx = (snowmanx + snowmanxxxx + snowmanxxxxxxx + snowmanxxxxxxxxxx) * 0.25F - snowman;
      float snowmanxxxxxxxxxxxxxx = (snowmanxx + snowmanxxxxx + snowmanxxxxxxxx + snowmanxxxxxxxxxxx) * 0.25F - snowman;
      return snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx;
   }

   public void a(bfd.a var1) {
      ((Buffer)this.b).clear();
      this.b(snowman.a().length);
      this.b.put(snowman.a());
      this.e = snowman.b();
      this.m = new bmu(snowman.c());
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
         this.i = snowman;
         this.m = snowman;
         this.f = snowman.c(this.g);
         this.h = false;
         ((Buffer)this.a).limit(this.a.capacity());
      }
   }

   public bfd a(double var1, double var3) {
      int snowman = this.e * this.m.g() + this.m.d(this.g);
      switch (this.f.a()) {
         case a:
            this.a.putFloat(snowman, (float)snowman);
            this.a.putFloat(snowman + 4, (float)snowman);
            break;
         case f:
         case g:
            this.a.putInt(snowman, (int)snowman);
            this.a.putInt(snowman + 4, (int)snowman);
            break;
         case d:
         case e:
            this.a.putShort(snowman, (short)snowman);
            this.a.putShort(snowman + 2, (short)snowman);
            break;
         case b:
         case c:
            this.a.put(snowman, (byte)snowman);
            this.a.put(snowman + 1, (byte)snowman);
      }

      this.k();
      return this;
   }

   public bfd a(int var1, int var2) {
      int snowman = this.e * this.m.g() + this.m.d(this.g);
      switch (this.f.a()) {
         case a:
            this.a.putFloat(snowman, snowman);
            this.a.putFloat(snowman + 4, snowman);
            break;
         case f:
         case g:
            this.a.putInt(snowman, snowman);
            this.a.putInt(snowman + 4, snowman);
            break;
         case d:
         case e:
            this.a.putShort(snowman, (short)snowman);
            this.a.putShort(snowman + 2, (short)snowman);
            break;
         case b:
         case c:
            this.a.put(snowman, (byte)snowman);
            this.a.put(snowman + 1, (byte)snowman);
      }

      this.k();
      return this;
   }

   public void a(int var1, int var2, int var3, int var4) {
      int snowman = (this.e - 4) * this.m.f() + this.m.b(1) / 4;
      int snowmanx = this.m.g() >> 2;
      this.b.put(snowman, snowman);
      this.b.put(snowman + snowmanx, snowman);
      this.b.put(snowman + snowmanx * 2, snowman);
      this.b.put(snowman + snowmanx * 3, snowman);
   }

   public void a(double var1, double var3, double var5) {
      int snowman = this.m.f();
      int snowmanx = (this.e - 4) * snowman;

      for (int snowmanxx = 0; snowmanxx < 4; snowmanxx++) {
         int snowmanxxx = snowmanx + snowmanxx * snowman;
         int snowmanxxxx = snowmanxxx + 1;
         int snowmanxxxxx = snowmanxxxx + 1;
         this.b.put(snowmanxxx, Float.floatToRawIntBits((float)(snowman + this.j) + Float.intBitsToFloat(this.b.get(snowmanxxx))));
         this.b.put(snowmanxxxx, Float.floatToRawIntBits((float)(snowman + this.k) + Float.intBitsToFloat(this.b.get(snowmanxxxx))));
         this.b.put(snowmanxxxxx, Float.floatToRawIntBits((float)(snowman + this.l) + Float.intBitsToFloat(this.b.get(snowmanxxxxx))));
      }
   }

   private int c(int var1) {
      return ((this.e - snowman) * this.m.g() + this.m.e()) / 4;
   }

   public void a(float var1, float var2, float var3, int var4) {
      int snowman = this.c(snowman);
      int snowmanx = -1;
      if (!this.h) {
         snowmanx = this.b.get(snowman);
         if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            int snowmanxx = (int)((snowmanx & 0xFF) * snowman);
            int snowmanxxx = (int)((snowmanx >> 8 & 0xFF) * snowman);
            int snowmanxxxx = (int)((snowmanx >> 16 & 0xFF) * snowman);
            snowmanx &= -16777216;
            snowmanx |= snowmanxxxx << 16 | snowmanxxx << 8 | snowmanxx;
         } else {
            int snowmanxx = (int)((snowmanx >> 24 & 0xFF) * snowman);
            int snowmanxxx = (int)((snowmanx >> 16 & 0xFF) * snowman);
            int snowmanxxxx = (int)((snowmanx >> 8 & 0xFF) * snowman);
            snowmanx &= 255;
            snowmanx |= snowmanxx << 24 | snowmanxxx << 16 | snowmanxxxx << 8;
         }
      }

      this.b.put(snowman, snowmanx);
   }

   private void b(int var1, int var2) {
      int snowman = this.c(snowman);
      int snowmanx = snowman >> 16 & 0xFF;
      int snowmanxx = snowman >> 8 & 0xFF;
      int snowmanxxx = snowman & 0xFF;
      int snowmanxxxx = snowman >> 24 & 0xFF;
      this.a(snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx);
   }

   public void b(float var1, float var2, float var3, int var4) {
      int snowman = this.c(snowman);
      int snowmanx = ns.a((int)(snowman * 255.0F), 0, 255);
      int snowmanxx = ns.a((int)(snowman * 255.0F), 0, 255);
      int snowmanxxx = ns.a((int)(snowman * 255.0F), 0, 255);
      this.a(snowman, snowmanx, snowmanxx, snowmanxxx, 255);
   }

   private void a(int var1, int var2, int var3, int var4, int var5) {
      if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
         this.b.put(snowman, snowman << 24 | snowman << 16 | snowman << 8 | snowman);
      } else {
         this.b.put(snowman, snowman << 24 | snowman << 16 | snowman << 8 | snowman);
      }
   }

   public void c() {
      this.h = true;
   }

   public bfd a(float var1, float var2, float var3, float var4) {
      return this.b((int)(snowman * 255.0F), (int)(snowman * 255.0F), (int)(snowman * 255.0F), (int)(snowman * 255.0F));
   }

   public bfd b(int var1, int var2, int var3, int var4) {
      if (this.h) {
         return this;
      } else {
         int snowman = this.e * this.m.g() + this.m.d(this.g);
         switch (this.f.a()) {
            case a:
               this.a.putFloat(snowman, snowman / 255.0F);
               this.a.putFloat(snowman + 4, snowman / 255.0F);
               this.a.putFloat(snowman + 8, snowman / 255.0F);
               this.a.putFloat(snowman + 12, snowman / 255.0F);
               break;
            case f:
            case g:
               this.a.putFloat(snowman, snowman);
               this.a.putFloat(snowman + 4, snowman);
               this.a.putFloat(snowman + 8, snowman);
               this.a.putFloat(snowman + 12, snowman);
               break;
            case d:
            case e:
               this.a.putShort(snowman, (short)snowman);
               this.a.putShort(snowman + 2, (short)snowman);
               this.a.putShort(snowman + 4, (short)snowman);
               this.a.putShort(snowman + 6, (short)snowman);
               break;
            case b:
            case c:
               if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                  this.a.put(snowman, (byte)snowman);
                  this.a.put(snowman + 1, (byte)snowman);
                  this.a.put(snowman + 2, (byte)snowman);
                  this.a.put(snowman + 3, (byte)snowman);
               } else {
                  this.a.put(snowman, (byte)snowman);
                  this.a.put(snowman + 1, (byte)snowman);
                  this.a.put(snowman + 2, (byte)snowman);
                  this.a.put(snowman + 3, (byte)snowman);
               }
         }

         this.k();
         return this;
      }
   }

   public void a(int[] var1) {
      this.b(snowman.length);
      ((Buffer)this.b).position(this.j());
      this.b.put(snowman);
      this.e = this.e + snowman.length / this.m.f();
   }

   public void d() {
      this.e++;
      this.b(this.m.f());
   }

   public bfd b(double var1, double var3, double var5) {
      int snowman = this.e * this.m.g() + this.m.d(this.g);
      switch (this.f.a()) {
         case a:
            this.a.putFloat(snowman, (float)(snowman + this.j));
            this.a.putFloat(snowman + 4, (float)(snowman + this.k));
            this.a.putFloat(snowman + 8, (float)(snowman + this.l));
            break;
         case f:
         case g:
            this.a.putInt(snowman, Float.floatToRawIntBits((float)(snowman + this.j)));
            this.a.putInt(snowman + 4, Float.floatToRawIntBits((float)(snowman + this.k)));
            this.a.putInt(snowman + 8, Float.floatToRawIntBits((float)(snowman + this.l)));
            break;
         case d:
         case e:
            this.a.putShort(snowman, (short)(snowman + this.j));
            this.a.putShort(snowman + 2, (short)(snowman + this.k));
            this.a.putShort(snowman + 4, (short)(snowman + this.l));
            break;
         case b:
         case c:
            this.a.put(snowman, (byte)(snowman + this.j));
            this.a.put(snowman + 1, (byte)(snowman + this.k));
            this.a.put(snowman + 2, (byte)(snowman + this.l));
      }

      this.k();
      return this;
   }

   public void b(float var1, float var2, float var3) {
      int snowman = (byte)(snowman * 127.0F) & 255;
      int snowmanx = (byte)(snowman * 127.0F) & 255;
      int snowmanxx = (byte)(snowman * 127.0F) & 255;
      int snowmanxxx = snowman | snowmanx << 8 | snowmanxx << 16;
      int snowmanxxxx = this.m.g() >> 2;
      int snowmanxxxxx = (this.e - 4) * snowmanxxxx + this.m.c() / 4;
      this.b.put(snowmanxxxxx, snowmanxxx);
      this.b.put(snowmanxxxxx + snowmanxxxx, snowmanxxx);
      this.b.put(snowmanxxxxx + snowmanxxxx * 2, snowmanxxx);
      this.b.put(snowmanxxxxx + snowmanxxxx * 3, snowmanxxx);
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
      int snowman = this.e * this.m.g() + this.m.d(this.g);
      switch (this.f.a()) {
         case a:
            this.a.putFloat(snowman, snowman);
            this.a.putFloat(snowman + 4, snowman);
            this.a.putFloat(snowman + 8, snowman);
            break;
         case f:
         case g:
            this.a.putInt(snowman, (int)snowman);
            this.a.putInt(snowman + 4, (int)snowman);
            this.a.putInt(snowman + 8, (int)snowman);
            break;
         case d:
         case e:
            this.a.putShort(snowman, (short)((int)snowman * 32767 & 65535));
            this.a.putShort(snowman + 2, (short)((int)snowman * 32767 & 65535));
            this.a.putShort(snowman + 4, (short)((int)snowman * 32767 & 65535));
            break;
         case b:
         case c:
            this.a.put(snowman, (byte)((int)snowman * 127 & 0xFF));
            this.a.put(snowman + 1, (byte)((int)snowman * 127 & 0xFF));
            this.a.put(snowman + 2, (byte)((int)snowman * 127 & 0xFF));
      }

      this.k();
      return this;
   }

   public void c(double var1, double var3, double var5) {
      this.j = snowman;
      this.k = snowman;
      this.l = snowman;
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
      for (int snowman = 0; snowman < 4; snowman++) {
         this.b(snowman, snowman + 1);
      }
   }

   public void d(float var1, float var2, float var3) {
      for (int snowman = 0; snowman < 4; snowman++) {
         this.b(snowman, snowman, snowman, snowman + 1);
      }
   }

   public class a {
      private final int[] b;
      private final bmu c;

      public a(int[] var2, bmu var3) {
         this.b = snowman;
         this.c = snowman;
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
