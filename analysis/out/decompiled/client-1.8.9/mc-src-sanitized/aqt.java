import java.util.List;
import java.util.Random;

public abstract class aqt {
   protected aqe l;
   protected cq m;
   protected int n;

   public aqt() {
   }

   protected aqt(int var1) {
      this.n = snowman;
   }

   public dn b() {
      dn snowman = new dn();
      snowman.a("id", aqr.a(this));
      snowman.a("BB", this.l.g());
      snowman.a("O", this.m == null ? -1 : this.m.b());
      snowman.a("GD", this.n);
      this.a(snowman);
      return snowman;
   }

   protected abstract void a(dn var1);

   public void a(adm var1, dn var2) {
      if (snowman.c("BB")) {
         this.l = new aqe(snowman.l("BB"));
      }

      int snowman = snowman.f("O");
      this.m = snowman == -1 ? null : cq.b(snowman);
      this.n = snowman.f("GD");
      this.b(snowman);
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
      for (aqt snowman : snowman) {
         if (snowman.c() != null && snowman.c().a(snowman)) {
            return snowman;
         }
      }

      return null;
   }

   public cj a() {
      return new cj(this.l.f());
   }

   protected boolean a(adm var1, aqe var2) {
      int snowman = Math.max(this.l.a - 1, snowman.a);
      int snowmanx = Math.max(this.l.b - 1, snowman.b);
      int snowmanxx = Math.max(this.l.c - 1, snowman.c);
      int snowmanxxx = Math.min(this.l.d + 1, snowman.d);
      int snowmanxxxx = Math.min(this.l.e + 1, snowman.e);
      int snowmanxxxxx = Math.min(this.l.f + 1, snowman.f);
      cj.a snowmanxxxxxx = new cj.a();

      for (int snowmanxxxxxxx = snowman; snowmanxxxxxxx <= snowmanxxx; snowmanxxxxxxx++) {
         for (int snowmanxxxxxxxx = snowmanxx; snowmanxxxxxxxx <= snowmanxxxxx; snowmanxxxxxxxx++) {
            if (snowman.p(snowmanxxxxxx.c(snowmanxxxxxxx, snowmanx, snowmanxxxxxxxx)).c().t().d()) {
               return true;
            }

            if (snowman.p(snowmanxxxxxx.c(snowmanxxxxxxx, snowmanxxxx, snowmanxxxxxxxx)).c().t().d()) {
               return true;
            }
         }
      }

      for (int snowmanxxxxxxx = snowman; snowmanxxxxxxx <= snowmanxxx; snowmanxxxxxxx++) {
         for (int snowmanxxxxxxxx = snowmanx; snowmanxxxxxxxx <= snowmanxxxx; snowmanxxxxxxxx++) {
            if (snowman.p(snowmanxxxxxx.c(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxx)).c().t().d()) {
               return true;
            }

            if (snowman.p(snowmanxxxxxx.c(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxx)).c().t().d()) {
               return true;
            }
         }
      }

      for (int snowmanxxxxxxx = snowmanxx; snowmanxxxxxxx <= snowmanxxxxx; snowmanxxxxxxx++) {
         for (int snowmanxxxxxxxx = snowmanx; snowmanxxxxxxxx <= snowmanxxxx; snowmanxxxxxxxx++) {
            if (snowman.p(snowmanxxxxxx.c(snowman, snowmanxxxxxxxx, snowmanxxxxxxx)).c().t().d()) {
               return true;
            }

            if (snowman.p(snowmanxxxxxx.c(snowmanxxx, snowmanxxxxxxxx, snowmanxxxxxxx)).c().t().d()) {
               return true;
            }
         }
      }

      return false;
   }

   protected int a(int var1, int var2) {
      if (this.m == null) {
         return snowman;
      } else {
         switch (this.m) {
            case c:
            case d:
               return this.l.a + snowman;
            case e:
               return this.l.d - snowman;
            case f:
               return this.l.a + snowman;
            default:
               return snowman;
         }
      }
   }

   protected int d(int var1) {
      return this.m == null ? snowman : snowman + this.l.b;
   }

   protected int b(int var1, int var2) {
      if (this.m == null) {
         return snowman;
      } else {
         switch (this.m) {
            case c:
               return this.l.f - snowman;
            case d:
               return this.l.c + snowman;
            case e:
            case f:
               return this.l.c + snowman;
            default:
               return snowman;
         }
      }
   }

