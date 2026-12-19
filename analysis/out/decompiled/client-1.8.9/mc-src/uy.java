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
      super(☃);
   }

   public uy(adm var1, double var2, double var4, double var6, alz var8) {
      super(☃);
      this.d = ☃;
      this.k = true;
      this.a(0.98F, 0.98F);
      this.b(☃, ☃, ☃);
      this.v = 0.0;
      this.w = 0.0;
      this.x = 0.0;
      this.p = ☃;
      this.q = ☃;
      this.r = ☃;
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
      afh ☃ = this.d.c();
      if (☃.t() == arm.a) {
         this.J();
      } else {
         this.p = this.s;
         this.q = this.t;
         this.r = this.u;
         if (this.a++ == 0) {
            cj ☃x = new cj(this);
            if (this.o.p(☃x).c() == ☃) {
               this.o.g(☃x);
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
            cj ☃x = new cj(this);
            if (this.C) {
               this.v *= 0.7F;
               this.x *= 0.7F;
               this.w *= -0.5;
               if (this.o.p(☃x).c() != afi.M) {
                  this.J();
                  if (!this.e) {
                     if (this.o.a(☃, ☃x, true, cq.b, null, null) && !agr.e(this.o, ☃x.b()) && this.o.a(☃x, this.d, 3)) {
                        if (☃ instanceof agr) {
                           ((agr)☃).a_(this.o, ☃x);
                        }

                        if (this.c != null && ☃ instanceof agq) {
                           akw ☃xx = this.o.s(☃x);
                           if (☃xx != null) {
                              dn ☃xxx = new dn();
                              ☃xx.b(☃xxx);

                              for (String ☃xxxx : this.c.c()) {
                                 eb ☃xxxxx = this.c.a(☃xxxx);
                                 if (!☃xxxx.equals("x") && !☃xxxx.equals("y") && !☃xxxx.equals("z")) {
                                    ☃xxx.a(☃xxxx, ☃xxxxx.b());
                                 }
                              }

                              ☃xx.a(☃xxx);
                              ☃xx.p_();
                           }
                        }
                     } else if (this.b && this.o.Q().b("doEntityDrops")) {
                        this.a(new zx(☃, 1, ☃.a(this.d)), 0.0F);
                     }
                  }
               }
            } else if (this.a > 100 && !this.o.D && (☃x.o() < 1 || ☃x.o() > 256) || this.a > 600) {
               if (this.b && this.o.Q().b("doEntityDrops")) {
                  this.a(new zx(☃, 1, ☃.a(this.d)), 0.0F);
               }

               this.J();
            }
         }
      }
   }

   @Override
   public void e(float var1, float var2) {
      afh ☃ = this.d.c();
      if (this.f) {
         int ☃x = ns.f(☃ - 1.0F);
         if (☃x > 0) {
            List<pk> ☃xx = Lists.newArrayList(this.o.b(this, this.aR()));
            boolean ☃xxx = ☃ == afi.cf;
            ow ☃xxxx = ☃xxx ? ow.n : ow.o;

            for (pk ☃xxxxx : ☃xx) {
               ☃xxxxx.a(☃xxxx, (float)Math.min(ns.d(☃x * this.h), this.g));
            }

            if (☃xxx && this.V.nextFloat() < 0.05F + ☃x * 0.05) {
               int ☃xxxxx = this.d.b(aez.b);
               if (++☃xxxxx > 2) {
                  this.e = true;
               } else {
                  this.d = this.d.a(aez.b, ☃xxxxx);
               }
            }
         }
      }
   }

   @Override
   protected void b(dn var1) {
      afh ☃ = this.d != null ? this.d.c() : afi.a;
      jy ☃x = afh.c.c(☃);
      ☃.a("Block", ☃x == null ? "" : ☃x.toString());
      ☃.a("Data", (byte)☃.c(this.d));
      ☃.a("Time", (byte)this.a);
      ☃.a("DropItem", this.b);
      ☃.a("HurtEntities", this.f);
      ☃.a("FallHurtAmount", this.h);
      ☃.a("FallHurtMax", this.g);
      if (this.c != null) {
         ☃.a("TileEntityData", this.c);
      }
   }

   @Override
   protected void a(dn var1) {
      int ☃ = ☃.d("Data") & 255;
      if (☃.b("Block", 8)) {
         this.d = afh.b(☃.j("Block")).a(☃);
      } else if (☃.b("TileID", 99)) {
         this.d = afh.c(☃.f("TileID")).a(☃);
      } else {
         this.d = afh.c(☃.d("Tile") & 255).a(☃);
      }

      this.a = ☃.d("Time") & 255;
      afh ☃x = this.d.c();
      if (☃.b("HurtEntities", 99)) {
         this.f = ☃.n("HurtEntities");
         this.h = ☃.h("FallHurtAmount");
         this.g = ☃.f("FallHurtMax");
      } else if (☃x == afi.cf) {
         this.f = true;
      }

      if (☃.b("DropItem", 99)) {
         this.b = ☃.n("DropItem");
      }

      if (☃.b("TileEntityData", 10)) {
         this.c = ☃.m("TileEntityData");
      }

      if (☃x == null || ☃x.t() == arm.a) {
         this.d = afi.m.Q();
      }
   }

   public adm j() {
      return this.o;
   }

   public void a(boolean var1) {
      this.f = ☃;
   }

   @Override
   public boolean aJ() {
      return false;
   }

   @Override
   public void a(c var1) {
      super.a(☃);
      if (this.d != null) {
         afh ☃ = this.d.c();
         ☃.a("Immitating block ID", afh.a(☃));
         ☃.a("Immitating block data", ☃.c(this.d));
      }
   }

   public alz l() {
      return this.d;
   }
}
