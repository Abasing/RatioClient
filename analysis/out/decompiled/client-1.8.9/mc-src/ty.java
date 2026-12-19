import com.google.common.base.Predicate;

public class ty extends tq {
   private int b;
   tf a;
   private int c;
   private int bm;

   public ty(adm var1) {
      super(☃);
      this.a(1.4F, 2.9F);
      ((sv)this.s()).a(true);
      this.i.a(1, new rl(this, 1.0, true));
      this.i.a(2, new rq(this, 0.9, 32.0F));
      this.i.a(3, new rn(this, 0.6, true));
      this.i.a(4, new rp(this, 1.0));
      this.i.a(5, new rt(this));
      this.i.a(6, new rz(this, 0.6));
      this.i.a(7, new ri(this, wn.class, 6.0F));
      this.i.a(8, new ry(this));
      this.bi.a(1, new sl(this));
      this.bi.a(2, new sm(this, false));
      this.bi.a(3, new ty.a<>(this, ps.class, 10, false, true, vq.e));
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Byte.valueOf((byte)0));
   }

   @Override
   protected void E() {
      if (--this.b <= 0) {
         this.b = 70 + this.V.nextInt(50);
         this.a = this.o.ae().a(new cj(this), 32);
         if (this.a == null) {
            this.cj();
         } else {
            cj ☃ = this.a.a();
            this.a(☃, (int)(this.a.b() * 0.6F));
         }
      }

      super.E();
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(100.0);
      this.a(vy.d).a(0.25);
   }

   @Override
   protected int j(int var1) {
      return ☃;
   }

   @Override
   protected void s(pk var1) {
      if (☃ instanceof vq && !(☃ instanceof vn) && this.bc().nextInt(20) == 0) {
         this.d((pr)☃);
      }

      super.s(☃);
   }

   @Override
   public void m() {
      super.m();
      if (this.c > 0) {
         this.c--;
      }

      if (this.bm > 0) {
         this.bm--;
      }

      if (this.v * this.v + this.x * this.x > 2.5000003E-7F && this.V.nextInt(5) == 0) {
         int ☃ = ns.c(this.s);
         int ☃x = ns.c(this.t - 0.2F);
         int ☃xx = ns.c(this.u);
         alz ☃xxx = this.o.p(new cj(☃, ☃x, ☃xx));
         afh ☃xxxx = ☃xxx.c();
         if (☃xxxx.t() != arm.a) {
            this.o
               .a(
                  cy.L,
                  this.s + (this.V.nextFloat() - 0.5) * this.J,
                  this.aR().b + 0.1,
                  this.u + (this.V.nextFloat() - 0.5) * this.J,
                  4.0 * (this.V.nextFloat() - 0.5),
                  0.5,
                  (this.V.nextFloat() - 0.5) * 4.0,
                  afh.f(☃xxx)
               );
         }
      }
   }

   @Override
   public boolean a(Class<? extends pr> var1) {
      if (this.cn() && wn.class.isAssignableFrom(☃)) {
         return false;
      } else {
         return ☃ == vn.class ? false : super.a(☃);
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("PlayerCreated", this.cn());
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.l(☃.n("PlayerCreated"));
   }

   @Override
   public boolean r(pk var1) {
      this.c = 10;
      this.o.a(this, (byte)4);
      boolean ☃ = ☃.a(ow.a((pr)this), (float)(7 + this.V.nextInt(15)));
      if (☃) {
         ☃.w += 0.4F;
         this.a(this, ☃);
      }

      this.a("mob.irongolem.throw", 1.0F, 1.0F);
      return ☃;
   }

   @Override
   public void a(byte var1) {
      if (☃ == 4) {
         this.c = 10;
         this.a("mob.irongolem.throw", 1.0F, 1.0F);
      } else if (☃ == 11) {
         this.bm = 400;
      } else {
         super.a(☃);
      }
   }

   public tf n() {
      return this.a;
   }

   public int cl() {
      return this.c;
   }

   public void a(boolean var1) {
      this.bm = ☃ ? 400 : 0;
      this.o.a(this, (byte)11);
   }

   @Override
   protected String bo() {
      return "mob.irongolem.hit";
   }

   @Override
   protected String bp() {
      return "mob.irongolem.death";
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.irongolem.walk", 1.0F, 1.0F);
   }

   @Override
   protected void b(boolean var1, int var2) {
      int ☃ = this.V.nextInt(3);

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         this.a(zw.a(afi.O), 1, agw.a.b.b());
      }

      int ☃x = 3 + this.V.nextInt(3);

      for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
         this.a(zy.j, 1);
      }
   }

   public int cm() {
      return this.bm;
   }

   public boolean cn() {
      return (this.ac.a(16) & 1) != 0;
   }

   public void l(boolean var1) {
      byte ☃ = this.ac.a(16);
      if (☃) {
         this.ac.b(16, (byte)(☃ | 1));
      } else {
         this.ac.b(16, (byte)(☃ & -2));
      }
   }

   @Override
   public void a(ow var1) {
      if (!this.cn() && this.aN != null && this.a != null) {
         this.a.a(this.aN.e_(), -5);
      }

      super.a(☃);
   }

   static class a<T extends pr> extends sp<T> {
      public a(final py var1, Class<T> var2, int var3, boolean var4, boolean var5, final Predicate<? super T> var6) {
         super(☃, ☃, ☃, ☃, ☃, ☃);
         this.c = new Predicate<T>() {
            public boolean a(T var1x) {
               if (☃ != null && !☃.apply(☃)) {
                  return false;
               } else if (☃ instanceof vn) {
                  return false;
               } else {
                  if (☃ instanceof wn) {
                     double ☃ = a.this.f();
                     if (☃.av()) {
                        ☃ *= 0.8F;
                     }

                     if (☃.ax()) {
                        float ☃x = ((wn)☃).bY();
                        if (☃x < 0.1F) {
                           ☃x = 0.1F;
                        }

                        ☃ *= 0.7F * ☃x;
                     }

                     if (☃.g(☃) > ☃) {
                        return false;
                     }
                  }

                  return a.this.a(☃, false);
               }
            }
         };
      }
   }
}
