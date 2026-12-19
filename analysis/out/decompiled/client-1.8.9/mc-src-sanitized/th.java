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
      super(snowman);
   }

   public th(adm var1) {
      super(a(snowman.t));
      this.b = snowman;
      this.c();
   }

   public void a(adm var1) {
      this.b = snowman;

      for (tf snowman : this.e) {
         snowman.a(snowman);
      }
   }

   public void a(cj var1) {
      if (this.c.size() <= 64) {
         if (!this.e(snowman)) {
            this.c.add(snowman);
         }
      }
   }

   public void a() {
      this.f++;

      for (tf snowman : this.e) {
         snowman.a(this.f);
      }

      this.e();
      this.f();
      this.g();
      if (this.f % 400 == 0) {
         this.c();
      }
   }

   private void e() {
      Iterator<tf> snowman = this.e.iterator();

      while (snowman.hasNext()) {
         tf snowmanx = snowman.next();
         if (snowmanx.g()) {
            snowman.remove();
            this.c();
         }
      }
   }

   public List<tf> b() {
      return this.e;
   }

   public tf a(cj var1, int var2) {
      tf snowman = null;
      double snowmanx = Float.MAX_VALUE;

      for (tf snowmanxx : this.e) {
         double snowmanxxx = snowmanxx.a().i(snowman);
         if (!(snowmanxxx >= snowmanx)) {
            float snowmanxxxx = snowman + snowmanxx.b();
            if (!(snowmanxxx > snowmanxxxx * snowmanxxxx)) {
               snowman = snowmanxx;
               snowmanx = snowmanxxx;
            }
         }
      }

      return snowman;
   }

   private void f() {
      if (!this.c.isEmpty()) {
         this.b(this.c.remove(0));
      }
   }

   private void g() {
      for (int snowman = 0; snowman < this.d.size(); snowman++) {
         te snowmanx = this.d.get(snowman);
         tf snowmanxx = this.a(snowmanx.d(), 32);
         if (snowmanxx == null) {
            snowmanxx = new tf(this.b);
            this.e.add(snowmanxx);
            this.c();
         }

         snowmanxx.a(snowmanx);
      }

      this.d.clear();
   }

   private void b(cj var1) {
      int snowman = 16;
      int snowmanx = 4;
      int snowmanxx = 16;

      for (int snowmanxxx = -snowman; snowmanxxx < snowman; snowmanxxx++) {
         for (int snowmanxxxx = -snowmanx; snowmanxxxx < snowmanx; snowmanxxxx++) {
            for (int snowmanxxxxx = -snowmanxx; snowmanxxxxx < snowmanxx; snowmanxxxxx++) {
               cj snowmanxxxxxx = snowman.a(snowmanxxx, snowmanxxxx, snowmanxxxxx);
               if (this.f(snowmanxxxxxx)) {
                  te snowmanxxxxxxx = this.c(snowmanxxxxxx);
                  if (snowmanxxxxxxx == null) {
                     this.d(snowmanxxxxxx);
                  } else {
                     snowmanxxxxxxx.a(this.f);
                  }
               }
            }
         }
      }
   }

   private te c(cj var1) {
      for (te snowman : this.d) {
         if (snowman.d().n() == snowman.n() && snowman.d().p() == snowman.p() && Math.abs(snowman.d().o() - snowman.o()) <= 1) {
            return snowman;
         }
      }

      for (tf snowmanx : this.e) {
         te snowmanxx = snowmanx.e(snowman);
         if (snowmanxx != null) {
            return snowmanxx;
         }
      }

      return null;
   }

   private void d(cj var1) {
      cq snowman = agh.h(this.b, snowman);
      cq snowmanx = snowman.d();
      int snowmanxx = this.a(snowman, snowman, 5);
      int snowmanxxx = this.a(snowman, snowmanx, snowmanxx + 1);
      if (snowmanxx != snowmanxxx) {
         this.d.add(new te(snowman, snowmanxx < snowmanxxx ? snowman : snowmanx, this.f));
      }
   }

   private int a(cj var1, cq var2, int var3) {
      int snowman = 0;

      for (int snowmanx = 1; snowmanx <= 5; snowmanx++) {
         if (this.b.i(snowman.a(snowman, snowmanx))) {
            if (++snowman >= snowman) {
               return snowman;
            }
         }
      }

      return snowman;
   }

   private boolean e(cj var1) {
      for (cj snowman : this.c) {
         if (snowman.equals(snowman)) {
            return true;
         }
      }

      return false;
   }

   private boolean f(cj var1) {
      afh snowman = this.b.p(snowman).c();
      return snowman instanceof agh ? snowman.t() == arm.d : false;
   }

   @Override
   public void a(dn var1) {
      this.f = snowman.f("Tick");
      du snowman = snowman.c("Villages", 10);

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         dn snowmanxx = snowman.b(snowmanx);
         tf snowmanxxx = new tf();
         snowmanxxx.a(snowmanxx);
         this.e.add(snowmanxxx);
      }
   }

   @Override
   public void b(dn var1) {
      snowman.a("Tick", this.f);
      du snowman = new du();

      for (tf snowmanx : this.e) {
         dn snowmanxx = new dn();
         snowmanx.b(snowmanxx);
         snowman.a(snowmanxx);
      }

      snowman.a("Villages", snowman);
   }

   public static String a(anm var0) {
      return "villages" + snowman.l();
   }
}
