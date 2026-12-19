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
      this.a = ☃.a;
      this.b = ☃.b;
      this.d = ☃;
      this.c = a(☃, ☃, !☃.p().t.o(), ☃);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readInt();
      this.b = ☃.readInt();
      this.d = ☃.readBoolean();
      this.c = new go.a();
      this.c.b = ☃.readShort();
      this.c.a = ☃.a();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeInt(this.a);
      ☃.writeInt(this.b);
      ☃.writeBoolean(this.d);
      ☃.writeShort((short)(this.c.b & 65535));
      ☃.a(this.c.a);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public byte[] a() {
      return this.c.a;
   }

   protected static int a(int var0, boolean var1, boolean var2) {
      int ☃ = ☃ * 2 * 16 * 16 * 16;
      int ☃x = ☃ * 16 * 16 * 16 / 2;
      int ☃xx = ☃ ? ☃ * 16 * 16 * 16 / 2 : 0;
      int ☃xxx = ☃ ? 256 : 0;
      return ☃ + ☃x + ☃xx + ☃xxx;
   }

   public static go.a a(amy var0, boolean var1, boolean var2, int var3) {
      amz[] ☃ = ☃.h();
      go.a ☃x = new go.a();
      List<amz> ☃xx = Lists.newArrayList();

      for (int ☃xxx = 0; ☃xxx < ☃.length; ☃xxx++) {
         amz ☃xxxx = ☃[☃xxx];
         if (☃xxxx != null && (!☃ || !☃xxxx.a()) && (☃ & 1 << ☃xxx) != 0) {
            ☃x.b |= 1 << ☃xxx;
            ☃xx.add(☃xxxx);
         }
      }

      ☃x.a = new byte[a(Integer.bitCount(☃x.b), ☃, ☃)];
      int ☃xxxx = 0;

      for (amz ☃xxxxx : ☃xx) {
         char[] ☃xxxxxx = ☃xxxxx.g();

         for (char ☃xxxxxxx : ☃xxxxxx) {
            ☃x.a[☃xxxx++] = (byte)(☃xxxxxxx & 255);
            ☃x.a[☃xxxx++] = (byte)(☃xxxxxxx >> '\b' & 0xFF);
         }
      }

      for (amz ☃xxxxx : ☃xx) {
         ☃xxxx = a(☃xxxxx.h().a(), ☃x.a, ☃xxxx);
      }

      if (☃) {
         for (amz ☃xxxxx : ☃xx) {
            ☃xxxx = a(☃xxxxx.i().a(), ☃x.a, ☃xxxx);
         }
      }

      if (☃) {
         a(☃.k(), ☃x.a, ☃xxxx);
      }

      return ☃x;
   }

   private static int a(byte[] var0, byte[] var1, int var2) {
      System.arraycopy(☃, 0, ☃, ☃, ☃.length);
      return ☃ + ☃.length;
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
