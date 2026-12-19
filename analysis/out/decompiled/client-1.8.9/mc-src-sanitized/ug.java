import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

public class ug extends ps implements uc, ud, vq {
   public double a;
   public double b;
   public double c;
   public double[][] bk = new double[64][3];
   public int bl = -1;
   public ue[] bm;
   public ue bn;
   public ue bo;
   public ue bp;
   public ue bq;
   public ue br;
   public ue bs;
   public ue bt;
   public float bu;
   public float bv;
   public boolean bw;
   public boolean bx;
   private pk bA;
   public int by;
   public uf bz;

   public ug(adm var1) {
      super(snowman);
      this.bm = new ue[]{
         this.bn = new ue(this, "head", 6.0F, 6.0F),
         this.bo = new ue(this, "body", 8.0F, 8.0F),
         this.bp = new ue(this, "tail", 4.0F, 4.0F),
         this.bq = new ue(this, "tail", 4.0F, 4.0F),
         this.br = new ue(this, "tail", 4.0F, 4.0F),
         this.bs = new ue(this, "wing", 4.0F, 4.0F),
         this.bt = new ue(this, "wing", 4.0F, 4.0F)
      };
      this.i(this.bu());
      this.a(16.0F, 8.0F);
      this.T = true;
      this.ab = true;
      this.b = 100.0;
      this.ah = true;
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(200.0);
   }

   @Override
   protected void h() {
      super.h();
   }

   public double[] b(int var1, float var2) {
      if (this.bn() <= 0.0F) {
         snowman = 0.0F;
      }

      snowman = 1.0F - snowman;
      int snowman = this.bl - snowman * 1 & 63;
      int snowmanx = this.bl - snowman * 1 - 1 & 63;
      double[] snowmanxx = new double[3];
      double snowmanxxx = this.bk[snowman][0];
      double snowmanxxxx = ns.g(this.bk[snowmanx][0] - snowmanxxx);
      snowmanxx[0] = snowmanxxx + snowmanxxxx * snowman;
      snowmanxxx = this.bk[snowman][1];
      snowmanxxxx = this.bk[snowmanx][1] - snowmanxxx;
      snowmanxx[1] = snowmanxxx + snowmanxxxx * snowman;
      snowmanxx[2] = this.bk[snowman][2] + (this.bk[snowmanx][2] - this.bk[snowman][2]) * snowman;
      return snowmanxx;
   }

