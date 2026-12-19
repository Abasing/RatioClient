import java.util.Arrays;
import org.apache.commons.lang3.ArrayUtils;

public class ayi extends awd {
   private final ayj u;
   private final ave v;
   private final awd.a[] w;
   private int x = 0;

   public ayi(ayj var1, ave var2) {
      super(☃, ☃.l, ☃.m, 63, ☃.m - 32, 20);
      this.u = ☃;
      this.v = ☃;
      avb[] ☃ = (avb[])ArrayUtils.clone(☃.t.ax);
      this.w = new awd.a[☃.length + avb.c().size()];
      Arrays.sort((Object[])☃);
      int ☃x = 0;
      String ☃xx = null;

      for (avb ☃xxx : ☃) {
         String ☃xxxx = ☃xxx.e();
         if (!☃xxxx.equals(☃xx)) {
            ☃xx = ☃xxxx;
            this.w[☃x++] = new ayi.a(☃xxxx);
         }

         int ☃xxxxx = ☃.k.a(bnq.a(☃xxx.g()));
         if (☃xxxxx > this.x) {
            this.x = ☃xxxxx;
         }

         this.w[☃x++] = new ayi.b(☃xxx);
      }
   }

   @Override
   protected int b() {
      return this.w.length;
   }

   @Override
   public awd.a b(int var1) {
      return this.w[☃];
   }

   @Override
   protected int d() {
      return super.d() + 15;
   }

   @Override
   public int c() {
      return super.c() + 32;
   }

   public class a implements awd.a {
      private final String b;
      private final int c;

      public a(String var2) {
         this.b = bnq.a(☃);
         this.c = ayi.this.v.k.a(this.b);
      }

      @Override
      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         ayi.this.v.k.a(this.b, ayi.this.v.m.l / 2 - this.c / 2, ☃ + ☃ - ayi.this.v.k.a - 1, 16777215);
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         return false;
      }

      @Override
      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      }

      @Override
      public void a(int var1, int var2, int var3) {
      }
   }

   public class b implements awd.a {
      private final avb b;
      private final String c;
      private final avs d;
      private final avs e;

      private b(avb var2) {
         this.b = ☃;
         this.c = bnq.a(☃.g());
         this.d = new avs(0, 0, 0, 75, 20, bnq.a(☃.g()));
         this.e = new avs(0, 0, 0, 50, 20, bnq.a("controls.reset"));
      }

      @Override
      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         boolean ☃ = ayi.this.u.f == this.b;
         ayi.this.v.k.a(this.c, ☃ + 90 - ayi.this.x, ☃ + ☃ / 2 - ayi.this.v.k.a / 2, 16777215);
         this.e.h = ☃ + 190;
         this.e.i = ☃;
         this.e.l = this.b.i() != this.b.h();
         this.e.a(ayi.this.v, ☃, ☃);
         this.d.h = ☃ + 105;
         this.d.i = ☃;
         this.d.j = avh.c(this.b.i());
         boolean ☃x = false;
         if (this.b.i() != 0) {
            for (avb ☃xx : ayi.this.v.t.ax) {
               if (☃xx != this.b && ☃xx.i() == this.b.i()) {
                  ☃x = true;
                  break;
               }
            }
         }

         if (☃) {
            this.d.j = a.p + "> " + a.o + this.d.j + a.p + " <";
         } else if (☃x) {
            this.d.j = a.m + this.d.j;
         }

         this.d.a(ayi.this.v, ☃, ☃);
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (this.d.c(ayi.this.v, ☃, ☃)) {
            ayi.this.u.f = this.b;
            return true;
         } else if (this.e.c(ayi.this.v, ☃, ☃)) {
            ayi.this.v.t.a(this.b, this.b.h());
            avb.b();
            return true;
         } else {
            return false;
         }
      }

      @Override
      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.d.a(☃, ☃);
         this.e.a(☃, ☃);
      }

      @Override
      public void a(int var1, int var2, int var3) {
      }
   }
}
