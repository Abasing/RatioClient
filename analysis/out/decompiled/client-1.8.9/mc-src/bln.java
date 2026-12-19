public class bln extends bjl<bet> {
   private boolean a;

   public bln(biu var1) {
      this(☃, false);
   }

   public bln(biu var1, boolean var2) {
      super(☃, new bbr(0.0F, ☃), 0.5F);
      this.a = ☃;
      this.a(new bkx(this));
      this.a(new bky(this));
      this.a(new bko(this));
      this.a(new bkt(this));
      this.a(new bkp(this));
      this.a(new bks(this.g().e));
   }

   public bbr g() {
      return (bbr)super.b();
   }

   public void a(bet var1, double var2, double var4, double var6, float var8, float var9) {
      if (!☃.cc() || this.b.c == ☃) {
         double ☃ = ☃;
         if (☃.av() && !(☃ instanceof bew)) {
            ☃ = ☃ - 0.125;
         }

         this.d(☃);
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   private void d(bet var1) {
      bbr ☃ = this.g();
      if (☃.v()) {
         ☃.a(false);
         ☃.e.j = true;
         ☃.f.j = true;
      } else {
         zx ☃x = ☃.bi.h();
         ☃.a(true);
         ☃.f.j = ☃.a(wo.g);
         ☃.v.j = ☃.a(wo.b);
         ☃.c.j = ☃.a(wo.e);
         ☃.d.j = ☃.a(wo.f);
         ☃.a.j = ☃.a(wo.c);
         ☃.b.j = ☃.a(wo.d);
         ☃.l = 0;
         ☃.o = false;
         ☃.n = ☃.av();
         if (☃x == null) {
            ☃.m = 0;
         } else {
            ☃.m = 1;
            if (☃.bR() > 0) {
               aba ☃xx = ☃x.m();
               if (☃xx == aba.d) {
                  ☃.m = 3;
               } else if (☃xx == aba.e) {
                  ☃.o = true;
               }
            }
         }
      }
   }

   protected jy a(bet var1) {
      return ☃.i();
   }

   @Override
   public void C_() {
      bfl.b(0.0F, 0.1875F, 0.0F);
   }

   protected void a(bet var1, float var2) {
      float ☃ = 0.9375F;
      bfl.a(☃, ☃, ☃);
   }

   protected void a(bet var1, double var2, double var4, double var6, String var8, float var9, double var10) {
      if (☃ < 100.0) {
         auo ☃ = ☃.cp();
         auk ☃x = ☃.a(2);
         if (☃x != null) {
            aum ☃xx = ☃.c(☃.e_(), ☃x);
            this.a(☃, ☃xx.c() + " " + ☃x.d(), ☃, ☃, ☃, 64);
            ☃ += this.c().a * 1.15F * ☃;
         }
      }

      super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   public void b(bet var1) {
      float ☃ = 1.0F;
      bfl.c(☃, ☃, ☃);
      bbr ☃x = this.g();
      this.d(☃);
      ☃x.p = 0.0F;
      ☃x.n = false;
      ☃x.a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, ☃);
      ☃x.a();
   }

   public void c(bet var1) {
      float ☃ = 1.0F;
      bfl.c(☃, ☃, ☃);
      bbr ☃x = this.g();
      this.d(☃);
      ☃x.n = false;
      ☃x.p = 0.0F;
      ☃x.a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, ☃);
      ☃x.b();
   }

   protected void a(bet var1, double var2, double var4, double var6) {
      if (☃.ai() && ☃.bJ()) {
         super.a(☃, ☃ + ☃.by, ☃ + ☃.bZ, ☃ + ☃.bz);
      } else {
         super.a(☃, ☃, ☃, ☃);
      }
   }

   protected void a(bet var1, float var2, float var3, float var4) {
      if (☃.ai() && ☃.bJ()) {
         bfl.b(☃.ce(), 0.0F, 1.0F, 0.0F);
         bfl.b(this.b(☃), 0.0F, 0.0F, 1.0F);
         bfl.b(270.0F, 0.0F, 1.0F, 0.0F);
      } else {
         super.a(☃, ☃, ☃, ☃);
      }
   }
}
