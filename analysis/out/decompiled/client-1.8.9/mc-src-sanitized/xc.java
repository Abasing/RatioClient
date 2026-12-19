import java.util.List;

public class xc extends wy {
   private zx c;

   public xc(adm var1) {
      super(snowman);
   }

   public xc(adm var1, pr var2, int var3) {
      this(snowman, snowman, new zx(zy.bz, 1, snowman));
   }

   public xc(adm var1, pr var2, zx var3) {
      super(snowman, snowman);
      this.c = snowman;
   }

   public xc(adm var1, double var2, double var4, double var6, int var8) {
      this(snowman, snowman, snowman, snowman, new zx(zy.bz, 1, snowman));
   }

   public xc(adm var1, double var2, double var4, double var6, zx var8) {
      super(snowman, snowman, snowman, snowman);
      this.c = snowman;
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

      this.c.b(snowman);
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
         List<pf> snowman = zy.bz.h(this.c);
         if (snowman != null && !snowman.isEmpty()) {
            aug snowmanx = this.aR().b(4.0, 2.0, 4.0);
            List<pr> snowmanxx = this.o.a(pr.class, snowmanx);
            if (!snowmanxx.isEmpty()) {
               for (pr snowmanxxx : snowmanxx) {
                  double snowmanxxxx = this.h(snowmanxxx);
                  if (snowmanxxxx < 16.0) {
                     double snowmanxxxxx = 1.0 - Math.sqrt(snowmanxxxx) / 4.0;
                     if (snowmanxxx == snowman.d) {
                        snowmanxxxxx = 1.0;
                     }

                     for (pf snowmanxxxxxx : snowman) {
                        int snowmanxxxxxxx = snowmanxxxxxx.a();
                        if (pe.a[snowmanxxxxxxx].b()) {
                           pe.a[snowmanxxxxxxx].a(this, this.n(), snowmanxxx, snowmanxxxxxx.c(), snowmanxxxxx);
                        } else {
                           int snowmanxxxxxxxx = (int)(snowmanxxxxx * snowmanxxxxxx.b() + 0.5);
                           if (snowmanxxxxxxxx > 20) {
                              snowmanxxx.c(new pf(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxx.c()));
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
      super.a(snowman);
      if (snowman.b("Potion", 10)) {
         this.c = zx.a(snowman.m("Potion"));
      } else {
         this.a(snowman.f("potionValue"));
      }

      if (this.c == null) {
         this.J();
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      if (this.c != null) {
         snowman.a("Potion", this.c.b(new dn()));
      }
   }
}