   @Override
   public void m() {
      if (this.o.D) {
         float snowman = ns.b(this.bv * (float) Math.PI * 2.0F);
         float snowmanx = ns.b(this.bu * (float) Math.PI * 2.0F);
         if (snowmanx <= -0.3F && snowman >= -0.3F && !this.R()) {
            this.o.a(this.s, this.t, this.u, "mob.enderdragon.wings", 5.0F, 0.8F + this.V.nextFloat() * 0.3F, false);
         }
      }

      this.bu = this.bv;
      if (this.bn() <= 0.0F) {
         float snowman = (this.V.nextFloat() - 0.5F) * 8.0F;
         float snowmanx = (this.V.nextFloat() - 0.5F) * 4.0F;
         float snowmanxx = (this.V.nextFloat() - 0.5F) * 8.0F;
         this.o.a(cy.b, this.s + snowman, this.t + 2.0 + snowmanx, this.u + snowmanxx, 0.0, 0.0, 0.0);
      } else {
         this.n();
         float snowman = 0.2F / (ns.a(this.v * this.v + this.x * this.x) * 10.0F + 1.0F);
         snowman *= (float)Math.pow(2.0, this.w);
         if (this.bx) {
            this.bv += snowman * 0.5F;
         } else {
            this.bv += snowman;
         }

         this.y = ns.g(this.y);
         if (this.ce()) {
            this.bv = 0.5F;
         } else {
            if (this.bl < 0) {
               for (int snowmanx = 0; snowmanx < this.bk.length; snowmanx++) {
                  this.bk[snowmanx][0] = this.y;
                  this.bk[snowmanx][1] = this.t;
               }
            }

            if (++this.bl == this.bk.length) {
               this.bl = 0;
            }

            this.bk[this.bl][0] = this.y;
            this.bk[this.bl][1] = this.t;
            if (this.o.D) {
               if (this.bc > 0) {
                  double snowmanx = this.s + (this.bd - this.s) / this.bc;
                  double snowmanxx = this.t + (this.be - this.t) / this.bc;
                  double snowmanxxx = this.u + (this.bf - this.u) / this.bc;
                  double snowmanxxxx = ns.g(this.bg - this.y);
                  this.y = (float)(this.y + snowmanxxxx / this.bc);
                  this.z = (float)(this.z + (this.bh - this.z) / this.bc);
                  this.bc--;
                  this.b(snowmanx, snowmanxx, snowmanxxx);
                  this.b(this.y, this.z);
               }
            } else {
               double snowmanx = this.a - this.s;
               double snowmanxx = this.b - this.t;
               double snowmanxxx = this.c - this.u;
               double snowmanxxxx = snowmanx * snowmanx + snowmanxx * snowmanxx + snowmanxxx * snowmanxxx;
               if (this.bA != null) {
                  this.a = this.bA.s;
                  this.c = this.bA.u;
                  double snowmanxxxxx = this.a - this.s;
                  double snowmanxxxxxx = this.c - this.u;
                  double snowmanxxxxxxx = Math.sqrt(snowmanxxxxx * snowmanxxxxx + snowmanxxxxxx * snowmanxxxxxx);
                  double snowmanxxxxxxxx = 0.4F + snowmanxxxxxxx / 80.0 - 1.0;
                  if (snowmanxxxxxxxx > 10.0) {
                     snowmanxxxxxxxx = 10.0;
                  }

                  this.b = this.bA.aR().b + snowmanxxxxxxxx;
               } else {
                  this.a = this.a + this.V.nextGaussian() * 2.0;
                  this.c = this.c + this.V.nextGaussian() * 2.0;
               }

               if (this.bw || snowmanxxxx < 100.0 || snowmanxxxx > 22500.0 || this.D || this.E) {
                  this.cf();
               }

               snowmanxx /= ns.a(snowmanx * snowmanx + snowmanxxx * snowmanxxx);
               float snowmanxxxxx = 0.6F;
               snowmanxx = ns.a(snowmanxx, (double)(-snowmanxxxxx), (double)snowmanxxxxx);
               this.w += snowmanxx * 0.1F;
               this.y = ns.g(this.y);
               double snowmanxxxxxx = 180.0 - ns.b(snowmanx, snowmanxxx) * 180.0 / (float) Math.PI;
               double snowmanxxxxxxx = ns.g(snowmanxxxxxx - this.y);
               if (snowmanxxxxxxx > 50.0) {
                  snowmanxxxxxxx = 50.0;
               }

               if (snowmanxxxxxxx < -50.0) {
                  snowmanxxxxxxx = -50.0;
               }

               aui snowmanxxxxxxxx = new aui(this.a - this.s, this.b - this.t, this.c - this.u).a();
               double snowmanxxxxxxxxx = -ns.b(this.y * (float) Math.PI / 180.0F);
               aui snowmanxxxxxxxxxx = new aui(ns.a(this.y * (float) Math.PI / 180.0F), this.w, snowmanxxxxxxxxx).a();
               float snowmanxxxxxxxxxxx = ((float)snowmanxxxxxxxxxx.b(snowmanxxxxxxxx) + 0.5F) / 1.5F;
               if (snowmanxxxxxxxxxxx < 0.0F) {
                  snowmanxxxxxxxxxxx = 0.0F;
               }

               this.bb *= 0.8F;
               float snowmanxxxxxxxxxxxx = ns.a(this.v * this.v + this.x * this.x) * 1.0F + 1.0F;
               double snowmanxxxxxxxxxxxxx = Math.sqrt(this.v * this.v + this.x * this.x) * 1.0 + 1.0;
               if (snowmanxxxxxxxxxxxxx > 40.0) {
                  snowmanxxxxxxxxxxxxx = 40.0;
               }

               this.bb = (float)(this.bb + snowmanxxxxxxx * (0.7F / snowmanxxxxxxxxxxxxx / snowmanxxxxxxxxxxxx));
               this.y = this.y + this.bb * 0.1F;
               float snowmanxxxxxxxxxxxxxx = (float)(2.0 / (snowmanxxxxxxxxxxxxx + 1.0));
               float snowmanxxxxxxxxxxxxxxx = 0.06F;
               this.a(0.0F, -1.0F, snowmanxxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx + (1.0F - snowmanxxxxxxxxxxxxxx)));
               if (this.bx) {
                  this.d(this.v * 0.8F, this.w * 0.8F, this.x * 0.8F);
               } else {
                  this.d(this.v, this.w, this.x);
               }

               aui snowmanxxxxxxxxxxxxxxxx = new aui(this.v, this.w, this.x).a();
               float snowmanxxxxxxxxxxxxxxxxx = ((float)snowmanxxxxxxxxxxxxxxxx.b(snowmanxxxxxxxxxx) + 1.0F) / 2.0F;
               snowmanxxxxxxxxxxxxxxxxx = 0.8F + 0.15F * snowmanxxxxxxxxxxxxxxxxx;
               this.v *= snowmanxxxxxxxxxxxxxxxxx;
               this.x *= snowmanxxxxxxxxxxxxxxxxx;
               this.w *= 0.91F;
            }

            this.aI = this.y;
            this.bn.J = this.bn.K = 3.0F;
            this.bp.J = this.bp.K = 2.0F;
            this.bq.J = this.bq.K = 2.0F;
            this.br.J = this.br.K = 2.0F;
            this.bo.K = 3.0F;
            this.bo.J = 5.0F;
            this.bs.K = 2.0F;
            this.bs.J = 4.0F;
            this.bt.K = 3.0F;
            this.bt.J = 4.0F;
            float snowmanxxxxxxxxxxxxxx = (float)(this.b(5, 1.0F)[1] - this.b(10, 1.0F)[1]) * 10.0F / 180.0F * (float) Math.PI;
            float snowmanxxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxxxx);
            float snowmanxxxxxxxxxxxxxxxx = -ns.a(snowmanxxxxxxxxxxxxxx);
            float snowmanxxxxxxxxxxxxxxxxx = this.y * (float) Math.PI / 180.0F;
            float snowmanxxxxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxxxxx);
            float snowmanxxxxxxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxxxxxxx);
            this.bo.t_();
            this.bo.b(this.s + snowmanxxxxxxxxxxxxxxxxxx * 0.5F, this.t, this.u - snowmanxxxxxxxxxxxxxxxxxxx * 0.5F, 0.0F, 0.0F);
            this.bs.t_();
            this.bs.b(this.s + snowmanxxxxxxxxxxxxxxxxxxx * 4.5F, this.t + 2.0, this.u + snowmanxxxxxxxxxxxxxxxxxx * 4.5F, 0.0F, 0.0F);
            this.bt.t_();
            this.bt.b(this.s - snowmanxxxxxxxxxxxxxxxxxxx * 4.5F, this.t + 2.0, this.u - snowmanxxxxxxxxxxxxxxxxxx * 4.5F, 0.0F, 0.0F);
            if (!this.o.D && this.au == 0) {
               this.a(this.o.b(this, this.bs.aR().b(4.0, 2.0, 4.0).c(0.0, -2.0, 0.0)));
               this.a(this.o.b(this, this.bt.aR().b(4.0, 2.0, 4.0).c(0.0, -2.0, 0.0)));
               this.b(this.o.b(this, this.bn.aR().b(1.0, 1.0, 1.0)));
            }

            double[] snowmanxxxxxxxxxxxxxxxxxxxx = this.b(5, 1.0F);
            double[] snowmanxxxxxxxxxxxxxxxxxxxxx = this.b(0, 1.0F);
            float snowmanxxxxxxxxxxxxxxxxxxxxxx = ns.a(this.y * (float) Math.PI / 180.0F - this.bb * 0.01F);
            float snowmanxxxxxxxxxxxxxxxxxxxxxxx = ns.b(this.y * (float) Math.PI / 180.0F - this.bb * 0.01F);
            this.bn.t_();
            this.bn
               .b(
                  this.s + snowmanxxxxxxxxxxxxxxxxxxxxxx * 5.5F * snowmanxxxxxxxxxxxxxxx,
                  this.t + (snowmanxxxxxxxxxxxxxxxxxxxxx[1] - snowmanxxxxxxxxxxxxxxxxxxxx[1]) * 1.0 + snowmanxxxxxxxxxxxxxxxx * 5.5F,
                  this.u - snowmanxxxxxxxxxxxxxxxxxxxxxxx * 5.5F * snowmanxxxxxxxxxxxxxxx,
                  0.0F,
                  0.0F
               );

            for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxx < 3; snowmanxxxxxxxxxxxxxxxxxxxxxxxx++) {
               ue snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = null;
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx == 0) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = this.bp;
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx == 1) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = this.bq;
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx == 2) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = this.br;
               }

               double[] snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = this.b(12 + snowmanxxxxxxxxxxxxxxxxxxxxxxxx * 2, 1.0F);
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.y * (float) Math.PI / 180.0F
                  + this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx[0] - snowmanxxxxxxxxxxxxxxxxxxxx[0]) * (float) Math.PI / 180.0F * 1.0F;
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1.5F;
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxxx + 1) * 2.0F;
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx.t_();
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx.b(
                  this.s
                     - (snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        * snowmanxxxxxxxxxxxxxxx,
                  this.t
                     + (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx[1] - snowmanxxxxxxxxxxxxxxxxxxxx[1]) * 1.0
                     - (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * snowmanxxxxxxxxxxxxxxxx
                     + 1.5,
                  this.u
                     + (snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                        * snowmanxxxxxxxxxxxxxxx,
                  0.0F,
                  0.0F
               );
            }

            if (!this.o.D) {
               this.bx = this.b(this.bn.aR()) | this.b(this.bo.aR());
            }
         }
      }
   }

   private void n() {
      if (this.bz != null) {
         if (this.bz.I) {
            if (!this.o.D) {
               this.a(this.bn, ow.a(null), 10.0F);
            }

            this.bz = null;
         } else if (this.W % 10 == 0 && this.bn() < this.bu()) {
            this.i(this.bn() + 1.0F);
         }
      }

      if (this.V.nextInt(10) == 0) {
         float snowman = 32.0F;
         List<uf> snowmanx = this.o.a(uf.class, this.aR().b(snowman, snowman, snowman));
         uf snowmanxx = null;
         double snowmanxxx = Double.MAX_VALUE;

         for (uf snowmanxxxx : snowmanx) {
            double snowmanxxxxx = snowmanxxxx.h(this);
            if (snowmanxxxxx < snowmanxxx) {
               snowmanxxx = snowmanxxxxx;
               snowmanxx = snowmanxxxx;
            }
         }

         this.bz = snowmanxx;
      }
   }

   private void a(List<pk> var1) {
      double snowman = (this.bo.aR().a + this.bo.aR().d) / 2.0;
      double snowmanx = (this.bo.aR().c + this.bo.aR().f) / 2.0;

      for (pk snowmanxx : snowman) {
         if (snowmanxx instanceof pr) {
            double snowmanxxx = snowmanxx.s - snowman;
            double snowmanxxxx = snowmanxx.u - snowmanx;
            double snowmanxxxxx = snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx;
            snowmanxx.g(snowmanxxx / snowmanxxxxx * 4.0, 0.2F, snowmanxxxx / snowmanxxxxx * 4.0);
         }
      }
   }

   private void b(List<pk> var1) {
      for (int snowman = 0; snowman < snowman.size(); snowman++) {
         pk snowmanx = snowman.get(snowman);
         if (snowmanx instanceof pr) {
            snowmanx.a(ow.a((pr)this), 10.0F);
            this.a(this, snowmanx);
         }
      }
   }

   private void cf() {
      this.bw = false;
      List<wn> snowman = Lists.newArrayList(this.o.j);
      Iterator<wn> snowmanx = snowman.iterator();

      while (snowmanx.hasNext()) {
         if (snowmanx.next().v()) {
            snowmanx.remove();
         }
      }

      if (this.V.nextInt(2) == 0 && !snowman.isEmpty()) {
         this.bA = snowman.get(this.V.nextInt(snowman.size()));
      } else {
         boolean snowmanxx;
         do {
            this.a = 0.0;
            this.b = 70.0F + this.V.nextFloat() * 50.0F;
            this.c = 0.0;
            this.a = this.a + (this.V.nextFloat() * 120.0F - 60.0F);
            this.c = this.c + (this.V.nextFloat() * 120.0F - 60.0F);
            double snowmanxxx = this.s - this.a;
            double snowmanxxxx = this.t - this.b;
            double snowmanxxxxx = this.u - this.c;
            snowmanxx = snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx + snowmanxxxxx * snowmanxxxxx > 100.0;
         } while (!snowmanxx);

         this.bA = null;
      }
   }

   private float b(double var1) {
      return (float)ns.g(snowman);
   }

   private boolean b(aug var1) {
      int snowman = ns.c(snowman.a);
      int snowmanx = ns.c(snowman.b);
      int snowmanxx = ns.c(snowman.c);
      int snowmanxxx = ns.c(snowman.d);
      int snowmanxxxx = ns.c(snowman.e);
      int snowmanxxxxx = ns.c(snowman.f);
      boolean snowmanxxxxxx = false;
      boolean snowmanxxxxxxx = false;

      for (int snowmanxxxxxxxx = snowman; snowmanxxxxxxxx <= snowmanxxx; snowmanxxxxxxxx++) {
         for (int snowmanxxxxxxxxx = snowmanx; snowmanxxxxxxxxx <= snowmanxxxx; snowmanxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxx = snowmanxx; snowmanxxxxxxxxxx <= snowmanxxxxx; snowmanxxxxxxxxxx++) {
               cj snowmanxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx);
               afh snowmanxxxxxxxxxxxx = this.o.p(snowmanxxxxxxxxxxx).c();
               if (snowmanxxxxxxxxxxxx.t() != arm.a) {
                  if (snowmanxxxxxxxxxxxx != afi.cv
                     && snowmanxxxxxxxxxxxx != afi.Z
                     && snowmanxxxxxxxxxxxx != afi.bH
                     && snowmanxxxxxxxxxxxx != afi.h
                     && snowmanxxxxxxxxxxxx != afi.bX
                     && this.o.Q().b("mobGriefing")) {
                     snowmanxxxxxxx = this.o.g(snowmanxxxxxxxxxxx) || snowmanxxxxxxx;
                  } else {
                     snowmanxxxxxx = true;
                  }
               }
            }
         }
      }

      if (snowmanxxxxxxx) {
         double snowmanxxxxxxxx = snowman.a + (snowman.d - snowman.a) * this.V.nextFloat();
         double snowmanxxxxxxxxx = snowman.b + (snowman.e - snowman.b) * this.V.nextFloat();
         double snowmanxxxxxxxxxxx = snowman.c + (snowman.f - snowman.c) * this.V.nextFloat();
         this.o.a(cy.b, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxxx, 0.0, 0.0, 0.0);
      }

      return snowmanxxxxxx;
   }

   @Override
   public boolean a(ue var1, ow var2, float var3) {
      if (snowman != this.bn) {
         snowman = snowman / 4.0F + 1.0F;
      }

      float snowman = this.y * (float) Math.PI / 180.0F;
      float snowmanx = ns.a(snowman);
      float snowmanxx = ns.b(snowman);
      this.a = this.s + snowmanx * 5.0F + (this.V.nextFloat() - 0.5F) * 2.0F;
      this.b = this.t + this.V.nextFloat() * 3.0F + 1.0;
      this.c = this.u - snowmanxx * 5.0F + (this.V.nextFloat() - 0.5F) * 2.0F;
      this.bA = null;
      if (snowman.j() instanceof wn || snowman.c()) {
         this.e(snowman, snowman);
      }

      return true;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (snowman instanceof ox && ((ox)snowman).w()) {
         this.e(snowman, snowman);
      }

      return false;
   }

   protected boolean e(ow var1, float var2) {
      return super.a(snowman, snowman);
   }

   @Override
   public void G() {
      this.J();
   }

   @Override
   protected void aZ() {
      this.by++;
      if (this.by >= 180 && this.by <= 200) {
         float snowman = (this.V.nextFloat() - 0.5F) * 8.0F;
         float snowmanx = (this.V.nextFloat() - 0.5F) * 4.0F;
         float snowmanxx = (this.V.nextFloat() - 0.5F) * 8.0F;
         this.o.a(cy.c, this.s + snowman, this.t + 2.0 + snowmanx, this.u + snowmanxx, 0.0, 0.0, 0.0);
      }

      boolean snowman = this.o.Q().b("doMobLoot");
      if (!this.o.D) {
         if (this.by > 150 && this.by % 5 == 0 && snowman) {
            int snowmanx = 1000;

            while (snowmanx > 0) {
               int snowmanxx = pp.a(snowmanx);
               snowmanx -= snowmanxx;
               this.o.d(new pp(this.o, this.s, this.t, this.u, snowmanxx));
            }
         }

         if (this.by == 1) {
            this.o.a(1018, new cj(this), 0);
         }
      }

      this.d(0.0, 0.1F, 0.0);
      this.aI = this.y += 20.0F;
      if (this.by == 200 && !this.o.D) {
         if (snowman) {
            int snowmanx = 2000;

            while (snowmanx > 0) {
               int snowmanxx = pp.a(snowmanx);
               snowmanx -= snowmanxx;
               this.o.d(new pp(this.o, this.s, this.t, this.u, snowmanxx));
            }
         }

         this.a(new cj(this.s, 64.0, this.u));
         this.J();
      }
   }

   private void a(cj var1) {
      int snowman = 4;
      double snowmanx = 12.25;
      double snowmanxx = 6.25;

      for (int snowmanxxx = -1; snowmanxxx <= 32; snowmanxxx++) {
         for (int snowmanxxxx = -4; snowmanxxxx <= 4; snowmanxxxx++) {
            for (int snowmanxxxxx = -4; snowmanxxxxx <= 4; snowmanxxxxx++) {
               double snowmanxxxxxx = snowmanxxxx * snowmanxxxx + snowmanxxxxx * snowmanxxxxx;
               if (!(snowmanxxxxxx > 12.25)) {
                  cj snowmanxxxxxxx = snowman.a(snowmanxxxx, snowmanxxx, snowmanxxxxx);
                  if (snowmanxxx < 0) {
                     if (snowmanxxxxxx <= 6.25) {
                        this.o.a(snowmanxxxxxxx, afi.h.Q());
                     }
                  } else if (snowmanxxx > 0) {
                     this.o.a(snowmanxxxxxxx, afi.a.Q());
                  } else if (snowmanxxxxxx > 6.25) {
                     this.o.a(snowmanxxxxxxx, afi.h.Q());
                  } else {
                     this.o.a(snowmanxxxxxxx, afi.bF.Q());
                  }
               }
            }
         }
      }

      this.o.a(snowman, afi.h.Q());
      this.o.a(snowman.a(), afi.h.Q());
      cj snowmanxxx = snowman.b(2);
      this.o.a(snowmanxxx, afi.h.Q());
      this.o.a(snowmanxxx.e(), afi.aa.Q().a(akf.a, cq.f));
      this.o.a(snowmanxxx.f(), afi.aa.Q().a(akf.a, cq.e));
      this.o.a(snowmanxxx.c(), afi.aa.Q().a(akf.a, cq.d));
      this.o.a(snowmanxxx.d(), afi.aa.Q().a(akf.a, cq.c));
      this.o.a(snowman.b(3), afi.h.Q());
      this.o.a(snowman.b(4), afi.bI.Q());
   }

   @Override
   protected void D() {
   }

   @Override
   public pk[] aB() {
      return this.bm;
   }

   @Override
   public boolean ad() {
      return false;
   }

   @Override
   public adm a() {
      return this.o;
   }

   @Override
   protected String z() {
      return "mob.enderdragon.growl";
   }

   @Override
   protected String bo() {
      return "mob.enderdragon.hit";
   }

   @Override
   protected float bB() {
      return 5.0F;
   }
}
