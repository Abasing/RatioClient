package mc;
import java.util.List;
import net.badlion.a.UR;
import net.badlion.a.aCU;
import net.badlion.a.afB;
import net.badlion.a.db;

public class wq extends pk implements wv {
   public int d = -1;
   public int e = -1;
   public int f = -1;
   private afh g;
   private int h;
   public boolean i;
   public int a;
   public int b;
   public pk c;
   private int ar;
   private int as;
   private double at = 2.0;
   private int au;
   public aCU customCosmetic;

   public wq(adm var1) {
      super(var1);
      this.j = 10.0;
      this.a(0.5F, 0.5F);
   }

   public wq(adm var1, double var2, double var4, double var6) {
      super(var1);
      this.j = 10.0;
      this.a(0.5F, 0.5F);
      this.b(var2, var4, var6);
   }

   public wq(adm var1, pr var2, pr var3, float var4, float var5) {
      super(var1);
      this.j = 10.0;
      this.c = var2;
      if (var2 instanceof wn) {
         this.customCosmetic = db.getInstance().eY().bsA().K(var2.aK());
         this.a = 1;
      }

      this.t = var2.t + var2.aS() - 0.1F;
      double var6 = var3.s - var2.s;
      double var8 = var3.aR().b + var3.K / 3.0F - this.t;
      double var10 = var3.u - var2.u;
      double var12 = ns.a(var6 * var6 + var10 * var10);
      if (var12 >= 1.0E-7) {
         float var14 = (float)(ns.b(var10, var6) * 180.0 / Math.PI) - 90.0F;
         float var15 = (float)(-(ns.b(var8, var12) * 180.0 / Math.PI));
         double var16 = var6 / var12;
         double var18 = var10 / var12;
         this.b(var2.s + var16, this.t, var2.u + var18, var14, var15);
         float var20 = (float)(var12 * 0.2F);
         this.c(var6, var8 + var20, var10, var4, var5);
      }
   }

   public wq(adm var1, pr var2, float var3) {
      super(var1);
      this.j = 10.0;
      this.c = var2;
      if (var2 instanceof wn) {
         this.customCosmetic = db.getInstance().eY().bsA().K(var2.aK());
         this.a = 1;
      }

      this.a(0.5F, 0.5F);
      this.b(var2.s, var2.t + var2.aS(), var2.u, var2.y, var2.z);
      this.s = this.s - ns.b(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.t -= 0.1F;
      this.u = this.u - ns.a(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.b(this.s, this.t, this.u);
      this.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI);
      this.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI);
      this.w = -ns.a(this.z / 180.0F * (float) Math.PI);
      this.c(this.v, this.w, this.x, var3 * 1.5F, 1.0F);
   }

   @Override
   protected void h() {
      this.ac.a(16, Byte.valueOf((byte)0));
   }

   public void c(double var1, double var3, double var5, float var7, float var8) {
      float var9 = ns.a(var1 * var1 + var3 * var3 + var5 * var5);
      var1 /= var9;
      var3 /= var9;
      var5 /= var9;
      var1 += this.V.nextGaussian() * (this.V.nextBoolean() ? -1 : 1) * 0.0075F * var8;
      var3 += this.V.nextGaussian() * (this.V.nextBoolean() ? -1 : 1) * 0.0075F * var8;
      var5 += this.V.nextGaussian() * (this.V.nextBoolean() ? -1 : 1) * 0.0075F * var8;
      var1 *= var7;
      var3 *= var7;
      var5 *= var7;
      this.v = var1;
      this.w = var3;
      this.x = var5;
      float var10 = ns.a(var1 * var1 + var5 * var5);
      this.A = this.y = (float)(ns.b(var1, var5) * 180.0 / Math.PI);
      this.B = this.z = (float)(ns.b(var3, var10) * 180.0 / Math.PI);
      this.ar = 0;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.b(var1, var3, var5);
      this.b(var7, var8);
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.v = var1;
      this.w = var3;
      this.x = var5;
      if (this.B == 0.0F && this.A == 0.0F) {
         float var7 = ns.a(var1 * var1 + var5 * var5);
         this.A = this.y = (float)(ns.b(var1, var5) * 180.0 / Math.PI);
         this.B = this.z = (float)(ns.b(var3, var7) * 180.0 / Math.PI);
         this.B = this.z;
         this.A = this.y;
         this.b(this.s, this.t, this.u, this.y, this.z);
         this.ar = 0;
      }
   }

