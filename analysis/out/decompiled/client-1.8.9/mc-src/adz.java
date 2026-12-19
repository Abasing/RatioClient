import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class adz {
   private final aec a;
   private long b;
   private nq<adz.a> c = new nq<>();
   private List<adz.a> d = Lists.newArrayList();

   public adz(aec var1) {
      this.a = ☃;
   }

   public adz.a a(int var1, int var2) {
      ☃ >>= 4;
      ☃ >>= 4;
      long ☃ = ☃ & 4294967295L | (☃ & 4294967295L) << 32;
      adz.a ☃x = this.c.a(☃);
      if (☃x == null) {
         ☃x = new adz.a(☃, ☃);
         this.c.a(☃, ☃x);
         this.d.add(☃x);
      }

      ☃x.e = MinecraftServer.az();
      return ☃x;
   }

   public ady a(int var1, int var2, ady var3) {
      ady ☃ = this.a(☃, ☃).a(☃, ☃);
      return ☃ == null ? ☃ : ☃;
   }

   public void a() {
      long ☃ = MinecraftServer.az();
      long ☃x = ☃ - this.b;
      if (☃x > 7500L || ☃x < 0L) {
         this.b = ☃;

         for (int ☃xx = 0; ☃xx < this.d.size(); ☃xx++) {
            adz.a ☃xxx = this.d.get(☃xx);
            long ☃xxxx = ☃ - ☃xxx.e;
            if (☃xxxx > 30000L || ☃xxxx < 0L) {
               this.d.remove(☃xx--);
               long ☃xxxxx = ☃xxx.c & 4294967295L | (☃xxx.d & 4294967295L) << 32;
               this.c.d(☃xxxxx);
            }
         }
      }
   }

   public ady[] c(int var1, int var2) {
      return this.a(☃, ☃).b;
   }

   public class a {
      public float[] a = new float[256];
      public ady[] b = new ady[256];
      public int c;
      public int d;
      public long e;

      public a(int var2, int var3) {
         this.c = ☃;
         this.d = ☃;
         adz.this.a.a(this.a, ☃ << 4, ☃ << 4, 16, 16);
         adz.this.a.a(this.b, ☃ << 4, ☃ << 4, 16, 16, false);
      }

      public ady a(int var1, int var2) {
         return this.b[☃ & 15 | (☃ & 15) << 4];
      }
   }
}
