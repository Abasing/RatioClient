import com.google.common.collect.Lists;
import java.util.List;

public class awf extends awd {
   private final List<awf.a> u = Lists.newArrayList();

   public awf(ave var1, int var2, int var3, int var4, int var5, int var6, avh.a... var7) {
      super(☃, ☃, ☃, ☃, ☃, ☃);
      this.k = false;

      for (int ☃ = 0; ☃ < ☃.length; ☃ += 2) {
         avh.a ☃x = ☃[☃];
         avh.a ☃xx = ☃ < ☃.length - 1 ? ☃[☃ + 1] : null;
         avs ☃xxx = this.a(☃, ☃ / 2 - 155, 0, ☃x);
         avs ☃xxxx = this.a(☃, ☃ / 2 - 155 + 160, 0, ☃xx);
         this.u.add(new awf.a(☃xxx, ☃xxxx));
      }
   }

   private avs a(ave var1, int var2, int var3, avh.a var4) {
      if (☃ == null) {
         return null;
      } else {
         int ☃ = ☃.c();
         return (avs)(☃.a() ? new awj(☃, ☃, ☃, ☃) : new awe(☃, ☃, ☃, ☃, ☃.t.c(☃)));
      }
   }

   public awf.a c(int var1) {
      return this.u.get(☃);
   }

   @Override
   protected int b() {
      return this.u.size();
   }

   @Override
   public int c() {
      return 400;
   }

   @Override
   protected int d() {
      return super.d() + 32;
   }

   public static class a implements awd.a {
      private final ave a = ave.A();
      private final avs b;
      private final avs c;

      public a(avs var1, avs var2) {
         this.b = ☃;
         this.c = ☃;
      }

      @Override
      public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
         if (this.b != null) {
            this.b.i = ☃;
            this.b.a(this.a, ☃, ☃);
         }

         if (this.c != null) {
            this.c.i = ☃;
            this.c.a(this.a, ☃, ☃);
         }
      }

      @Override
      public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (this.b.c(this.a, ☃, ☃)) {
            if (this.b instanceof awe) {
               this.a.t.a(((awe)this.b).c(), 1);
               this.b.j = this.a.t.c(avh.a.a(this.b.k));
            }

            return true;
         } else if (this.c != null && this.c.c(this.a, ☃, ☃)) {
            if (this.c instanceof awe) {
               this.a.t.a(((awe)this.c).c(), 1);
               this.c.j = this.a.t.c(avh.a.a(this.c.k));
            }

            return true;
         } else {
            return false;
         }
      }

      @Override
      public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
         if (this.b != null) {
            this.b.a(☃, ☃);
         }

         if (this.c != null) {
            this.c.a(☃, ☃);
         }
      }

      @Override
      public void a(int var1, int var2, int var3) {
      }
   }
}
