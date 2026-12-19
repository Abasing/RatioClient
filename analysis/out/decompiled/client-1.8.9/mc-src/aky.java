public class aky extends alk implements km, og {
   private zx[] m = new zx[27];
   public boolean a;
   public aky f;
   public aky g;
   public aky h;
   public aky i;
   public float j;
   public float k;
   public int l;
   private int n;
   private int o;
   private String p;

   public aky() {
      this.o = -1;
   }

   public aky(int var1) {
      this.o = ☃;
   }

   @Override
   public int o_() {
      return 27;
   }

   @Override
   public zx a(int var1) {
      return this.m[☃];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.m[☃] != null) {
         if (this.m[☃].b <= ☃) {
            zx ☃ = this.m[☃];
            this.m[☃] = null;
            this.p_();
            return ☃;
         } else {
            zx ☃ = this.m[☃].a(☃);
            if (this.m[☃].b == 0) {
               this.m[☃] = null;
            }

            this.p_();
            return ☃;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.m[☃] != null) {
         zx ☃ = this.m[☃];
         this.m[☃] = null;
         return ☃;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.m[☃] = ☃;
      if (☃ != null && ☃.b > this.q_()) {
         ☃.b = this.q_();
      }

      this.p_();
   }

   @Override
   public String e_() {
      return this.l_() ? this.p : "container.chest";
   }

   @Override
   public boolean l_() {
      return this.p != null && this.p.length() > 0;
   }

   public void a(String var1) {
      this.p = ☃;
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      du ☃ = ☃.c("Items", 10);
      this.m = new zx[this.o_()];
      if (☃.b("CustomName", 8)) {
         this.p = ☃.j("CustomName");
      }

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         dn ☃xx = ☃.b(☃x);
         int ☃xxx = ☃xx.d("Slot") & 255;
         if (☃xxx >= 0 && ☃xxx < this.m.length) {
            this.m[☃xxx] = zx.a(☃xx);
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.m.length; ☃x++) {
         if (this.m[☃x] != null) {
            dn ☃xx = new dn();
            ☃xx.a("Slot", (byte)☃x);
            this.m[☃x].b(☃xx);
            ☃.a(☃xx);
         }
      }

      ☃.a("Items", ☃);
      if (this.l_()) {
         ☃.a("CustomName", this.p);
      }
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public boolean a(wn var1) {
      return this.b.s(this.c) != this ? false : !(☃.e(this.c.n() + 0.5, this.c.o() + 0.5, this.c.p() + 0.5) > 64.0);
   }

   @Override
   public void E() {
      super.E();
      this.a = false;
   }

   private void a(aky var1, cq var2) {
      if (☃.x()) {
         this.a = false;
      } else if (this.a) {
         switch (☃) {
            case c:
               if (this.f != ☃) {
                  this.a = false;
               }
               break;
            case d:
               if (this.i != ☃) {
                  this.a = false;
               }
               break;
            case f:
               if (this.g != ☃) {
                  this.a = false;
               }
               break;
            case e:
               if (this.h != ☃) {
                  this.a = false;
               }
         }
      }
   }

   public void m() {
      if (!this.a) {
         this.a = true;
         this.h = this.a(cq.e);
         this.g = this.a(cq.f);
         this.f = this.a(cq.c);
         this.i = this.a(cq.d);
      }
   }

   protected aky a(cq var1) {
      cj ☃ = this.c.a(☃);
      if (this.b(☃)) {
         akw ☃x = this.b.s(☃);
         if (☃x instanceof aky) {
            aky ☃xx = (aky)☃x;
            ☃xx.a(this, ☃.d());
            return ☃xx;
         }
      }

      return null;
   }

   private boolean b(cj var1) {
      if (this.b == null) {
         return false;
      } else {
         afh ☃ = this.b.p(☃).c();
         return ☃ instanceof afs && ((afs)☃).b == this.n();
      }
   }

   @Override
   public void c() {
      this.m();
      int ☃ = this.c.n();
      int ☃x = this.c.o();
      int ☃xx = this.c.p();
      this.n++;
      if (!this.b.D && this.l != 0 && (this.n + ☃ + ☃x + ☃xx) % 200 == 0) {
         this.l = 0;
         float ☃xxx = 5.0F;

         for (wn ☃xxxx : this.b.a(wn.class, new aug(☃ - ☃xxx, ☃x - ☃xxx, ☃xx - ☃xxx, ☃ + 1 + ☃xxx, ☃x + 1 + ☃xxx, ☃xx + 1 + ☃xxx))) {
            if (☃xxxx.bk instanceof xo) {
               og ☃xxxxx = ((xo)☃xxxx.bk).e();
               if (☃xxxxx == this || ☃xxxxx instanceof of && ((of)☃xxxxx).a(this)) {
                  this.l++;
               }
            }
         }
      }

      this.k = this.j;
      float ☃xxx = 0.1F;
      if (this.l > 0 && this.j == 0.0F && this.f == null && this.h == null) {
         double ☃xxxxx = ☃ + 0.5;
         double ☃xxxxxx = ☃xx + 0.5;
         if (this.i != null) {
            ☃xxxxxx += 0.5;
         }

         if (this.g != null) {
            ☃xxxxx += 0.5;
         }

         this.b.a(☃xxxxx, ☃x + 0.5, ☃xxxxxx, "random.chestopen", 0.5F, this.b.s.nextFloat() * 0.1F + 0.9F);
      }

      if (this.l == 0 && this.j > 0.0F || this.l > 0 && this.j < 1.0F) {
         float ☃xxxxxxx = this.j;
         if (this.l > 0) {
            this.j += ☃xxx;
         } else {
            this.j -= ☃xxx;
         }

         if (this.j > 1.0F) {
            this.j = 1.0F;
         }

         float ☃xxxxxxxx = 0.5F;
         if (this.j < ☃xxxxxxxx && ☃xxxxxxx >= ☃xxxxxxxx && this.f == null && this.h == null) {
            double ☃xxxxxxxxx = ☃ + 0.5;
            double ☃xxxxxxxxxx = ☃xx + 0.5;
            if (this.i != null) {
               ☃xxxxxxxxxx += 0.5;
            }

            if (this.g != null) {
               ☃xxxxxxxxx += 0.5;
            }

            this.b.a(☃xxxxxxxxx, ☃x + 0.5, ☃xxxxxxxxxx, "random.chestclosed", 0.5F, this.b.s.nextFloat() * 0.1F + 0.9F);
         }

         if (this.j < 0.0F) {
            this.j = 0.0F;
         }
      }
   }

   @Override
   public boolean c(int var1, int var2) {
      if (☃ == 1) {
         this.l = ☃;
         return true;
      } else {
         return super.c(☃, ☃);
      }
   }

   @Override
   public void b(wn var1) {
      if (!☃.v()) {
         if (this.l < 0) {
            this.l = 0;
         }

         this.l++;
         this.b.c(this.c, this.w(), 1, this.l);
         this.b.c(this.c, this.w());
         this.b.c(this.c.b(), this.w());
      }
   }

   @Override
   public void c(wn var1) {
      if (!☃.v() && this.w() instanceof afs) {
         this.l--;
         this.b.c(this.c, this.w(), 1, this.l);
         this.b.c(this.c, this.w());
         this.b.c(this.c.b(), this.w());
      }
   }

   @Override
   public boolean b(int var1, zx var2) {
      return true;
   }

   @Override
   public void y() {
      super.y();
      this.E();
      this.m();
   }

   public int n() {
      if (this.o == -1) {
         if (this.b == null || !(this.w() instanceof afs)) {
            return 0;
         }

         this.o = ((afs)this.w()).b;
      }

      return this.o;
   }

   @Override
   public String k() {
      return "minecraft:chest";
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xo(☃, this, ☃);
   }

   @Override
   public int a_(int var1) {
      return 0;
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void l() {
      for (int ☃ = 0; ☃ < this.m.length; ☃++) {
         this.m[☃] = null;
      }
   }
}