   @Override
   public void t_() {
      super.t_();
      if (this.B == 0.0F && this.A == 0.0F) {
         float var1 = ns.a(this.v * this.v + this.x * this.x);
         this.A = this.y = (float)(ns.b(this.v, this.x) * 180.0 / Math.PI);
         this.B = this.z = (float)(ns.b(this.w, var1) * 180.0 / Math.PI);
      }

      cj var18 = new cj(this.d, this.e, this.f);
      alz var2 = this.o.p(var18);
      afh var3 = var2.c();
      if (var3.t() != arm.a) {
         var3.a((adq)this.o, var18);
         aug var4 = var3.a(this.o, var18, var2);
         if (var4 != null && var4.a(new aui(this.s, this.t, this.u))) {
            this.i = true;
         }
      }

      if (this.b > 0) {
         this.b--;
      }

      if (this.i) {
         int var19 = var3.c(var2);
         if (var3 == this.g && var19 == this.h) {
            this.ar++;
            if (this.ar >= 1200) {
               this.J();
            }
         } else {
            this.i = false;
            this.v = this.v * (this.V.nextFloat() * 0.2F);
            this.w = this.w * (this.V.nextFloat() * 0.2F);
            this.x = this.x * (this.V.nextFloat() * 0.2F);
            this.ar = 0;
            this.as = 0;
         }
      } else {
         this.as++;
         aui var20 = new aui(this.s, this.t, this.u);
         aui var5 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         auh var6 = this.o.a(var20, var5, false, true, false);
         var20 = new aui(this.s, this.t, this.u);
         var5 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         if (var6 != null) {
            var5 = new aui(var6.c.a, var6.c.b, var6.c.c);
         }

         pk var7 = null;
         List var8 = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double var9 = 0.0;

         for (int var11 = 0; var11 < var8.size(); var11++) {
            pk var12 = (pk)var8.get(var11);
            if (var12.ad() && (var12 != this.c || this.as >= 5)) {
               float var13 = 0.3F;
               aug var14 = var12.aR().b(var13, var13, var13);
               auh var15 = var14.a(var20, var5);
               if (var15 != null) {
                  double var16 = var20.g(var15.c);
                  if (var16 < var9 || var9 == 0.0) {
                     var7 = var12;
                     var9 = var16;
                  }
               }
            }
         }

         if (var7 != null) {
            var6 = new auh(var7);
         }

         if (var6 != null && var6.d != null && var6.d instanceof wn) {
            wn var23 = (wn)var6.d;
            if (var23.bA.a || this.c instanceof wn && !((wn)this.c).a(var23)) {
               var6 = null;
            }

            if (this.c instanceof wn && var6 != null) {
               db.getInstance().getWrapper().getActiveModProfile().getOofMod().axv().a(((wn)this.c).getBadlionEntity(), var23.getBadlionEntity(), afB.ARROW);
            }
         }

         if (var6 != null) {
            if (var6.d != null) {
               float var24 = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
               int var28 = ns.f(var24 * this.at);
               if (this.l()) {
                  var28 += this.V.nextInt(var28 / 2 + 2);
               }

               ow var31;
               if (this.c == null) {
                  var31 = ow.a(this, this);
               } else {
                  var31 = ow.a(this, this.c);
               }

               if (this.at() && !(var6.d instanceof vo)) {
                  var6.d.e(5);
               }

               if (var6.d.a(var31, (float)var28)) {
                  if (var6.d instanceof pr) {
                     pr var34 = (pr)var6.d;
                     if (!this.o.D) {
                        var34.o(var34.bv() + 1);
                        if (var34 instanceof wn) {
                           var34.getCosmeticRenderData().ai(this.customCosmetic);
                           var34.getCosmeticRenderData().bud();
                        }
                     }

                     if (this.au > 0) {
                        float var37 = ns.a(this.v * this.v + this.x * this.x);
                        if (var37 > 0.0F) {
                           var6.d.g(this.v * this.au * 0.6F / var37, 0.1, this.x * this.au * 0.6F / var37);
                        }
                     }

                     if (this.c instanceof pr) {
                        ack.a(var34, this.c);
                        ack.b((pr)this.c, var34);
                     }

                     if (this.c != null && var6.d != this.c && var6.d instanceof wn && this.c instanceof lf) {
                        ((lf)this.c).a.a(new gm(6, 0.0F));
                     }
                  }

                  this.a("random.bowhit", 1.0F, 1.2F / (this.V.nextFloat() * 0.2F + 0.9F));
                  if (!(var6.d instanceof vo)) {
                     this.J();
                  }
               } else {
                  this.v *= -0.1F;
                  this.w *= -0.1F;
                  this.x *= -0.1F;
                  this.y += 180.0F;
                  this.A += 180.0F;
                  this.as = 0;
               }

               if (this.o.D) {
                  db.getInstance().getWrapper().getActiveModProfile().getPvpInfo().a((UR)this.getBadlionEntity(), var6.d.getBadlionEntity());
               }
            } else {
               boolean var25 = this.g == null;
               cj var29 = var6.a();
               this.d = var29.n();
               this.e = var29.o();
               this.f = var29.p();
               alz var32 = this.o.p(var29);
               this.g = var32.c();
               this.h = this.g.c(var32);
               this.v = (float)(var6.c.a - this.s);
               this.w = (float)(var6.c.b - this.t);
               this.x = (float)(var6.c.c - this.u);
               float var35 = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
               this.s = this.s - this.v / var35 * 0.05F;
               this.t = this.t - this.w / var35 * 0.05F;
               this.u = this.u - this.x / var35 * 0.05F;
               this.a("random.bowhit", 1.0F, 1.2F / (this.V.nextFloat() * 0.2F + 0.9F));
               this.i = true;
               this.b = 7;
               this.a(false);
               if (this.g.t() != arm.a) {
                  this.g.a(this.o, var29, var32, this);
               }

               if (var25 && this.e().D) {
                  db.getInstance().getWrapper().getActiveModProfile().getPvpInfo().a((UR)this.getBadlionEntity());
               }
            }
         }

         if (this.l()) {
            for (int var26 = 0; var26 < 4; var26++) {
               this.o.a(cy.j, this.s + this.v * var26 / 4.0, this.t + this.w * var26 / 4.0, this.u + this.x * var26 / 4.0, -this.v, -this.w + 0.2, -this.x);
            }
         }

         this.s = this.s + this.v;
         this.t = this.t + this.w;
         this.u = this.u + this.x;
         float var27 = ns.a(this.v * this.v + this.x * this.x);
         this.y = (float)(ns.b(this.v, this.x) * 180.0 / Math.PI);
         this.z = (float)(ns.b(this.w, var27) * 180.0 / Math.PI);

         while (this.z - this.B < -180.0F) {
            this.B -= 360.0F;
         }

         while (this.z - this.B >= 180.0F) {
            this.B += 360.0F;
         }

         while (this.y - this.A < -180.0F) {
            this.A -= 360.0F;
         }

         while (this.y - this.A >= 180.0F) {
            this.A += 360.0F;
         }

         this.z = this.B + (this.z - this.B) * 0.2F;
         this.y = this.A + (this.y - this.A) * 0.2F;
         float var30 = 0.99F;
         float var33 = 0.05F;
         if (this.V()) {
            for (int var36 = 0; var36 < 4; var36++) {
               float var38 = 0.25F;
               this.o.a(cy.e, this.s - this.v * var38, this.t - this.w * var38, this.u - this.x * var38, this.v, this.w, this.x);
            }

            var30 = 0.6F;
         }

         if (this.U()) {
            this.N();
         }

         this.v *= var30;
         this.w *= var30;
         this.x *= var30;
         this.w -= var33;
         this.b(this.s, this.t, this.u);
         this.Q();
      }
   }

