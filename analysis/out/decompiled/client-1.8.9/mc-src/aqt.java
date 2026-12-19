import java.util.List;
import java.util.Random;

public abstract class aqt {
   protected aqe l;
   protected cq m;
   protected int n;

   public aqt() {
   }

   protected aqt(int var1) {
      this.n = ☃;
   }

   public dn b() {
      dn ☃ = new dn();
      ☃.a("id", aqr.a(this));
      ☃.a("BB", this.l.g());
      ☃.a("O", this.m == null ? -1 : this.m.b());
      ☃.a("GD", this.n);
      this.a(☃);
      return ☃;
   }

   protected abstract void a(dn var1);

   public void a(adm var1, dn var2) {
      if (☃.c("BB")) {
         this.l = new aqe(☃.l("BB"));
      }

      int ☃ = ☃.f("O");
      this.m = ☃ == -1 ? null : cq.b(☃);
      this.n = ☃.f("GD");
      this.b(☃);
   }

   protected abstract void b(dn var1);

   public void a(aqt var1, List<aqt> var2, Random var3) {
   }

   public abstract boolean a(adm var1, Random var2, aqe var3);

   public aqe c() {
      return this.l;
   }

   public int d() {
      return this.n;
   }

   public static aqt a(List<aqt> var0, aqe var1) {
      for (aqt ☃ : ☃) {
         if (☃.c() != null && ☃.c().a(☃)) {
            return ☃;
         }
      }

      return null;
   }

   public cj a() {
      return new cj(this.l.f());
   }

   protected boolean a(adm var1, aqe var2) {
      int ☃ = Math.max(this.l.a - 1, ☃.a);
      int ☃x = Math.max(this.l.b - 1, ☃.b);
      int ☃xx = Math.max(this.l.c - 1, ☃.c);
      int ☃xxx = Math.min(this.l.d + 1, ☃.d);
      int ☃xxxx = Math.min(this.l.e + 1, ☃.e);
      int ☃xxxxx = Math.min(this.l.f + 1, ☃.f);
      cj.a ☃xxxxxx = new cj.a();

      for (int ☃xxxxxxx = ☃; ☃xxxxxxx <= ☃xxx; ☃xxxxxxx++) {
         for (int ☃xxxxxxxx = ☃xx; ☃xxxxxxxx <= ☃xxxxx; ☃xxxxxxxx++) {
            if (☃.p(☃xxxxxx.c(☃xxxxxxx, ☃x, ☃xxxxxxxx)).c().t().d()) {
               return true;
            }

            if (☃.p(☃xxxxxx.c(☃xxxxxxx, ☃xxxx, ☃xxxxxxxx)).c().t().d()) {
               return true;
            }
         }
      }

      for (int ☃xxxxxxx = ☃; ☃xxxxxxx <= ☃xxx; ☃xxxxxxx++) {
         for (int ☃xxxxxxxx = ☃x; ☃xxxxxxxx <= ☃xxxx; ☃xxxxxxxx++) {
            if (☃.p(☃xxxxxx.c(☃xxxxxxx, ☃xxxxxxxx, ☃xx)).c().t().d()) {
               return true;
            }

            if (☃.p(☃xxxxxx.c(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxx)).c().t().d()) {
               return true;
            }
         }
      }

      for (int ☃xxxxxxx = ☃xx; ☃xxxxxxx <= ☃xxxxx; ☃xxxxxxx++) {
         for (int ☃xxxxxxxx = ☃x; ☃xxxxxxxx <= ☃xxxx; ☃xxxxxxxx++) {
            if (☃.p(☃xxxxxx.c(☃, ☃xxxxxxxx, ☃xxxxxxx)).c().t().d()) {
               return true;
            }

            if (☃.p(☃xxxxxx.c(☃xxx, ☃xxxxxxxx, ☃xxxxxxx)).c().t().d()) {
               return true;
            }
         }
      }

      return false;
   }

   protected int a(int var1, int var2) {
      if (this.m == null) {
         return ☃;
      } else {
         switch (this.m) {
            case c:
            case d:
               return this.l.a + ☃;
            case e:
               return this.l.d - ☃;
            case f:
               return this.l.a + ☃;
            default:
               return ☃;
         }
      }
   }

   protected int d(int var1) {
      return this.m == null ? ☃ : ☃ + this.l.b;
   }

