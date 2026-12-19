import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

public class th extends ate {
   private adm b;
   private final List<cj> c = Lists.newArrayList();
   private final List<te> d = Lists.newArrayList();
   private final List<tf> e = Lists.newArrayList();
   private int f;

   public th(String var1) {
      super(☃);
   }

   public th(adm var1) {
      super(a(☃.t));
      this.b = ☃;
      this.c();
   }

   public void a(adm var1) {
      this.b = ☃;

      for (tf ☃ : this.e) {
         ☃.a(☃);
      }
   }

   public void a(cj var1) {
      if (this.c.size() <= 64) {
         if (!this.e(☃)) {
            this.c.add(☃);
         }
      }
   }

   public void a() {
      this.f++;

      for (tf ☃ : this.e) {
         ☃.a(this.f);
      }

      this.e();
      this.f();
      this.g();
      if (this.f % 400 == 0) {
         this.c();
      }
   }

   private void e() {
      Iterator<tf> ☃ = this.e.iterator();

      while (☃.hasNext()) {
         tf ☃x = ☃.next();
         if (☃x.g()) {
            ☃.remove();
            this.c();
         }
      }
   }

   public List<tf> b() {
      return this.e;
   }

   public tf a(cj var1, int var2) {
      tf ☃ = null;
      double ☃x = Float.MAX_VALUE;

      for (tf ☃xx : this.e) {
         double ☃xxx = ☃xx.a().i(☃);
         if (!(☃xxx >= ☃x)) {
            float ☃xxxx = ☃ + ☃xx.b();
            if (!(☃xxx > ☃xxxx * ☃xxxx)) {
               ☃ = ☃xx;
               ☃x = ☃xxx;
            }
         }
      }

      return ☃;
   }

   private void f() {
      if (!this.c.isEmpty()) {
         this.b(this.c.remove(0));
      }
   }

   private void g() {
      for (int ☃ = 0; ☃ < this.d.size(); ☃++) {
         te ☃x = this.d.get(☃);
         tf ☃xx = this.a(☃x.d(), 32);
         if (☃xx == null) {
            ☃xx = new tf(this.b);
            this.e.add(☃xx);
            this.c();
         }

         ☃xx.a(☃x);
      }

      this.d.clear();
   }

   private void b(cj var1) {
      int ☃ = 16;
      int ☃x = 4;
      int ☃xx = 16;

      for (int ☃xxx = -☃; ☃xxx < ☃; ☃xxx++) {
         for (int ☃xxxx = -☃x; ☃xxxx < ☃x; ☃xxxx++) {
            for (int ☃xxxxx = -☃xx; ☃xxxxx < ☃xx; ☃xxxxx++) {
               cj ☃xxxxxx = ☃.a(☃xxx, ☃xxxx, ☃xxxxx);
               if (this.f(☃xxxxxx)) {
                  te ☃xxxxxxx = this.c(☃xxxxxx);
                  if (☃xxxxxxx == null) {
                     this.d(☃xxxxxx);
                  } else {
                     ☃xxxxxxx.a(this.f);
                  }
               }
            }
         }
      }
   }

   private te c(cj var1) {
      for (te ☃ : this.d) {
         if (☃.d().n() == ☃.n() && ☃.d().p() == ☃.p() && Math.abs(☃.d().o() - ☃.o()) <= 1) {
            return ☃;
         }
      }

      for (tf ☃x : this.e) {
         te ☃xx = ☃x.e(☃);
         if (☃xx != null) {
            return ☃xx;
         }
      }

      return null;
   }

   private void d(cj var1) {
      cq ☃ = agh.h(this.b, ☃);
      cq ☃x = ☃.d();
      int ☃xx = this.a(☃, ☃, 5);
      int ☃xxx = this.a(☃, ☃x, ☃xx + 1);
      if (☃xx != ☃xxx) {
         this.d.add(new te(☃, ☃xx < ☃xxx ? ☃ : ☃x, this.f));
      }
   }

   private int a(cj var1, cq var2, int var3) {
      int ☃ = 0;

      for (int ☃x = 1; ☃x <= 5; ☃x++) {
         if (this.b.i(☃.a(☃, ☃x))) {
            if (++☃ >= ☃) {
               return ☃;
            }
         }
      }

      return ☃;
   }

   private boolean e(cj var1) {
      for (cj ☃ : this.c) {
         if (☃.equals(☃)) {
            return true;
         }
      }

      return false;
   }

   private boolean f(cj var1) {
      afh ☃ = this.b.p(☃).c();
      return ☃ instanceof agh ? ☃.t() == arm.d : false;
   }

   @Override
   public void a(dn var1) {
      this.f = ☃.f("Tick");
      du ☃ = ☃.c("Villages", 10);

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         dn ☃xx = ☃.b(☃x);
         tf ☃xxx = new tf();
         ☃xxx.a(☃xx);
         this.e.add(☃xxx);
      }
   }

   @Override
   public void b(dn var1) {
      ☃.a("Tick", this.f);
      du ☃ = new du();

      for (tf ☃x : this.e) {
         dn ☃xx = new dn();
         ☃x.b(☃xx);
         ☃.a(☃xx);
      }

      ☃.a("Villages", ☃);
   }

   public static String a(anm var0) {
      return "villages" + ☃.l();
   }
}
