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
      this.o = snowman;
   }

   @Override
   public int o_() {
      return 27;
   }

   @Override
   public zx a(int var1) {
      return this.m[snowman];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.m[snowman] != null) {
         if (this.m[snowman].b <= snowman) {
            zx snowman = this.m[snowman];
            this.m[snowman] = null;
            this.p_();
            return snowman;
         } else {
            zx snowman = this.m[snowman].a(snowman);
            if (this.m[snowman].b == 0) {
               this.m[snowman] = null;
            }

            this.p_();
            return snowman;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.m[snowman] != null) {
         zx snowman = this.m[snowman];
         this.m[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.m[snowman] = snowman;
      if (snowman != null && snowman.b > this.q_()) {
         snowman.b = this.q_();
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
      this.p = snowman;
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      du snowman = snowman.c("Items", 10);
      this.m = new zx[this.o_()];
      if (snowman.b("CustomName", 8)) {
         this.p = snowman.j("CustomName");
      }

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         dn snowmanxx = snowman.b(snowmanx);
         int snowmanxxx = snowmanxx.d("Slot") & 255;
         if (snowmanxxx >= 0 && snowmanxxx < this.m.length) {
            this.m[snowmanxxx] = zx.a(snowmanxx);
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.m.length; snowmanx++) {
         if (this.m[snowmanx] != null) {
            dn snowmanxx = new dn();
            snowmanxx.a("Slot", (byte)snowmanx);
            this.m[snowmanx].b(snowmanxx);
            snowman.a(snowmanxx);
         }
      }

      snowman.a("Items", snowman);
      if (this.l_()) {
         snowman.a("CustomName", this.p);
      }
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public boolean a(wn var1) {
      return this.b.s(this.c) != this ? false : !(snowman.e(this.c.n() + 0.5, this.c.o() + 0.5, this.c.p() + 0.5) > 64.0);
   }

   @Override
   public void E() {
      super.E();
      this.a = false;
   }

   private void a(aky var1, cq var2) {
      if (snowman.x()) {
         this.a = false;
      } else if (this.a) {
         switch (snowman) {
            case c:
               if (this.f != snowman) {
                  this.a = false;
               }
               break;
            case d:
               if (this.i != snowman) {
                  this.a = false;
               }
               break;
            case f:
               if (this.g != snowman) {
                  this.a = false;
               }
               break;
            case e:
               if (this.h != snowman) {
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
      cj snowman = this.c.a(snowman);
      if (this.b(snowman)) {
         akw snowmanx = this.b.s(snowman);
         if (snowmanx instanceof aky) {
            aky snowmanxx = (aky)snowmanx;
            snowmanxx.a(this, snowman.d());
            return snowmanxx;
         }
      }

      return null;
   }

   private boolean b(cj var1) {
      if (this.b == null) {
         return false;
      } else {
         afh snowman = this.b.p(snowman).c();
         return snowman instanceof afs && ((afs)snowman).b == this.n();
      }
   }

   @Override
   public void c() {
      this.m();
      int snowman = this.c.n();
      int snowmanx = this.c.o();
      int snowmanxx = this.c.p();
      this.n++;
      if (!this.b.D && this.l != 0 && (this.n + snowman + snowmanx + snowmanxx) % 200 == 0) {
         this.l = 0;
         float snowmanxxx = 5.0F;

         for (wn snowmanxxxx : this.b.a(wn.class, new aug(snowman - snowmanxxx, snowmanx - snowmanxxx, snowmanxx - snowmanxxx, snowman + 1 + snowmanxxx, snowmanx + 1 + snowmanxxx, snowmanxx + 1 + snowmanxxx))) {
            if (snowmanxxxx.bk instanceof xo) {
               og snowmanxxxxx = ((xo)snowmanxxxx.bk).e();
               if (snowmanxxxxx == this || snowmanxxxxx instanceof of && ((of)snowmanxxxxx).a(this)) {
                  this.l++;
               }
            }
         }
      }

      this.k = this.j;
      float snowmanxxx = 0.1F;
      if (this.l > 0 && this.j == 0.0F && this.f == null && this.h == null) {
         double snowmanxxxxx = snowman + 0.5;
         double snowmanxxxxxx = snowmanxx + 0.5;
         if (this.i != null) {
            snowmanxxxxxx += 0.5;
         }

         if (this.g != null) {
            snowmanxxxxx += 0.5;
         }

         this.b.a(snowmanxxxxx, snowmanx + 0.5, snowmanxxxxxx, "random.chestopen", 0.5F, this.b.s.nextFloat() * 0.1F + 0.9F);
      }

      if (this.l == 0 && this.j > 0.0F || this.l > 0 && this.j < 1.0F) {
         float snowmanxxxxxxx = this.j;
         if (this.l > 0) {
            this.j += snowmanxxx;
         } else {
            this.j -= snowmanxxx;
         }

         if (this.j > 1.0F) {
            this.j = 1.0F;
         }

         float snowmanxxxxxxxx = 0.5F;
         if (this.j < snowmanxxxxxxxx && snowmanxxxxxxx >= snowmanxxxxxxxx && this.f == null && this.h == null) {
            double snowmanxxxxxxxxx = snowman + 0.5;
            double snowmanxxxxxxxxxx = snowmanxx + 0.5;
            if (this.i != null) {
               snowmanxxxxxxxxxx += 0.5;
            }

            if (this.g != null) {
               snowmanxxxxxxxxx += 0.5;
            }

            this.b.a(snowmanxxxxxxxxx, snowmanx + 0.5, snowmanxxxxxxxxxx, "random.chestclosed", 0.5F, this.b.s.nextFloat() * 0.1F + 0.9F);
         }

         if (this.j < 0.0F) {
            this.j = 0.0F;
         }
      }
   }

   @Override
   public boolean c(int var1, int var2) {
      if (snowman == 1) {
         this.l = snowman;
         return true;
      } else {
         return super.c(snowman, snowman);
      }
   }

   @Override
   public void b(wn var1) {
      if (!snowman.v()) {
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
      if (!snowman.v() && this.w() instanceof afs) {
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
      return new xo(snowman, this, snowman);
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
      for (int snowman = 0; snowman < this.m.length; snowman++) {
         this.m[snowman] = null;
      }
   }
}