   protected int a(afh var1, int var2) {
      if (snowman == afi.av) {
         if (this.m == cq.e || this.m == cq.f) {
            if (snowman == 1) {
               return 0;
            }

            return 1;
         }
      } else if (snowman instanceof agh) {
         if (this.m == cq.d) {
            if (snowman == 0) {
               return 2;
            }

            if (snowman == 2) {
               return 0;
            }
         } else {
            if (this.m == cq.e) {
               return snowman + 1 & 3;
            }

            if (this.m == cq.f) {
               return snowman + 3 & 3;
            }
         }
      } else if (snowman != afi.aw && snowman != afi.ad && snowman != afi.bA && snowman != afi.bv && snowman != afi.bO) {
         if (snowman == afi.au) {
            if (this.m == cq.d) {
               if (snowman == cq.c.a()) {
                  return cq.d.a();
               }

               if (snowman == cq.d.a()) {
                  return cq.c.a();
               }
            } else if (this.m == cq.e) {
               if (snowman == cq.c.a()) {
                  return cq.e.a();
               }

               if (snowman == cq.d.a()) {
                  return cq.f.a();
               }

               if (snowman == cq.e.a()) {
                  return cq.c.a();
               }

               if (snowman == cq.f.a()) {
                  return cq.d.a();
               }
            } else if (this.m == cq.f) {
               if (snowman == cq.c.a()) {
                  return cq.f.a();
               }

               if (snowman == cq.d.a()) {
                  return cq.e.a();
               }

               if (snowman == cq.e.a()) {
                  return cq.c.a();
               }

               if (snowman == cq.f.a()) {
                  return cq.d.a();
               }
            }
         } else if (snowman == afi.aG) {
            if (this.m == cq.d) {
               if (snowman == 3) {
                  return 4;
               }

               if (snowman == 4) {
                  return 3;
               }
            } else if (this.m == cq.e) {
               if (snowman == 3) {
                  return 1;
               }

               if (snowman == 4) {
                  return 2;
               }

               if (snowman == 2) {
                  return 3;
               }

               if (snowman == 1) {
                  return 4;
               }
            } else if (this.m == cq.f) {
               if (snowman == 3) {
                  return 2;
               }

               if (snowman == 4) {
                  return 1;
               }

               if (snowman == 2) {
                  return 3;
               }

               if (snowman == 1) {
                  return 4;
               }
            }
         } else if (snowman == afi.bR || snowman instanceof age) {
            cq snowman = cq.b(snowman);
            if (this.m == cq.d) {
               if (snowman == cq.d || snowman == cq.c) {
                  return snowman.d().b();
               }
            } else if (this.m == cq.e) {
               if (snowman == cq.c) {
                  return cq.e.b();
               }

               if (snowman == cq.d) {
                  return cq.f.b();
               }

               if (snowman == cq.e) {
                  return cq.c.b();
               }

               if (snowman == cq.f) {
                  return cq.d.b();
               }
            } else if (this.m == cq.f) {
               if (snowman == cq.c) {
                  return cq.f.b();
               }

               if (snowman == cq.d) {
                  return cq.e.b();
               }

               if (snowman == cq.e) {
                  return cq.c.b();
               }

               if (snowman == cq.f) {
                  return cq.d.b();
               }
            }
         } else if (snowman == afi.J || snowman == afi.F || snowman == afi.ay || snowman == afi.z) {
            if (this.m == cq.d) {
               if (snowman == cq.c.a() || snowman == cq.d.a()) {
                  return cq.a(snowman).d().a();
               }
            } else if (this.m == cq.e) {
               if (snowman == cq.c.a()) {
                  return cq.e.a();
               }

               if (snowman == cq.d.a()) {
                  return cq.f.a();
               }

               if (snowman == cq.e.a()) {
                  return cq.c.a();
               }

               if (snowman == cq.f.a()) {
                  return cq.d.a();
               }
            } else if (this.m == cq.f) {
               if (snowman == cq.c.a()) {
                  return cq.f.a();
               }

               if (snowman == cq.d.a()) {
                  return cq.e.a();
               }

               if (snowman == cq.e.a()) {
                  return cq.c.a();
               }

               if (snowman == cq.f.a()) {
                  return cq.d.a();
               }
            }
         }
      } else if (this.m == cq.d) {
         if (snowman == 2) {
            return 3;
         }

         if (snowman == 3) {
            return 2;
         }
      } else if (this.m == cq.e) {
         if (snowman == 0) {
            return 2;
         }

         if (snowman == 1) {
            return 3;
         }

         if (snowman == 2) {
            return 0;
         }

         if (snowman == 3) {
            return 1;
         }
      } else if (this.m == cq.f) {
         if (snowman == 0) {
            return 2;
         }

         if (snowman == 1) {
            return 3;
         }

         if (snowman == 2) {
            return 1;
         }

         if (snowman == 3) {
            return 0;
         }
      }

      return snowman;
   }

