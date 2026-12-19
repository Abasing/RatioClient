import com.google.common.collect.Maps;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class dn extends eb {
   private Map<String, eb> b = Maps.newHashMap();

   @Override
   void a(DataOutput var1) throws IOException {
      for (String snowman : this.b.keySet()) {
         eb snowmanx = this.b.get(snowman);
         a(snowman, snowmanx, snowman);
      }

      snowman.writeByte(0);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      snowman.a(384L);
      if (snowman > 512) {
         throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
      } else {
         this.b.clear();

         byte snowman;
         while ((snowman = a(snowman, snowman)) != 0) {
            String snowmanx = b(snowman, snowman);
            snowman.a(224 + 16 * snowmanx.length());
            eb snowmanxx = a(snowman, snowmanx, snowman, snowman + 1, snowman);
            if (this.b.put(snowmanx, snowmanxx) != null) {
               snowman.a(288L);
            }
         }
      }
   }

   public Set<String> c() {
      return this.b.keySet();
   }

   @Override
   public byte a() {
      return 10;
   }

   public void a(String var1, eb var2) {
      this.b.put(snowman, snowman);
   }

   public void a(String var1, byte var2) {
      this.b.put(snowman, new dm(snowman));
   }

   public void a(String var1, short var2) {
      this.b.put(snowman, new dz(snowman));
   }

   public void a(String var1, int var2) {
      this.b.put(snowman, new dt(snowman));
   }

   public void a(String var1, long var2) {
      this.b.put(snowman, new dv(snowman));
   }

   public void a(String var1, float var2) {
      this.b.put(snowman, new dr(snowman));
   }

   public void a(String var1, double var2) {
      this.b.put(snowman, new dp(snowman));
   }

   public void a(String var1, String var2) {
      this.b.put(snowman, new ea(snowman));
   }

   public void a(String var1, byte[] var2) {
      this.b.put(snowman, new dl(snowman));
   }

   public void a(String var1, int[] var2) {
      this.b.put(snowman, new ds(snowman));
   }

   public void a(String var1, boolean var2) {
      this.a(snowman, (byte)(snowman ? 1 : 0));
   }

   public eb a(String var1) {
      return this.b.get(snowman);
   }

   public byte b(String var1) {
      eb snowman = this.b.get(snowman);
      return snowman != null ? snowman.a() : 0;
   }

   public boolean c(String var1) {
      return this.b.containsKey(snowman);
   }

   public boolean b(String var1, int var2) {
      int snowman = this.b(snowman);
      if (snowman == snowman) {
         return true;
      } else if (snowman != 99) {
         if (snowman > 0) {
         }

         return false;
      } else {
         return snowman == 1 || snowman == 2 || snowman == 3 || snowman == 4 || snowman == 5 || snowman == 6;
      }
   }

   public byte d(String var1) {
      try {
         return !this.b(snowman, 99) ? 0 : ((eb.a)this.b.get(snowman)).f();
      } catch (ClassCastException var3) {
         return 0;
      }
   }

   public short e(String var1) {
      try {
         return !this.b(snowman, 99) ? 0 : ((eb.a)this.b.get(snowman)).e();
      } catch (ClassCastException var3) {
         return 0;
      }
   }

   public int f(String var1) {
      try {
         return !this.b(snowman, 99) ? 0 : ((eb.a)this.b.get(snowman)).d();
      } catch (ClassCastException var3) {
         return 0;
      }
   }

   public long g(String var1) {
      try {
         return !this.b(snowman, 99) ? 0L : ((eb.a)this.b.get(snowman)).c();
      } catch (ClassCastException var3) {
         return 0L;
      }
   }

   public float h(String var1) {
      try {
         return !this.b(snowman, 99) ? 0.0F : ((eb.a)this.b.get(snowman)).h();
      } catch (ClassCastException var3) {
         return 0.0F;
      }
   }

   public double i(String var1) {
      try {
         return !this.b(snowman, 99) ? 0.0 : ((eb.a)this.b.get(snowman)).g();
      } catch (ClassCastException var3) {
         return 0.0;
      }
   }

   public String j(String var1) {
      try {
         return !this.b(snowman, 8) ? "" : this.b.get(snowman).a_();
      } catch (ClassCastException var3) {
         return "";
      }
   }

   public byte[] k(String var1) {
      try {
         return !this.b(snowman, 7) ? new byte[0] : ((dl)this.b.get(snowman)).c();
      } catch (ClassCastException var3) {
         throw new e(this.a(snowman, 7, var3));
      }
   }

   public int[] l(String var1) {
      try {
         return !this.b(snowman, 11) ? new int[0] : ((ds)this.b.get(snowman)).c();
      } catch (ClassCastException var3) {
         throw new e(this.a(snowman, 11, var3));
      }
   }

   public dn m(String var1) {
      try {
         return !this.b(snowman, 10) ? new dn() : (dn)this.b.get(snowman);
      } catch (ClassCastException var3) {
         throw new e(this.a(snowman, 10, var3));
      }
   }

   public du c(String var1, int var2) {
      try {
         if (this.b(snowman) != 9) {
            return new du();
         } else {
            du snowman = (du)this.b.get(snowman);
            return snowman.c() > 0 && snowman.f() != snowman ? new du() : snowman;
         }
      } catch (ClassCastException var4) {
         throw new e(this.a(snowman, 9, var4));
      }
   }

   public boolean n(String var1) {
      return this.d(snowman) != 0;
   }

   public void o(String var1) {
      this.b.remove(snowman);
   }

   @Override
   public String toString() {
      StringBuilder snowman = new StringBuilder("{");

      for (Entry<String, eb> snowmanx : this.b.entrySet()) {
         if (snowman.length() != 1) {
            snowman.append(',');
         }

         snowman.append(snowmanx.getKey()).append(':').append(snowmanx.getValue());
      }

      return snowman.append('}').toString();
   }

   @Override
   public boolean c_() {
      return this.b.isEmpty();
   }

   private b a(final String var1, final int var2, ClassCastException var3) {
      b snowman = b.a(snowman, "Reading NBT data");
      c snowmanx = snowman.a("Corrupt NBT tag", 1);
      snowmanx.a("Tag type found", new Callable<String>() {
         public String a() throws Exception {
            return eb.a[dn.this.b.get(snowman).a()];
         }
      });
      snowmanx.a("Tag type expected", new Callable<String>() {
         public String a() throws Exception {
            return eb.a[snowman];
         }
      });
      snowmanx.a("Tag name", snowman);
      return snowman;
   }

   @Override
   public eb b() {
      dn snowman = new dn();

      for (String snowmanx : this.b.keySet()) {
         snowman.a(snowmanx, this.b.get(snowmanx).b());
      }

      return snowman;
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(snowman)) {
         dn snowman = (dn)snowman;
         return this.b.entrySet().equals(snowman.b.entrySet());
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.b.hashCode();
   }

   private static void a(String var0, eb var1, DataOutput var2) throws IOException {
      snowman.writeByte(snowman.a());
      if (snowman.a() != 0) {
         snowman.writeUTF(snowman);
         snowman.a(snowman);
      }
   }

   private static byte a(DataInput var0, dw var1) throws IOException {
      return snowman.readByte();
   }

   private static String b(DataInput var0, dw var1) throws IOException {
      return snowman.readUTF();
   }

   static eb a(byte var0, String var1, DataInput var2, int var3, dw var4) throws IOException {
      eb snowman = eb.a(snowman);

      try {
         snowman.a(snowman, snowman, snowman);
         return snowman;
      } catch (IOException var9) {
         b snowmanx = b.a(var9, "Loading NBT data");
         c snowmanxx = snowmanx.a("NBT Tag");
         snowmanxx.a("Tag name", snowman);
         snowmanxx.a("Tag type", snowman);
         throw new e(snowmanx);
      }
   }

   public void a(dn var1) {
      for (String snowman : snowman.b.keySet()) {
         eb snowmanx = snowman.b.get(snowman);
         if (snowmanx.a() == 10) {
            if (this.b(snowman, 10)) {
               dn snowmanxx = this.m(snowman);
               snowmanxx.a((dn)snowmanx);
            } else {
               this.a(snowman, snowmanx.b());
            }
         } else {
            this.a(snowman, snowmanx.b());
         }
      }
   }
}
