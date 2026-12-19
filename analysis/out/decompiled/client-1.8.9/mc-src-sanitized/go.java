import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;

public class go implements ff<fj> {
   private int a;
   private int b;
   private go.a c;
   private boolean d;

   public go() {
   }

   public go(amy var1, boolean var2, int var3) {
      this.a = snowman.a;
      this.b = snowman.b;
      this.d = snowman;
      this.c = a(snowman, snowman, !snowman.p().t.o(), snowman);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readInt();
      this.b = snowman.readInt();
      this.d = snowman.readBoolean();
      this.c = new go.a();
      this.c.b = snowman.readShort();
      this.c.a = snowman.a();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeInt(this.a);
      snowman.writeInt(this.b);
      snowman.writeBoolean(this.d);
      snowman.writeShort((short)(this.c.b & 65535));
      snowman.a(this.c.a);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public byte[] a() {
      return this.c.a;
   }

   protected static int a(int var0, boolean var1, boolean var2) {
      int snowman = snowman * 2 * 16 * 16 * 16;
      int snowmanx = snowman * 16 * 16 * 16 / 2;
      int snowmanxx = snowman ? snowman * 16 * 16 * 16 / 2 : 0;
      int snowmanxxx = snowman ? 256 : 0;
      return snowman + snowmanx + snowmanxx + snowmanxxx;
   }

   public static go.a a(amy var0, boolean var1, boolean var2, int var3) {
      amz[] snowman = snowman.h();
      go.a snowmanx = new go.a();
      List<amz> snowmanxx = Lists.newArrayList();

      for (int snowmanxxx = 0; snowmanxxx < snowman.length; snowmanxxx++) {
         amz snowmanxxxx = snowman[snowmanxxx];
         if (snowmanxxxx != null && (!snowman || !snowmanxxxx.a()) && (snowman & 1 << snowmanxxx) != 0) {
            snowmanx.b |= 1 << snowmanxxx;
            snowmanxx.add(snowmanxxxx);
         }
      }

      snowmanx.a = new byte[a(Integer.bitCount(snowmanx.b), snowman, snowman)];
      int snowmanxxxx = 0;

      for (amz snowmanxxxxx : snowmanxx) {
         char[] snowmanxxxxxx = snowmanxxxxx.g();

         for (char snowmanxxxxxxx : snowmanxxxxxx) {
            snowmanx.a[snowmanxxxx++] = (byte)(snowmanxxxxxxx & 255);
            snowmanx.a[snowmanxxxx++] = (byte)(snowmanxxxxxxx >> '\b' & 0xFF);
         }
      }

      for (amz snowmanxxxxx : snowmanxx) {
         snowmanxxxx = a(snowmanxxxxx.h().a(), snowmanx.a, snowmanxxxx);
      }

      if (snowman) {
         for (amz snowmanxxxxx : snowmanxx) {
            snowmanxxxx = a(snowmanxxxxx.i().a(), snowmanx.a, snowmanxxxx);
         }
      }

      if (snowman) {
         a(snowman.k(), snowmanx.a, snowmanxxxx);
      }

      return snowmanx;
   }

   private static int a(byte[] var0, byte[] var1, int var2) {
      System.arraycopy(snowman, 0, snowman, snowman, snowman.length);
      return snowman + snowman.length;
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
