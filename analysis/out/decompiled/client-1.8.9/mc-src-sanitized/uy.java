import com.google.common.collect.Lists;
import java.util.List;

public class uy extends pk {
   private alz d;
   public int a;
   public boolean b = true;
   private boolean e;
   private boolean f;
   private int g = 40;
   private float h = 2.0F;
   public dn c;

   public uy(adm var1) {
      super(snowman);
   }

   public uy(adm var1, double var2, double var4, double var6, alz var8) {
      super(snowman);
      this.d = snowman;
      this.k = true;
      this.a(0.98F, 0.98F);
      this.b(snowman, snowman, snowman);
      this.v = 0.0;
      this.w = 0.0;
      this.x = 0.0;
      this.p = snowman;
      this.q = snowman;
      this.r = snowman;
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   protected void h() {
   }

   @Override
   public boolean ad() {
      return !this.I;
   }

   @Override
   public void t_() {
      afh snowman = this.d.c();
      if (snowman.t() == arm.a) {
         this.J();
      } else {
         this.p = this.s;
         this.q = this.t;
         this.r = this.u;
         if (this.a++ == 0) {
            cj snowmanx = new cj(this);
            if (this.o.p(snowmanx).c() == snowman) {
               this.o.g(snowmanx);
            } else if (!this.o.D) {
               this.J();
               return;
            }
         }

         this.w -= 0.04F;
         this.d(this.v, this.w, this.x);
         this.v *= 0.98F;
         this.w *= 0.98F;
         this.x *= 0.98F;
         if (!this.o.D) {
            cj snowmanx = new cj(this);
            if (this.C) {
               this.v *= 0.7F;
               this.x *= 0.7F;
               this.w *= -0.5;
               if (this.o.p(snowmanx).c() != afi.M) {
                  this.J();
                  if (!this.e) {
                     if (this.o.a(snowman, snowmanx, true, cq.b, null, null) && !agr.e(this.o, snowmanx.b()) && this.o.a(snowmanx, this.d, 3)) {
                        if (snowman instanceof agr) {
                           ((agr)snowman).a_(this.o, snowmanx);
                        }

                        if (this.c != null && snowman instanceof agq) {
                           akw snowmanxx = this.o.s(snowmanx);
                           if (snowmanxx != null) {
                              dn snowmanxxx = new dn();
                              snowmanxx.b(snowmanxxx);

                              for (String snowmanxxxx : this.c.c()) {
                                 eb snowmanxxxxx = this.c.a(snowmanxxxx);
                                 if (!snowmanxxxx.equals("x") && !snowmanxxxx.equals("y") && !snowmanxxxx.equals("z")) {
                                    snowmanxxx.a(snowmanxxxx, snowmanxxxxx.b());
                                 }
                              }

                              snowmanxx.a(snowmanxxx);
                              snowmanxx.p_();
                           }
                        }
                     } else if (this.b && this.o.Q().b("doEntityDrops")) {
                        this.a(new zx(snowman, 1, snowman.a(this.d)), 0.0F);
                     }
                  }
               }
            } else if (this.a > 100 && !this.o.D && (snowmanx.o() < 1 || snowmanx.o() > 256) || this.a > 600) {
               if (this.b && this.o.Q().b("doEntityDrops")) {
                  this.a(new zx(snowman, 1, snowman.a(this.d)), 0.0F);
               }

               this.J();
            }
         }
      }
   }

   @Override
   public void e(float var1, float var2) {
      afh snowman = this.d.c();
      if (this.f) {
         int snowmanx = ns.f(snowman - 1.0F);
         if (snowmanx > 0) {
            List<pk> snowmanxx = Lists.newArrayList(this.o.b(this, this.aR()));
            boolean snowmanxxx = snowman == afi.cf;
            ow snowmanxxxx = snowmanxxx ? ow.n : ow.o;

            for (pk snowmanxxxxx : snowmanxx) {
               snowmanxxxxx.a(snowmanxxxx, (float)Math.min(ns.d(snowmanx * this.h), this.g));
            }

            if (snowmanxxx && this.V.nextFloat() < 0.05F + snowmanx * 0.05) {
               int snowmanxxxxx = this.d.b(aez.b);
               if (++snowmanxxxxx > 2) {
                  this.e = true;
               } else {
                  this.d = this.d.a(aez.b, snowmanxxxxx);
               }
            }
         }
      }
   }

   @Override
   protected void b(dn var1) {
      afh snowman = this.d != null ? this.d.c() : afi.a;
      jy snowmanx = afh.c.c(snowman);
      snowman.a("Block", snowmanx == null ? "" : snowmanx.toString());
      snowman.a("Data", (byte)snowman.c(this.d));
      snowman.a("Time", (byte)this.a);
      snowman.a("DropItem", this.b);
      snowman.a("HurtEntities", this.f);
      snowman.a("FallHurtAmount", this.h);
      snowman.a("FallHurtMax", this.g);
      if (this.c != null) {
         snowman.a("TileEntityData", this.c);
      }
   }

   @Override
   protected void a(dn var1) {
      int snowman = snowman.d("Data") & 255;
      if (snowman.b("Block", 8)) {
         this.d = afh.b(snowman.j("Block")).a(snowman);
      } else if (snowman.b("TileID", 99)) {
         this.d = afh.c(snowman.f("TileID")).a(snowman);
      } else {
         this.d = afh.c(snowman.d("Tile") & 255).a(snowman);
      }

      this.a = snowman.d("Time") & 255;
      afh snowmanx = this.d.c();
      if (snowman.b("HurtEntities", 99)) {
         this.f = snowman.n("HurtEntities");
         this.h = snowman.h("FallHurtAmount");
         this.g = snowman.f("FallHurtMax");
      } else if (snowmanx == afi.cf) {
         this.f = true;
      }

      if (snowman.b("DropItem", 99)) {
         this.b = snowman.n("DropItem");
      }

      if (snowman.b("TileEntityData", 10)) {
         this.c = snowman.m("TileEntityData");
      }

      if (snowmanx == null || snowmanx.t() == arm.a) {
         this.d = afi.m.Q();
      }
   }

   public adm j() {
      return this.o;
   }

   public void a(boolean var1) {
      this.f = snowman;
   }

   @Override
   public boolean aJ() {
      return false;
   }

   @Override
   public void a(c var1) {
      super.a(snowman);
      if (this.d != null) {
         afh snowman = this.d.c();
         snowman.a("Immitating block ID", afh.a(snowman));
         snowman.a("Immitating block data", snowman.c(this.d));
      }
   }

   public alz l() {
      return this.d;
   }
}