   protected int b(int var1, int var2) {
      if (this.m == null) {
         return ☃;
      } else {
         switch (this.m) {
            case c:
               return this.l.f - ☃;
            case d:
               return this.l.c + ☃;
            case e:
            case f:
               return this.l.c + ☃;
            default:
               return ☃;
         }
      }
   }

   protected int a(afh var1, int var2) {
      if (☃ == afi.av) {
         if (this.m == cq.e || this.m == cq.f) {
            if (☃ == 1) {
               return 0;
            }

            return 1;
         }
      } else if (☃ instanceof agh) {
         if (this.m == cq.d) {
            if (☃ == 0) {
               return 2;
            }

            if (☃ == 2) {
               return 0;
            }
         } else {
            if (this.m == cq.e) {
               return ☃ + 1 & 3;
            }

            if (this.m == cq.f) {
               return ☃ + 3 & 3;
            }
         }
      } else if (☃ != afi.aw && ☃ != afi.ad && ☃ != afi.bA && ☃ != afi.bv && ☃ != afi.bO) {
         if (☃ == afi.au) {
            if (this.m == cq.d) {
               if (☃ == cq.c.a()) {
                  return cq.d.a();
               }

               if (☃ == cq.d.a()) {
                  return cq.c.a();
               }
            } else if (this.m == cq.e) {
               if (☃ == cq.c.a()) {
                  return cq.e.a();
               }

               if (☃ == cq.d.a()) {
                  return cq.f.a();
               }

               if (☃ == cq.e.a()) {
                  return cq.c.a();
               }

               if (☃ == cq.f.a()) {
                  return cq.d.a();
               }
            } else if (this.m == cq.f) {
               if (☃ == cq.c.a()) {
                  return cq.f.a();
               }

               if (☃ == cq.d.a()) {
                  return cq.e.a();
               }

               if (☃ == cq.e.a()) {
                  return cq.c.a();
               }

               if (☃ == cq.f.a()) {
                  return cq.d.a();
               }
            }
         } else if (☃ == afi.aG) {
            if (this.m == cq.d) {
               if (☃ == 3) {
                  return 4;
               }

               if (☃ == 4) {
                  return 3;
               }
            } else if (this.m == cq.e) {
               if (☃ == 3) {
                  return 1;
               }

               if (☃ == 4) {
                  return 2;
               }

               if (☃ == 2) {
                  return 3;
               }

               if (☃ == 1) {
                  return 4;
               }
            } else if (this.m == cq.f) {
               if (☃ == 3) {
                  return 2;
               }

               if (☃ == 4) {
                  return 1;
               }

               if (☃ == 2) {
                  return 3;
               }

               if (☃ == 1) {
                  return 4;
               }
            }
         } else if (☃ == afi.bR || ☃ instanceof age) {
            cq ☃ = cq.b(☃);
            if (this.m == cq.d) {
               if (☃ == cq.d || ☃ == cq.c) {
                  return ☃.d().b();
               }
            } else if (this.m == cq.e) {
               if (☃ == cq.c) {
                  return cq.e.b();
               }

               if (☃ == cq.d) {
                  return cq.f.b();
               }

               if (☃ == cq.e) {
                  return cq.c.b();
               }

               if (☃ == cq.f) {
                  return cq.d.b();
               }
            } else if (this.m == cq.f) {
               if (☃ == cq.c) {
                  return cq.f.b();
               }

               if (☃ == cq.d) {
                  return cq.e.b();
               }

               if (☃ == cq.e) {
                  return cq.c.b();
               }

               if (☃ == cq.f) {
                  return cq.d.b();
               }
            }
         } else if (☃ == afi.J || ☃ == afi.F || ☃ == afi.ay || ☃ == afi.z) {
            if (this.m == cq.d) {
               if (☃ == cq.c.a() || ☃ == cq.d.a()) {
                  return cq.a(☃).d().a();
               }
            } else if (this.m == cq.e) {
               if (☃ == cq.c.a()) {
                  return cq.e.a();
               }

               if (☃ == cq.d.a()) {
                  return cq.f.a();
               }

               if (☃ == cq.e.a()) {
                  return cq.c.a();
               }

               if (☃ == cq.f.a()) {
                  return cq.d.a();
               }
            } else if (this.m == cq.f) {
               if (☃ == cq.c.a()) {
                  return cq.f.a();
               }

               if (☃ == cq.d.a()) {
                  return cq.e.a();
               }

               if (☃ == cq.e.a()) {
                  return cq.c.a();
               }

               if (☃ == cq.f.a()) {
                  return cq.d.a();
               }
            }
         }
      } else if (this.m == cq.d) {
         if (☃ == 2) {
            return 3;
         }

         if (☃ == 3) {
            return 2;
         }
      } else if (this.m == cq.e) {
         if (☃ == 0) {
            return 2;
         }

         if (☃ == 1) {
            return 3;
         }

         if (☃ == 2) {
            return 0;
         }

         if (☃ == 3) {
            return 1;
         }
      } else if (this.m == cq.f) {
         if (☃ == 0) {
            return 2;
         }

         if (☃ == 1) {
            return 3;
         }

         if (☃ == 2) {
            return 1;
         }

         if (☃ == 3) {
            return 0;
         }
      }

      return ☃;
   }