   protected void a(adm var1, alz var2, int var3, int var4, int var5, aqe var6) {
      cj snowman = new cj(this.a(snowman, snowman), this.d(snowman), this.b(snowman, snowman));
      if (snowman.b(snowman)) {
         snowman.a(snowman, snowman, 2);
      }
   }

   protected alz a(adm var1, int var2, int var3, int var4, aqe var5) {
      int snowman = this.a(snowman, snowman);
      int snowmanx = this.d(snowman);
      int snowmanxx = this.b(snowman, snowman);
      cj snowmanxxx = new cj(snowman, snowmanx, snowmanxx);
      return !snowman.b(snowmanxxx) ? afi.a.Q() : snowman.p(snowmanxxx);
   }

   protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      for (int snowman = snowman; snowman <= snowman; snowman++) {
         for (int snowmanx = snowman; snowmanx <= snowman; snowmanx++) {
            for (int snowmanxx = snowman; snowmanxx <= snowman; snowmanxx++) {
               this.a(snowman, afi.a.Q(), snowmanx, snowman, snowmanxx, snowman);
            }
         }
      }
   }

   protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, alz var9, alz var10, boolean var11) {
      for (int snowman = snowman; snowman <= snowman; snowman++) {
         for (int snowmanx = snowman; snowmanx <= snowman; snowmanx++) {
            for (int snowmanxx = snowman; snowmanxx <= snowman; snowmanxx++) {
               if (!snowman || this.a(snowman, snowmanx, snowman, snowmanxx, snowman).c().t() != arm.a) {
                  if (snowman != snowman && snowman != snowman && snowmanx != snowman && snowmanx != snowman && snowmanxx != snowman && snowmanxx != snowman) {
                     this.a(snowman, snowman, snowmanx, snowman, snowmanxx, snowman);
                  } else {
                     this.a(snowman, snowman, snowmanx, snowman, snowmanxx, snowman);
                  }
               }
            }
         }
      }
   }

   protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, Random var10, aqt.a var11) {
      for (int snowman = snowman; snowman <= snowman; snowman++) {
         for (int snowmanx = snowman; snowmanx <= snowman; snowmanx++) {
            for (int snowmanxx = snowman; snowmanxx <= snowman; snowmanxx++) {
               if (!snowman || this.a(snowman, snowmanx, snowman, snowmanxx, snowman).c().t() != arm.a) {
                  snowman.a(snowman, snowmanx, snowman, snowmanxx, snowman == snowman || snowman == snowman || snowmanx == snowman || snowmanx == snowman || snowmanxx == snowman || snowmanxx == snowman);
                  this.a(snowman, snowman.a(), snowmanx, snowman, snowmanxx, snowman);
               }
            }
         }
      }
   }

   protected void a(
      adm var1, aqe var2, Random var3, float var4, int var5, int var6, int var7, int var8, int var9, int var10, alz var11, alz var12, boolean var13
   ) {
      for (int snowman = snowman; snowman <= snowman; snowman++) {
         for (int snowmanx = snowman; snowmanx <= snowman; snowmanx++) {
            for (int snowmanxx = snowman; snowmanxx <= snowman; snowmanxx++) {
               if (!(snowman.nextFloat() > snowman) && (!snowman || this.a(snowman, snowmanx, snowman, snowmanxx, snowman).c().t() != arm.a)) {
                  if (snowman != snowman && snowman != snowman && snowmanx != snowman && snowmanx != snowman && snowmanxx != snowman && snowmanxx != snowman) {
                     this.a(snowman, snowman, snowmanx, snowman, snowmanxx, snowman);
                  } else {
                     this.a(snowman, snowman, snowmanx, snowman, snowmanxx, snowman);
                  }
               }
            }
         }
      }
   }

   protected void a(adm var1, aqe var2, Random var3, float var4, int var5, int var6, int var7, alz var8) {
      if (snowman.nextFloat() < snowman) {
         this.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, alz var9, boolean var10) {
      float snowman = snowman - snowman + 1;
      float snowmanx = snowman - snowman + 1;
      float snowmanxx = snowman - snowman + 1;
      float snowmanxxx = snowman + snowman / 2.0F;
      float snowmanxxxx = snowman + snowmanxx / 2.0F;

      for (int snowmanxxxxx = snowman; snowmanxxxxx <= snowman; snowmanxxxxx++) {
         float snowmanxxxxxx = (snowmanxxxxx - snowman) / snowmanx;

         for (int snowmanxxxxxxx = snowman; snowmanxxxxxxx <= snowman; snowmanxxxxxxx++) {
            float snowmanxxxxxxxx = (snowmanxxxxxxx - snowmanxxx) / (snowman * 0.5F);

            for (int snowmanxxxxxxxxx = snowman; snowmanxxxxxxxxx <= snowman; snowmanxxxxxxxxx++) {
               float snowmanxxxxxxxxxx = (snowmanxxxxxxxxx - snowmanxxxx) / (snowmanxx * 0.5F);
               if (!snowman || this.a(snowman, snowmanxxxxxxx, snowmanxxxxx, snowmanxxxxxxxxx, snowman).c().t() != arm.a) {
                  float snowmanxxxxxxxxxxx = snowmanxxxxxxxx * snowmanxxxxxxxx + snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxxxxx * snowmanxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxx <= 1.05F) {
                     this.a(snowman, snowman, snowmanxxxxxxx, snowmanxxxxx, snowmanxxxxxxxxx, snowman);
                  }
               }
            }
         }
      }
   }

   protected void b(adm var1, int var2, int var3, int var4, aqe var5) {
      cj snowman = new cj(this.a(snowman, snowman), this.d(snowman), this.b(snowman, snowman));
      if (snowman.b(snowman)) {
         while (!snowman.d(snowman) && snowman.o() < 255) {
            snowman.a(snowman, afi.a.Q(), 2);
            snowman = snowman.a();
         }
      }
   }

   protected void b(adm var1, alz var2, int var3, int var4, int var5, aqe var6) {
      int snowman = this.a(snowman, snowman);
      int snowmanx = this.d(snowman);
      int snowmanxx = this.b(snowman, snowman);
      if (snowman.b(new cj(snowman, snowmanx, snowmanxx))) {
         while ((snowman.d(new cj(snowman, snowmanx, snowmanxx)) || snowman.p(new cj(snowman, snowmanx, snowmanxx)).c().t().d()) && snowmanx > 1) {
            snowman.a(new cj(snowman, snowmanx, snowmanxx), snowman, 2);
            snowmanx--;
         }
      }
   }

   protected boolean a(adm var1, aqe var2, Random var3, int var4, int var5, int var6, List<ob> var7, int var8) {
      cj snowman = new cj(this.a(snowman, snowman), this.d(snowman), this.b(snowman, snowman));
      if (snowman.b(snowman) && snowman.p(snowman).c() != afi.ae) {
         alz snowmanx = afi.ae.Q();
         snowman.a(snowman, afi.ae.f(snowman, snowman, snowmanx), 2);
         akw snowmanxx = snowman.s(snowman);
         if (snowmanxx instanceof aky) {
            ob.a(snowman, snowman, (aky)snowmanxx, snowman);
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean a(adm var1, aqe var2, Random var3, int var4, int var5, int var6, int var7, List<ob> var8, int var9) {
      cj snowman = new cj(this.a(snowman, snowman), this.d(snowman), this.b(snowman, snowman));
      if (snowman.b(snowman) && snowman.p(snowman).c() != afi.z) {
         snowman.a(snowman, afi.z.a(this.a(afi.z, snowman)), 2);
         akw snowmanx = snowman.s(snowman);
         if (snowmanx instanceof alc) {
            ob.a(snowman, snowman, (alc)snowmanx, snowman);
         }

         return true;
      } else {
         return false;
      }
   }

   protected void a(adm var1, aqe var2, Random var3, int var4, int var5, int var6, cq var7) {
      cj snowman = new cj(this.a(snowman, snowman), this.d(snowman), this.b(snowman, snowman));
      if (snowman.b(snowman)) {
         zb.a(snowman, snowman, snowman.f(), afi.ao);
      }
   }

   public void a(int var1, int var2, int var3) {
      this.l.a(snowman, snowman, snowman);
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
