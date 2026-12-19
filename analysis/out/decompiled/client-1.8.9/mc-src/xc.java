import java.util.List;

public class xc extends wy {
   private zx c;

   public xc(adm var1) {
      super(☃);
   }

   public xc(adm var1, pr var2, int var3) {
      this(☃, ☃, new zx(zy.bz, 1, ☃));
   }

   public xc(adm var1, pr var2, zx var3) {
      super(☃, ☃);
      this.c = ☃;
   }

   public xc(adm var1, double var2, double var4, double var6, int var8) {
      this(☃, ☃, ☃, ☃, new zx(zy.bz, 1, ☃));
   }

   public xc(adm var1, double var2, double var4, double var6, zx var8) {
      super(☃, ☃, ☃, ☃);
      this.c = ☃;
   }

   @Override
   protected float m() {
      return 0.05F;
   }

   @Override
   protected float j() {
      return 0.5F;
   }

   @Override
   protected float l() {
      return -20.0F;
   }

   public void a(int var1) {
      if (this.c == null) {
         this.c = new zx(zy.bz, 1, 0);
      }

      this.c.b(☃);
   }

   public int o() {
      if (this.c == null) {
         this.c = new zx(zy.bz, 1, 0);
      }

      return this.c.i();
   }

   @Override
   protected void a(auh var1) {
      if (!this.o.D) {
         List<pf> ☃ = zy.bz.h(this.c);
         if (☃ != null && !☃.isEmpty()) {
            aug ☃x = this.aR().b(4.0, 2.0, 4.0);
            List<pr> ☃xx = this.o.a(pr.class, ☃x);
            if (!☃xx.isEmpty()) {
               for (pr ☃xxx : ☃xx) {
                  double ☃xxxx = this.h(☃xxx);
                  if (☃xxxx < 16.0) {
                     double ☃xxxxx = 1.0 - Math.sqrt(☃xxxx) / 4.0;
                     if (☃xxx == ☃.d) {
                        ☃xxxxx = 1.0;
                     }

                     for (pf ☃xxxxxx : ☃) {
                        int ☃xxxxxxx = ☃xxxxxx.a();
                        if (pe.a[☃xxxxxxx].b()) {
                           pe.a[☃xxxxxxx].a(this, this.n(), ☃xxx, ☃xxxxxx.c(), ☃xxxxx);
                        } else {
                           int ☃xxxxxxxx = (int)(☃xxxxx * ☃xxxxxx.b() + 0.5);
                           if (☃xxxxxxxx > 20) {
                              ☃xxx.c(new pf(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxx.c()));
                           }
                        }
                     }
                  }
               }
            }
         }

         this.o.b(2002, new cj(this), this.o());
         this.J();
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      if (☃.b("Potion", 10)) {
         this.c = zx.a(☃.m("Potion"));
      } else {
         this.a(☃.f("potionValue"));
      }

      if (this.c == null) {
         this.J();
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      if (this.c != null) {
         ☃.a("Potion", this.c.b(new dn()));
      }
   }
}