   @Override
   public void b(dn var1) {
      var1.a("xTile", (short)this.d);
      var1.a("yTile", (short)this.e);
      var1.a("zTile", (short)this.f);
      var1.a("life", (short)this.ar);
      jy var2 = (jy)afh.c.c(this.g);
      var1.a("inTile", var2 == null ? "" : var2.toString());
      var1.a("inData", (byte)this.h);
      var1.a("shake", (byte)this.b);
      var1.a("inGround", (byte)(this.i ? 1 : 0));
      var1.a("pickup", (byte)this.a);
      var1.a("damage", this.at);
   }

   @Override
   public void a(dn var1) {
      this.d = var1.e("xTile");
      this.e = var1.e("yTile");
      this.f = var1.e("zTile");
      this.ar = var1.e("life");
      if (var1.b("inTile", 8)) {
         this.g = afh.b(var1.j("inTile"));
      } else {
         this.g = afh.c(var1.d("inTile") & 255);
      }

      this.h = var1.d("inData") & 255;
      this.b = var1.d("shake") & 255;
      this.i = var1.d("inGround") == 1;
      if (var1.b("damage", 99)) {
         this.at = var1.i("damage");
      }

      if (var1.b("pickup", 99)) {
         this.a = var1.d("pickup");
      } else if (var1.b("player", 99)) {
         this.a = var1.n("player") ? 1 : 0;
      }
   }

   @Override
   public void d(wn var1) {
      if (!this.o.D && this.i && this.b <= 0) {
         boolean var2 = this.a == 1 || this.a == 2 && var1.bA.d;
         if (this.a == 1 && !var1.bi.a(new zx(zy.g, 1))) {
            var2 = false;
         }

         if (var2) {
            this.a("random.pop", 0.2F, ((this.V.nextFloat() - this.V.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            var1.a(this, 1);
            this.J();
         }
      }
   }

   @Override
   protected boolean s_() {
      return false;
   }

   public void b(double var1) {
      this.at = var1;
   }

   public double j() {
      return this.at;
   }

   public void a(int var1) {
      this.au = var1;
   }

   @Override
   public boolean aD() {
      return false;
   }

   @Override
   public float aS() {
      return 0.0F;
   }

   public void a(boolean var1) {
      byte var2 = this.ac.a(16);
      if (var1) {
         this.ac.b(16, (byte)(var2 | 1));
      } else {
         this.ac.b(16, (byte)(var2 & -2));
      }
   }

   public boolean l() {
      byte var1 = this.ac.a(16);
      return (var1 & 1) != 0;
   }

   public boolean isStuck() {
      return this.i || this.as == 0;
   }
}
