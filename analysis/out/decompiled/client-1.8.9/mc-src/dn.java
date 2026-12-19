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
      for (String ☃ : this.b.keySet()) {
         eb ☃x = this.b.get(☃);
         a(☃, ☃x, ☃);
      }

      ☃.writeByte(0);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      ☃.a(384L);
      if (☃ > 512) {
         throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
      } else {
         this.b.clear();

         byte ☃;
         while ((☃ = a(☃, ☃)) != 0) {
            String ☃x = b(☃, ☃);
            ☃.a(224 + 16 * ☃x.length());
            eb ☃xx = a(☃, ☃x, ☃, ☃ + 1, ☃);
            if (this.b.put(☃x, ☃xx) != null) {
               ☃.a(288L);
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
      this.b.put(☃, ☃);
   }

   public void a(String var1, byte var2) {
      this.b.put(☃, new dm(☃));
   }

   public void a(String var1, short var2) {
      this.b.put(☃, new dz(☃));
   }

   public void a(String var1, int var2) {
      this.b.put(☃, new dt(☃));
   }

   public void a(String var1, long var2) {
      this.b.put(☃, new dv(☃));
   }

   public void a(String var1, float var2) {
      this.b.put(☃, new dr(☃));
   }

   public void a(String var1, double var2) {
      this.b.put(☃, new dp(☃));
   }

   public void a(String var1, String var2) {
      this.b.put(☃, new ea(☃));
   }

   public void a(String var1, byte[] var2) {
      this.b.put(☃, new dl(☃));
   }

   public void a(String var1, int[] var2) {
      this.b.put(☃, new ds(☃));
   }

   public void a(String var1, boolean var2) {
      this.a(☃, (byte)(☃ ? 1 : 0));
   }

   public eb a(String var1) {
      return this.b.get(☃);
   }

   public byte b(String var1) {
      eb ☃ = this.b.get(☃);
      return ☃ != null ? ☃.a() : 0;
   }

   public boolean c(String var1) {
      return this.b.containsKey(☃);
   }

   public boolean b(String var1, int var2) {
      int ☃ = this.b(☃);
      if (☃ == ☃) {
         return true;
      } else if (☃ != 99) {
         if (☃ > 0) {
         }

         return false;
      } else {
         return ☃ == 1 || ☃ == 2 || ☃ == 3 || ☃ == 4 || ☃ == 5 || ☃ == 6;
      }
   }

   public byte d(String var1) {
      try {
         return !this.b(☃, 99) ? 0 : ((eb.a)this.b.get(☃)).f();
      } catch (ClassCastException var3) {
         return 0;
      }
   }

   public short e(String var1) {
      try {
         return !this.b(☃, 99) ? 0 : ((eb.a)this.b.get(☃)).e();
      } catch (ClassCastException var3) {
         return 0;
      }
   }

   public int f(String var1) {
      try {
         return !this.b(☃, 99) ? 0 : ((eb.a)this.b.get(☃)).d();
      } catch (ClassCastException var3) {
         return 0;
      }
   }

   public long g(String var1) {
      try {
         return !this.b(☃, 99) ? 0L : ((eb.a)this.b.get(☃)).c();
      } catch (ClassCastException var3) {
         return 0L;
      }
   }

   public float h(String var1) {
      try {
         return !this.b(☃, 99) ? 0.0F : ((eb.a)this.b.get(☃)).h();
      } catch (ClassCastException var3) {
         return 0.0F;
      }
   }

   public double i(String var1) {
      try {
         return !this.b(☃, 99) ? 0.0 : ((eb.a)this.b.get(☃)).g();
      } catch (ClassCastException var3) {
         return 0.0;
      }
   }

   public String j(String var1) {
      try {
         return !this.b(☃, 8) ? "" : this.b.get(☃).a_();
      } catch (ClassCastException var3) {
         return "";
      }
   }

   public byte[] k(String var1) {
      try {
         return !this.b(☃, 7) ? new byte[0] : ((dl)this.b.get(☃)).c();
      } catch (ClassCastException var3) {
         throw new e(this.a(☃, 7, var3));
      }
   }

   public int[] l(String var1) {
      try {
         return !this.b(☃, 11) ? new int[0] : ((ds)this.b.get(☃)).c();
      } catch (ClassCastException var3) {
         throw new e(this.a(☃, 11, var3));
      }
   }

   public dn m(String var1) {
      try {
         return !this.b(☃, 10) ? new dn() : (dn)this.b.get(☃);
      } catch (ClassCastException var3) {
         throw new e(this.a(☃, 10, var3));
      }
   }

   public du c(String var1, int var2) {
      try {
         if (this.b(☃) != 9) {
            return new du();
         } else {
            du ☃ = (du)this.b.get(☃);
            return ☃.c() > 0 && ☃.f() != ☃ ? new du() : ☃;
         }
      } catch (ClassCastException var4) {
         throw new e(this.a(☃, 9, var4));
      }
   }

   public boolean n(String var1) {
      return this.d(☃) != 0;
   }

   public void o(String var1) {
      this.b.remove(☃);
   }

   @Override
   public String toString() {
      StringBuilder ☃ = new StringBuilder("{");

      for (Entry<String, eb> ☃x : this.b.entrySet()) {
         if (☃.length() != 1) {
            ☃.append(',');
         }

         ☃.append(☃x.getKey()).append(':').append(☃x.getValue());
      }

      return ☃.append('}').toString();
   }

   @Override
   public boolean c_() {
      return this.b.isEmpty();
   }

   private b a(final String var1, final int var2, ClassCastException var3) {
      b ☃ = b.a(☃, "Reading NBT data");
      c ☃x = ☃.a("Corrupt NBT tag", 1);
      ☃x.a("Tag type found", new Callable<String>() {
         public String a() throws Exception {
            return eb.a[dn.this.b.get(☃).a()];
         }
      });
      ☃x.a("Tag type expected", new Callable<String>() {
         public String a() throws Exception {
            return eb.a[☃];
         }
      });
      ☃x.a("Tag name", ☃);
      return ☃;
   }

   @Override
   public eb b() {
      dn ☃ = new dn();

      for (String ☃x : this.b.keySet()) {
         ☃.a(☃x, this.b.get(☃x).b());
      }

      return ☃;
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(☃)) {
         dn ☃ = (dn)☃;
         return this.b.entrySet().equals(☃.b.entrySet());
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.b.hashCode();
   }

   private static void a(String var0, eb var1, DataOutput var2) throws IOException {
      ☃.writeByte(☃.a());
      if (☃.a() != 0) {
         ☃.writeUTF(☃);
         ☃.a(☃);
      }
   }

   private static byte a(DataInput var0, dw var1) throws IOException {
      return ☃.readByte();
   }

   private static String b(DataInput var0, dw var1) throws IOException {
      return ☃.readUTF();
   }

   static eb a(byte var0, String var1, DataInput var2, int var3, dw var4) throws IOException {
      eb ☃ = eb.a(☃);

      try {
         ☃.a(☃, ☃, ☃);
         return ☃;
      } catch (IOException var9) {
         b ☃x = b.a(var9, "Loading NBT data");
         c ☃xx = ☃x.a("NBT Tag");
         ☃xx.a("Tag name", ☃);
         ☃xx.a("Tag type", ☃);
         throw new e(☃x);
      }
   }

   public void a(dn var1) {
      for (String ☃ : ☃.b.keySet()) {
         eb ☃x = ☃.b.get(☃);
         if (☃x.a() == 10) {
            if (this.b(☃, 10)) {
               dn ☃xx = this.m(☃);
               ☃xx.a((dn)☃x);
            } else {
               this.a(☃, ☃x.b());
            }
         } else {
            this.a(☃, ☃x.b());
         }
      }
   }
}
