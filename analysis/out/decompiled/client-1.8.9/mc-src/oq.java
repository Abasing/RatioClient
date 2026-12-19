import com.google.common.collect.Lists;
import java.util.List;

public class oq implements og {
   private String a;
   private int b;
   private zx[] c;
   private List<oh> d;
   private boolean e;

   public oq(String var1, boolean var2, int var3) {
      this.a = ☃;
      this.e = ☃;
      this.b = ☃;
      this.c = new zx[☃];
   }

   public oq(eu var1, int var2) {
      this(☃.c(), true, ☃);
   }

   public void a(oh var1) {
      if (this.d == null) {
         this.d = Lists.newArrayList();
      }

      this.d.add(☃);
   }

   public void b(oh var1) {
      this.d.remove(☃);
   }

   @Override
   public zx a(int var1) {
      return ☃ >= 0 && ☃ < this.c.length ? this.c[☃] : null;
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.c[☃] != null) {
         if (this.c[☃].b <= ☃) {
            zx ☃ = this.c[☃];
            this.c[☃] = null;
            this.p_();
            return ☃;
         } else {
            zx ☃ = this.c[☃].a(☃);
            if (this.c[☃].b == 0) {
               this.c[☃] = null;
            }

            this.p_();
            return ☃;
         }
      } else {
         return null;
      }
   }

   public zx a(zx var1) {
      zx ☃ = ☃.k();

      for (int ☃x = 0; ☃x < this.b; ☃x++) {
         zx ☃xx = this.a(☃x);
         if (☃xx == null) {
            this.a(☃x, ☃);
            this.p_();
            return null;
         }

         if (zx.c(☃xx, ☃)) {
            int ☃xxx = Math.min(this.q_(), ☃xx.c());
            int ☃xxxx = Math.min(☃.b, ☃xxx - ☃xx.b);
            if (☃xxxx > 0) {
               ☃xx.b += ☃xxxx;
               ☃.b -= ☃xxxx;
               if (☃.b <= 0) {
                  this.p_();
                  return null;
               }
            }
         }
      }

      if (☃.b != ☃.b) {
         this.p_();
      }

      return ☃;
   }

   @Override
   public zx b(int var1) {
      if (this.c[☃] != null) {
         zx ☃ = this.c[☃];
         this.c[☃] = null;
         return ☃;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.c[☃] = ☃;
      if (☃ != null && ☃.b > this.q_()) {
         ☃.b = this.q_();
      }

      this.p_();
   }

   @Override
   public int o_() {
      return this.b;
   }

   @Override
   public String e_() {
      return this.a;
   }

   @Override
   public boolean l_() {
      return this.e;
   }

   public void a(String var1) {
      this.e = true;
      this.a = ☃;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public void p_() {
      if (this.d != null) {
         for (int ☃ = 0; ☃ < this.d.size(); ☃++) {
            this.d.get(☃).a(this);
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return true;
   }

   @Override
   public void b(wn var1) {
   }

   @Override
   public void c(wn var1) {
   }

   @Override
   public boolean b(int var1, zx var2) {
      return true;
   }

   @Override
   public int a_(int var1) {
      return 0;
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void l() {
      for (int ☃ = 0; ☃ < this.c.length; ☃++) {
         this.c[☃] = null;
      }
   }
}