   protected void a(adm var1, alz var2, int var3, int var4, int var5, aqe var6) {
      cj ☃ = new cj(this.a(☃, ☃), this.d(☃), this.b(☃, ☃));
      if (☃.b(☃)) {
         ☃.a(☃, ☃, 2);
      }
   }

   protected alz a(adm var1, int var2, int var3, int var4, aqe var5) {
      int ☃ = this.a(☃, ☃);
      int ☃x = this.d(☃);
      int ☃xx = this.b(☃, ☃);
      cj ☃xxx = new cj(☃, ☃x, ☃xx);
      return !☃.b(☃xxx) ? afi.a.Q() : ☃.p(☃xxx);
   }

   protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      for (int ☃ = ☃; ☃ <= ☃; ☃++) {
         for (int ☃x = ☃; ☃x <= ☃; ☃x++) {
            for (int ☃xx = ☃; ☃xx <= ☃; ☃xx++) {
               this.a(☃, afi.a.Q(), ☃x, ☃, ☃xx, ☃);
            }
         }
      }
   }

   protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, alz var9, alz var10, boolean var11) {
      for (int ☃ = ☃; ☃ <= ☃; ☃++) {
         for (int ☃x = ☃; ☃x <= ☃; ☃x++) {
            for (int ☃xx = ☃; ☃xx <= ☃; ☃xx++) {
               if (!☃ || this.a(☃, ☃x, ☃, ☃xx, ☃).c().t() != arm.a) {
                  if (☃ != ☃ && ☃ != ☃ && ☃x != ☃ && ☃x != ☃ && ☃xx != ☃ && ☃xx != ☃) {
                     this.a(☃, ☃, ☃x, ☃, ☃xx, ☃);
                  } else {
                     this.a(☃, ☃, ☃x, ☃, ☃xx, ☃);
                  }
               }
            }
         }
      }
   }

   protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, Random var10, aqt.a var11) {
      for (int ☃ = ☃; ☃ <= ☃; ☃++) {
         for (int ☃x = ☃; ☃x <= ☃; ☃x++) {
            for (int ☃xx = ☃; ☃xx <= ☃; ☃xx++) {
               if (!☃ || this.a(☃, ☃x, ☃, ☃xx, ☃).c().t() != arm.a) {
                  ☃.a(☃, ☃x, ☃, ☃xx, ☃ == ☃ || ☃ == ☃ || ☃x == ☃ || ☃x == ☃ || ☃xx == ☃ || ☃xx == ☃);
                  this.a(☃, ☃.a(), ☃x, ☃, ☃xx, ☃);
               }
            }
         }
      }
   }

   protected void a(
      adm var1, aqe var2, Random var3, float var4, int var5, int var6, int var7, int var8, int var9, int var10, alz var11, alz var12, boolean var13
   ) {
      for (int ☃ = ☃; ☃ <= ☃; ☃++) {
         for (int ☃x = ☃; ☃x <= ☃; ☃x++) {
            for (int ☃xx = ☃; ☃xx <= ☃; ☃xx++) {
               if (!(☃.nextFloat() > ☃) && (!☃ || this.a(☃, ☃x, ☃, ☃xx, ☃).c().t() != arm.a)) {
                  if (☃ != ☃ && ☃ != ☃ && ☃x != ☃ && ☃x != ☃ && ☃xx != ☃ && ☃xx != ☃) {
                     this.a(☃, ☃, ☃x, ☃, ☃xx, ☃);
                  } else {
                     this.a(☃, ☃, ☃x, ☃, ☃xx, ☃);
                  }
               }
            }
         }
      }
   }

   protected void a(adm var1, aqe var2, Random var3, float var4, int var5, int var6, int var7, alz var8) {
      if (☃.nextFloat() < ☃) {
         this.a(☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, alz var9, boolean var10) {
      float ☃ = ☃ - ☃ + 1;
      float ☃x = ☃ - ☃ + 1;
      float ☃xx = ☃ - ☃ + 1;
      float ☃xxx = ☃ + ☃ / 2.0F;
      float ☃xxxx = ☃ + ☃xx / 2.0F;

      for (int ☃xxxxx = ☃; ☃xxxxx <= ☃; ☃xxxxx++) {
         float ☃xxxxxx = (☃xxxxx - ☃) / ☃x;

         for (int ☃xxxxxxx = ☃; ☃xxxxxxx <= ☃; ☃xxxxxxx++) {
            float ☃xxxxxxxx = (☃xxxxxxx - ☃xxx) / (☃ * 0.5F);

            for (int ☃xxxxxxxxx = ☃; ☃xxxxxxxxx <= ☃; ☃xxxxxxxxx++) {
               float ☃xxxxxxxxxx = (☃xxxxxxxxx - ☃xxxx) / (☃xx * 0.5F);
               if (!☃ || this.a(☃, ☃xxxxxxx, ☃xxxxx, ☃xxxxxxxxx, ☃).c().t() != arm.a) {
                  float ☃xxxxxxxxxxx = ☃xxxxxxxx * ☃xxxxxxxx + ☃xxxxxx * ☃xxxxxx + ☃xxxxxxxxxx * ☃xxxxxxxxxx;
                  if (☃xxxxxxxxxxx <= 1.05F) {
                     this.a(☃, ☃, ☃xxxxxxx, ☃xxxxx, ☃xxxxxxxxx, ☃);
                  }
               }
            }
         }
      }
   }

   protected void b(adm var1, int var2, int var3, int var4, aqe var5) {
      cj ☃ = new cj(this.a(☃, ☃), this.d(☃), this.b(☃, ☃));
      if (☃.b(☃)) {
         while (!☃.d(☃) && ☃.o() < 255) {
            ☃.a(☃, afi.a.Q(), 2);
            ☃ = ☃.a();
         }
      }
   }

   protected void b(adm var1, alz var2, int var3, int var4, int var5, aqe var6) {
      int ☃ = this.a(☃, ☃);
      int ☃x = this.d(☃);
      int ☃xx = this.b(☃, ☃);
      if (☃.b(new cj(☃, ☃x, ☃xx))) {
         while ((☃.d(new cj(☃, ☃x, ☃xx)) || ☃.p(new cj(☃, ☃x, ☃xx)).c().t().d()) && ☃x > 1) {
            ☃.a(new cj(☃, ☃x, ☃xx), ☃, 2);
            ☃x--;
         }
      }
   }

   protected boolean a(adm var1, aqe var2, Random var3, int var4, int var5, int var6, List<ob> var7, int var8) {
      cj ☃ = new cj(this.a(☃, ☃), this.d(☃), this.b(☃, ☃));
      if (☃.b(☃) && ☃.p(☃).c() != afi.ae) {
         alz ☃x = afi.ae.Q();
         ☃.a(☃, afi.ae.f(☃, ☃, ☃x), 2);
         akw ☃xx = ☃.s(☃);
         if (☃xx instanceof aky) {
            ob.a(☃, ☃, (aky)☃xx, ☃);
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean a(adm var1, aqe var2, Random var3, int var4, int var5, int var6, int var7, List<ob> var8, int var9) {
      cj ☃ = new cj(this.a(☃, ☃), this.d(☃), this.b(☃, ☃));
      if (☃.b(☃) && ☃.p(☃).c() != afi.z) {
         ☃.a(☃, afi.z.a(this.a(afi.z, ☃)), 2);
         akw ☃x = ☃.s(☃);
         if (☃x instanceof alc) {
            ob.a(☃, ☃, (alc)☃x, ☃);
         }

         return true;
      } else {
         return false;
      }
   }

   protected void a(adm var1, aqe var2, Random var3, int var4, int var5, int var6, cq var7) {
      cj ☃ = new cj(this.a(☃, ☃), this.d(☃), this.b(☃, ☃));
      if (☃.b(☃)) {
         zb.a(☃, ☃, ☃.f(), afi.ao);
      }
   }

   public void a(int var1, int var2, int var3) {
      this.l.a(☃, ☃, ☃);
   }

   public abstract static class a {
      protected alz a = afi.a.Q();

      protected a() {
      }

      public abstract void a(Random var1, int var2, int var3, int var4, boolean var5);

      public alz a() {
         return this.a;
      }
   }
}
