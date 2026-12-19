import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class aql {
   public static void a() {
      aqr.a(aql.h.class, "OMB");
      aqr.a(aql.j.class, "OMCR");
      aqr.a(aql.k.class, "OMDXR");
      aqr.a(aql.l.class, "OMDXYR");
      aqr.a(aql.m.class, "OMDYR");
      aqr.a(aql.n.class, "OMDYZR");
      aqr.a(aql.o.class, "OMDZR");
      aqr.a(aql.p.class, "OMEntry");
      aqr.a(aql.q.class, "OMPenthouse");
      aqr.a(aql.s.class, "OMSimple");
      aqr.a(aql.t.class, "OMSimpleT");
   }

   static class a implements aql.i {
      private a() {
      }

      @Override
      public boolean a(aql.v var1) {
         return ☃.c[cq.f.a()] && !☃.b[cq.f.a()].d;
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         ☃.d = true;
         ☃.b[cq.f.a()].d = true;
         return new aql.k(☃, ☃, ☃);
      }
   }

   static class b implements aql.i {
      private b() {
      }

      @Override
      public boolean a(aql.v var1) {
         if (☃.c[cq.f.a()] && !☃.b[cq.f.a()].d && ☃.c[cq.b.a()] && !☃.b[cq.b.a()].d) {
            aql.v ☃ = ☃.b[cq.f.a()];
            return ☃.c[cq.b.a()] && !☃.b[cq.b.a()].d;
         } else {
            return false;
         }
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         ☃.d = true;
         ☃.b[cq.f.a()].d = true;
         ☃.b[cq.b.a()].d = true;
         ☃.b[cq.f.a()].b[cq.b.a()].d = true;
         return new aql.l(☃, ☃, ☃);
      }
   }

   static class c implements aql.i {
      private c() {
      }

      @Override
      public boolean a(aql.v var1) {
         return ☃.c[cq.b.a()] && !☃.b[cq.b.a()].d;
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         ☃.d = true;
         ☃.b[cq.b.a()].d = true;
         return new aql.m(☃, ☃, ☃);
      }
   }

   static class d implements aql.i {
      private d() {
      }

      @Override
      public boolean a(aql.v var1) {
         if (☃.c[cq.c.a()] && !☃.b[cq.c.a()].d && ☃.c[cq.b.a()] && !☃.b[cq.b.a()].d) {
            aql.v ☃ = ☃.b[cq.c.a()];
            return ☃.c[cq.b.a()] && !☃.b[cq.b.a()].d;
         } else {
            return false;
         }
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         ☃.d = true;
         ☃.b[cq.c.a()].d = true;
         ☃.b[cq.b.a()].d = true;
         ☃.b[cq.c.a()].b[cq.b.a()].d = true;
         return new aql.n(☃, ☃, ☃);
      }
   }

   static class e implements aql.i {
      private e() {
      }

      @Override
      public boolean a(aql.v var1) {
         return ☃.c[cq.c.a()] && !☃.b[cq.c.a()].d;
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         aql.v ☃ = ☃;
         if (!☃.c[cq.c.a()] || ☃.b[cq.c.a()].d) {
            ☃ = ☃.b[cq.d.a()];
         }

         ☃.d = true;
         ☃.b[cq.c.a()].d = true;
         return new aql.o(☃, ☃, ☃);
      }
   }

   static class f implements aql.i {
      private f() {
      }

      @Override
      public boolean a(aql.v var1) {
         return true;
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         ☃.d = true;
         return new aql.s(☃, ☃, ☃);
      }
   }

   static class g implements aql.i {
      private g() {
      }

      @Override
      public boolean a(aql.v var1) {
         return !☃.c[cq.e.a()] && !☃.c[cq.f.a()] && !☃.c[cq.c.a()] && !☃.c[cq.d.a()] && !☃.c[cq.b.a()];
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         ☃.d = true;
         return new aql.t(☃, ☃, ☃);
      }
   }

   public static class h extends aql.r {
      private aql.v o;
      private aql.v p;
      private List<aql.r> q = Lists.newArrayList();

      public h() {
      }

      public h(Random var1, int var2, int var3, cq var4) {
         super(0);
         this.m = ☃;
         switch (this.m) {
            case c:
            case d:
               this.l = new aqe(☃, 39, ☃, ☃ + 58 - 1, 61, ☃ + 58 - 1);
               break;
            default:
               this.l = new aqe(☃, 39, ☃, ☃ + 58 - 1, 61, ☃ + 58 - 1);
         }

         List<aql.v> ☃ = this.a(☃);
         this.o.d = true;
         this.q.add(new aql.p(this.m, this.o));
         this.q.add(new aql.j(this.m, this.p, ☃));
         List<aql.i> ☃x = Lists.newArrayList();
         ☃x.add(new aql.b());
         ☃x.add(new aql.d());
         ☃x.add(new aql.e());
         ☃x.add(new aql.a());
         ☃x.add(new aql.c());
         ☃x.add(new aql.g());
         ☃x.add(new aql.f());

         for (aql.v ☃xx : ☃) {
            if (!☃xx.d && !☃xx.b()) {
               for (aql.i ☃xxx : ☃x) {
                  if (☃xxx.a(☃xx)) {
                     this.q.add(☃xxx.a(this.m, ☃xx, ☃));
                     break;
                  }
               }
            }
         }

         int ☃xxxx = this.l.b;
         int ☃xxxxx = this.a(9, 22);
         int ☃xxxxxx = this.b(9, 22);

         for (aql.r ☃xxxxxxx : this.q) {
            ☃xxxxxxx.c().a(☃xxxxx, ☃xxxx, ☃xxxxxx);
         }

         aqe ☃xxxxxxx = aqe.a(this.a(1, 1), this.d(1), this.b(1, 1), this.a(23, 21), this.d(8), this.b(23, 21));
         aqe ☃xxxxxxxx = aqe.a(this.a(34, 1), this.d(1), this.b(34, 1), this.a(56, 21), this.d(8), this.b(56, 21));
         aqe ☃xxxxxxxxx = aqe.a(this.a(22, 22), this.d(13), this.b(22, 22), this.a(35, 35), this.d(17), this.b(35, 35));
         int ☃xxxxxxxxxx = ☃.nextInt();
         this.q.add(new aql.u(this.m, ☃xxxxxxx, ☃xxxxxxxxxx++));
         this.q.add(new aql.u(this.m, ☃xxxxxxxx, ☃xxxxxxxxxx++));
         this.q.add(new aql.q(this.m, ☃xxxxxxxxx));
      }

      private List<aql.v> a(Random var1) {
         aql.v[] ☃ = new aql.v[75];

         for (int ☃x = 0; ☃x < 5; ☃x++) {
            for (int ☃xx = 0; ☃xx < 4; ☃xx++) {
               int ☃xxx = 0;
               int ☃xxxx = b(☃x, ☃xxx, ☃xx);
               ☃[☃xxxx] = new aql.v(☃xxxx);
            }
         }

         for (int ☃x = 0; ☃x < 5; ☃x++) {
            for (int ☃xx = 0; ☃xx < 4; ☃xx++) {
               int ☃xxx = 1;
               int ☃xxxx = b(☃x, ☃xxx, ☃xx);
               ☃[☃xxxx] = new aql.v(☃xxxx);
            }
         }

         for (int ☃x = 1; ☃x < 4; ☃x++) {
            for (int ☃xx = 0; ☃xx < 2; ☃xx++) {
               int ☃xxx = 2;
               int ☃xxxx = b(☃x, ☃xxx, ☃xx);
               ☃[☃xxxx] = new aql.v(☃xxxx);
            }
         }

         this.o = ☃[g];

         for (int ☃x = 0; ☃x < 5; ☃x++) {
            for (int ☃xx = 0; ☃xx < 5; ☃xx++) {
               for (int ☃xxx = 0; ☃xxx < 3; ☃xxx++) {
                  int ☃xxxx = b(☃x, ☃xxx, ☃xx);
                  if (☃[☃xxxx] != null) {
                     for (cq ☃xxxxx : cq.values()) {
                        int ☃xxxxxx = ☃x + ☃xxxxx.g();
                        int ☃xxxxxxx = ☃xxx + ☃xxxxx.h();
                        int ☃xxxxxxxx = ☃xx + ☃xxxxx.i();
                        if (☃xxxxxx >= 0 && ☃xxxxxx < 5 && ☃xxxxxxxx >= 0 && ☃xxxxxxxx < 5 && ☃xxxxxxx >= 0 && ☃xxxxxxx < 3) {
                           int ☃xxxxxxxxx = b(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx);
                           if (☃[☃xxxxxxxxx] != null) {
                              if (☃xxxxxxxx != ☃xx) {
                                 ☃[☃xxxx].a(☃xxxxx.d(), ☃[☃xxxxxxxxx]);
                              } else {
                                 ☃[☃xxxx].a(☃xxxxx, ☃[☃xxxxxxxxx]);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         aql.v ☃x;
         ☃[h].a(cq.b, ☃x = new aql.v(1003));
         aql.v ☃xx;
         ☃[i].a(cq.d, ☃xx = new aql.v(1001));
         aql.v ☃xxxx;
         ☃[j].a(cq.d, ☃xxxx = new aql.v(1002));
         ☃x.d = true;
         ☃xx.d = true;
         ☃xxxx.d = true;
         this.o.e = true;
         this.p = ☃[b(☃.nextInt(4), 0, 2)];
         this.p.d = true;
         this.p.b[cq.f.a()].d = true;
         this.p.b[cq.c.a()].d = true;
         this.p.b[cq.f.a()].b[cq.c.a()].d = true;
         this.p.b[cq.b.a()].d = true;
         this.p.b[cq.f.a()].b[cq.b.a()].d = true;
         this.p.b[cq.c.a()].b[cq.b.a()].d = true;
         this.p.b[cq.f.a()].b[cq.c.a()].b[cq.b.a()].d = true;
         List<aql.v> ☃xxxxxx = Lists.newArrayList();

         for (aql.v ☃xxxxxxx : ☃) {
            if (☃xxxxxxx != null) {
               ☃xxxxxxx.a();
               ☃xxxxxx.add(☃xxxxxxx);
            }
         }

         ☃x.a();
         Collections.shuffle(☃xxxxxx, ☃);
         int ☃xxxxxxxx = 1;

         for (aql.v ☃xxxxxxxxx : ☃xxxxxx) {
            int ☃xxxxxxxxxx = 0;
            int ☃xxxxxxxxxxx = 0;

            while (☃xxxxxxxxxx < 2 && ☃xxxxxxxxxxx < 5) {
               ☃xxxxxxxxxxx++;
               int ☃xxxxxxxxxxxx = ☃.nextInt(6);
               if (☃xxxxxxxxx.c[☃xxxxxxxxxxxx]) {
                  int ☃xxxxxxxxxxxxx = cq.a(☃xxxxxxxxxxxx).d().a();
                  ☃xxxxxxxxx.c[☃xxxxxxxxxxxx] = false;
                  ☃xxxxxxxxx.b[☃xxxxxxxxxxxx].c[☃xxxxxxxxxxxxx] = false;
                  if (☃xxxxxxxxx.a(☃xxxxxxxx++) && ☃xxxxxxxxx.b[☃xxxxxxxxxxxx].a(☃xxxxxxxx++)) {
                     ☃xxxxxxxxxx++;
                  } else {
                     ☃xxxxxxxxx.c[☃xxxxxxxxxxxx] = true;
                     ☃xxxxxxxxx.b[☃xxxxxxxxxxxx].c[☃xxxxxxxxxxxxx] = true;
                  }
               }
            }
         }

         ☃xxxxxx.add(☃x);
         ☃xxxxxx.add(☃xx);
         ☃xxxxxx.add(☃xxxx);
         return ☃xxxxxx;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         int ☃ = Math.max(☃.F(), 64) - this.l.b;
         this.a(☃, ☃, 0, 0, 0, 58, ☃, 58, false);
         this.a(false, 0, ☃, ☃, ☃);
         this.a(true, 33, ☃, ☃, ☃);
         this.b(☃, ☃, ☃);
         this.c(☃, ☃, ☃);
         this.d(☃, ☃, ☃);
         this.e(☃, ☃, ☃);
         this.f(☃, ☃, ☃);
         this.g(☃, ☃, ☃);

         for (int ☃x = 0; ☃x < 7; ☃x++) {
            int ☃xx = 0;

            while (☃xx < 7) {
               if (☃xx == 0 && ☃x == 3) {
                  ☃xx = 6;
               }

               int ☃xxx = ☃x * 9;
               int ☃xxxx = ☃xx * 9;

               for (int ☃xxxxx = 0; ☃xxxxx < 4; ☃xxxxx++) {
                  for (int ☃xxxxxx = 0; ☃xxxxxx < 4; ☃xxxxxx++) {
                     this.a(☃, b, ☃xxx + ☃xxxxx, 0, ☃xxxx + ☃xxxxxx, ☃);
                     this.b(☃, b, ☃xxx + ☃xxxxx, -1, ☃xxxx + ☃xxxxxx, ☃);
                  }
               }

               if (☃x != 0 && ☃x != 6) {
                  ☃xx += 6;
               } else {
                  ☃xx++;
               }
            }
         }

         for (int ☃x = 0; ☃x < 5; ☃x++) {
            this.a(☃, ☃, -1 - ☃x, 0 + ☃x * 2, -1 - ☃x, -1 - ☃x, 23, 58 + ☃x, false);
            this.a(☃, ☃, 58 + ☃x, 0 + ☃x * 2, -1 - ☃x, 58 + ☃x, 23, 58 + ☃x, false);
            this.a(☃, ☃, 0 - ☃x, 0 + ☃x * 2, -1 - ☃x, 57 + ☃x, 23, -1 - ☃x, false);
            this.a(☃, ☃, 0 - ☃x, 0 + ☃x * 2, 58 + ☃x, 57 + ☃x, 23, 58 + ☃x, false);
         }

         for (aql.r ☃x : this.q) {
            if (☃x.c().a(☃)) {
               ☃x.a(☃, ☃, ☃);
            }
         }

         return true;
      }

      private void a(boolean var1, int var2, adm var3, Random var4, aqe var5) {
         int ☃ = 24;
         if (this.a(☃, ☃, 0, ☃ + 23, 20)) {
            this.a(☃, ☃, ☃ + 0, 0, 0, ☃ + 24, 0, 20, a, a, false);
            this.a(☃, ☃, ☃ + 0, 1, 0, ☃ + 24, 10, 20, false);

            for (int ☃x = 0; ☃x < 4; ☃x++) {
               this.a(☃, ☃, ☃ + ☃x, ☃x + 1, ☃x, ☃ + ☃x, ☃x + 1, 20, b, b, false);
               this.a(☃, ☃, ☃ + ☃x + 7, ☃x + 5, ☃x + 7, ☃ + ☃x + 7, ☃x + 5, 20, b, b, false);
               this.a(☃, ☃, ☃ + 17 - ☃x, ☃x + 5, ☃x + 7, ☃ + 17 - ☃x, ☃x + 5, 20, b, b, false);
               this.a(☃, ☃, ☃ + 24 - ☃x, ☃x + 1, ☃x, ☃ + 24 - ☃x, ☃x + 1, 20, b, b, false);
               this.a(☃, ☃, ☃ + ☃x + 1, ☃x + 1, ☃x, ☃ + 23 - ☃x, ☃x + 1, ☃x, b, b, false);
               this.a(☃, ☃, ☃ + ☃x + 8, ☃x + 5, ☃x + 7, ☃ + 16 - ☃x, ☃x + 5, ☃x + 7, b, b, false);
            }

            this.a(☃, ☃, ☃ + 4, 4, 4, ☃ + 6, 4, 20, a, a, false);
            this.a(☃, ☃, ☃ + 7, 4, 4, ☃ + 17, 4, 6, a, a, false);
            this.a(☃, ☃, ☃ + 18, 4, 4, ☃ + 20, 4, 20, a, a, false);
            this.a(☃, ☃, ☃ + 11, 8, 11, ☃ + 13, 8, 20, a, a, false);
            this.a(☃, d, ☃ + 12, 9, 12, ☃);
            this.a(☃, d, ☃ + 12, 9, 15, ☃);
            this.a(☃, d, ☃ + 12, 9, 18, ☃);
            int ☃x = ☃ ? ☃ + 19 : ☃ + 5;
            int ☃xx = ☃ ? ☃ + 5 : ☃ + 19;

            for (int ☃xxx = 20; ☃xxx >= 5; ☃xxx -= 3) {
               this.a(☃, d, ☃x, 5, ☃xxx, ☃);
            }

            for (int ☃xxx = 19; ☃xxx >= 7; ☃xxx -= 3) {
               this.a(☃, d, ☃xx, 5, ☃xxx, ☃);
            }

            for (int ☃xxx = 0; ☃xxx < 4; ☃xxx++) {
               int ☃xxxx = ☃ ? ☃ + (24 - (17 - ☃xxx * 3)) : ☃ + 17 - ☃xxx * 3;
               this.a(☃, d, ☃xxxx, 5, 5, ☃);
            }

            this.a(☃, d, ☃xx, 5, 5, ☃);
            this.a(☃, ☃, ☃ + 11, 1, 12, ☃ + 13, 7, 12, a, a, false);
            this.a(☃, ☃, ☃ + 12, 1, 11, ☃ + 12, 7, 13, a, a, false);
         }
      }

      private void b(adm var1, Random var2, aqe var3) {
         if (this.a(☃, 22, 5, 35, 17)) {
            this.a(☃, ☃, 25, 0, 0, 32, 8, 20, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, 24, 2, 5 + ☃ * 4, 24, 4, 5 + ☃ * 4, b, b, false);
               this.a(☃, ☃, 22, 4, 5 + ☃ * 4, 23, 4, 5 + ☃ * 4, b, b, false);
               this.a(☃, b, 25, 5, 5 + ☃ * 4, ☃);
               this.a(☃, b, 26, 6, 5 + ☃ * 4, ☃);
               this.a(☃, e, 26, 5, 5 + ☃ * 4, ☃);
               this.a(☃, ☃, 33, 2, 5 + ☃ * 4, 33, 4, 5 + ☃ * 4, b, b, false);
               this.a(☃, ☃, 34, 4, 5 + ☃ * 4, 35, 4, 5 + ☃ * 4, b, b, false);
               this.a(☃, b, 32, 5, 5 + ☃ * 4, ☃);
               this.a(☃, b, 31, 6, 5 + ☃ * 4, ☃);
               this.a(☃, e, 31, 5, 5 + ☃ * 4, ☃);
               this.a(☃, ☃, 27, 6, 5 + ☃ * 4, 30, 6, 5 + ☃ * 4, a, a, false);
            }
         }
      }

      private void c(adm var1, Random var2, aqe var3) {
         if (this.a(☃, 15, 20, 42, 21)) {
            this.a(☃, ☃, 15, 0, 21, 42, 0, 21, a, a, false);
            this.a(☃, ☃, 26, 1, 21, 31, 3, 21, false);
            this.a(☃, ☃, 21, 12, 21, 36, 12, 21, a, a, false);
            this.a(☃, ☃, 17, 11, 21, 40, 11, 21, a, a, false);
            this.a(☃, ☃, 16, 10, 21, 41, 10, 21, a, a, false);
            this.a(☃, ☃, 15, 7, 21, 42, 9, 21, a, a, false);
            this.a(☃, ☃, 16, 6, 21, 41, 6, 21, a, a, false);
            this.a(☃, ☃, 17, 5, 21, 40, 5, 21, a, a, false);
            this.a(☃, ☃, 21, 4, 21, 36, 4, 21, a, a, false);
            this.a(☃, ☃, 22, 3, 21, 26, 3, 21, a, a, false);
            this.a(☃, ☃, 31, 3, 21, 35, 3, 21, a, a, false);
            this.a(☃, ☃, 23, 2, 21, 25, 2, 21, a, a, false);
            this.a(☃, ☃, 32, 2, 21, 34, 2, 21, a, a, false);
            this.a(☃, ☃, 28, 4, 20, 29, 4, 21, b, b, false);
            this.a(☃, b, 27, 3, 21, ☃);
            this.a(☃, b, 30, 3, 21, ☃);
            this.a(☃, b, 26, 2, 21, ☃);
            this.a(☃, b, 31, 2, 21, ☃);
            this.a(☃, b, 25, 1, 21, ☃);
            this.a(☃, b, 32, 1, 21, ☃);

            for (int ☃ = 0; ☃ < 7; ☃++) {
               this.a(☃, c, 28 - ☃, 6 + ☃, 21, ☃);
               this.a(☃, c, 29 + ☃, 6 + ☃, 21, ☃);
            }

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, c, 28 - ☃, 9 + ☃, 21, ☃);
               this.a(☃, c, 29 + ☃, 9 + ☃, 21, ☃);
            }

            this.a(☃, c, 28, 12, 21, ☃);
            this.a(☃, c, 29, 12, 21, ☃);

            for (int ☃ = 0; ☃ < 3; ☃++) {
               this.a(☃, c, 22 - ☃ * 2, 8, 21, ☃);
               this.a(☃, c, 22 - ☃ * 2, 9, 21, ☃);
               this.a(☃, c, 35 + ☃ * 2, 8, 21, ☃);
               this.a(☃, c, 35 + ☃ * 2, 9, 21, ☃);
            }

            this.a(☃, ☃, 15, 13, 21, 42, 15, 21, false);
            this.a(☃, ☃, 15, 1, 21, 15, 6, 21, false);
            this.a(☃, ☃, 16, 1, 21, 16, 5, 21, false);
            this.a(☃, ☃, 17, 1, 21, 20, 4, 21, false);
            this.a(☃, ☃, 21, 1, 21, 21, 3, 21, false);
            this.a(☃, ☃, 22, 1, 21, 22, 2, 21, false);
            this.a(☃, ☃, 23, 1, 21, 24, 1, 21, false);
            this.a(☃, ☃, 42, 1, 21, 42, 6, 21, false);
            this.a(☃, ☃, 41, 1, 21, 41, 5, 21, false);
            this.a(☃, ☃, 37, 1, 21, 40, 4, 21, false);
            this.a(☃, ☃, 36, 1, 21, 36, 3, 21, false);
            this.a(☃, ☃, 33, 1, 21, 34, 1, 21, false);
            this.a(☃, ☃, 35, 1, 21, 35, 2, 21, false);
         }
      }

      private void d(adm var1, Random var2, aqe var3) {
         if (this.a(☃, 21, 21, 36, 36)) {
            this.a(☃, ☃, 21, 0, 22, 36, 0, 36, a, a, false);
            this.a(☃, ☃, 21, 1, 22, 36, 23, 36, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, 21 + ☃, 13 + ☃, 21 + ☃, 36 - ☃, 13 + ☃, 21 + ☃, b, b, false);
               this.a(☃, ☃, 21 + ☃, 13 + ☃, 36 - ☃, 36 - ☃, 13 + ☃, 36 - ☃, b, b, false);
               this.a(☃, ☃, 21 + ☃, 13 + ☃, 22 + ☃, 21 + ☃, 13 + ☃, 35 - ☃, b, b, false);
               this.a(☃, ☃, 36 - ☃, 13 + ☃, 22 + ☃, 36 - ☃, 13 + ☃, 35 - ☃, b, b, false);
            }

            this.a(☃, ☃, 25, 16, 25, 32, 16, 32, a, a, false);
            this.a(☃, ☃, 25, 17, 25, 25, 19, 25, b, b, false);
            this.a(☃, ☃, 32, 17, 25, 32, 19, 25, b, b, false);
            this.a(☃, ☃, 25, 17, 32, 25, 19, 32, b, b, false);
            this.a(☃, ☃, 32, 17, 32, 32, 19, 32, b, b, false);
            this.a(☃, b, 26, 20, 26, ☃);
            this.a(☃, b, 27, 21, 27, ☃);
            this.a(☃, e, 27, 20, 27, ☃);
            this.a(☃, b, 26, 20, 31, ☃);
            this.a(☃, b, 27, 21, 30, ☃);
            this.a(☃, e, 27, 20, 30, ☃);
            this.a(☃, b, 31, 20, 31, ☃);
            this.a(☃, b, 30, 21, 30, ☃);
            this.a(☃, e, 30, 20, 30, ☃);
            this.a(☃, b, 31, 20, 26, ☃);
            this.a(☃, b, 30, 21, 27, ☃);
            this.a(☃, e, 30, 20, 27, ☃);
            this.a(☃, ☃, 28, 21, 27, 29, 21, 27, a, a, false);
            this.a(☃, ☃, 27, 21, 28, 27, 21, 29, a, a, false);
            this.a(☃, ☃, 28, 21, 30, 29, 21, 30, a, a, false);
            this.a(☃, ☃, 30, 21, 28, 30, 21, 29, a, a, false);
         }
      }

      private void e(adm var1, Random var2, aqe var3) {
         if (this.a(☃, 0, 21, 6, 58)) {
            this.a(☃, ☃, 0, 0, 21, 6, 0, 57, a, a, false);
            this.a(☃, ☃, 0, 1, 21, 6, 7, 57, false);
            this.a(☃, ☃, 4, 4, 21, 6, 4, 53, a, a, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, ☃, ☃ + 1, 21, ☃, ☃ + 1, 57 - ☃, b, b, false);
            }

            for (int ☃ = 23; ☃ < 53; ☃ += 3) {
               this.a(☃, d, 5, 5, ☃, ☃);
            }

            this.a(☃, d, 5, 5, 52, ☃);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, ☃, ☃ + 1, 21, ☃, ☃ + 1, 57 - ☃, b, b, false);
            }

            this.a(☃, ☃, 4, 1, 52, 6, 3, 52, a, a, false);
            this.a(☃, ☃, 5, 1, 51, 5, 3, 53, a, a, false);
         }

         if (this.a(☃, 51, 21, 58, 58)) {
            this.a(☃, ☃, 51, 0, 21, 57, 0, 57, a, a, false);
            this.a(☃, ☃, 51, 1, 21, 57, 7, 57, false);
            this.a(☃, ☃, 51, 4, 21, 53, 4, 53, a, a, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, 57 - ☃, ☃ + 1, 21, 57 - ☃, ☃ + 1, 57 - ☃, b, b, false);
            }

            for (int ☃ = 23; ☃ < 53; ☃ += 3) {
               this.a(☃, d, 52, 5, ☃, ☃);
            }

            this.a(☃, d, 52, 5, 52, ☃);
            this.a(☃, ☃, 51, 1, 52, 53, 3, 52, a, a, false);
            this.a(☃, ☃, 52, 1, 51, 52, 3, 53, a, a, false);
         }

         if (this.a(☃, 0, 51, 57, 57)) {
            this.a(☃, ☃, 7, 0, 51, 50, 0, 57, a, a, false);
            this.a(☃, ☃, 7, 1, 51, 50, 10, 57, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, ☃ + 1, ☃ + 1, 57 - ☃, 56 - ☃, ☃ + 1, 57 - ☃, b, b, false);
            }
         }
      }

      private void f(adm var1, Random var2, aqe var3) {
         if (this.a(☃, 7, 21, 13, 50)) {
            this.a(☃, ☃, 7, 0, 21, 13, 0, 50, a, a, false);
            this.a(☃, ☃, 7, 1, 21, 13, 10, 50, false);
            this.a(☃, ☃, 11, 8, 21, 13, 8, 53, a, a, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, ☃ + 7, ☃ + 5, 21, ☃ + 7, ☃ + 5, 54, b, b, false);
            }

            for (int ☃ = 21; ☃ <= 45; ☃ += 3) {
               this.a(☃, d, 12, 9, ☃, ☃);
            }
         }

         if (this.a(☃, 44, 21, 50, 54)) {
            this.a(☃, ☃, 44, 0, 21, 50, 0, 50, a, a, false);
            this.a(☃, ☃, 44, 1, 21, 50, 10, 50, false);
            this.a(☃, ☃, 44, 8, 21, 46, 8, 53, a, a, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, 50 - ☃, ☃ + 5, 21, 50 - ☃, ☃ + 5, 54, b, b, false);
            }

            for (int ☃ = 21; ☃ <= 45; ☃ += 3) {
               this.a(☃, d, 45, 9, ☃, ☃);
            }
         }

         if (this.a(☃, 8, 44, 49, 54)) {
            this.a(☃, ☃, 14, 0, 44, 43, 0, 50, a, a, false);
            this.a(☃, ☃, 14, 1, 44, 43, 10, 50, false);

            for (int ☃ = 12; ☃ <= 45; ☃ += 3) {
               this.a(☃, d, ☃, 9, 45, ☃);
               this.a(☃, d, ☃, 9, 52, ☃);
               if (☃ == 12 || ☃ == 18 || ☃ == 24 || ☃ == 33 || ☃ == 39 || ☃ == 45) {
                  this.a(☃, d, ☃, 9, 47, ☃);
                  this.a(☃, d, ☃, 9, 50, ☃);
                  this.a(☃, d, ☃, 10, 45, ☃);
                  this.a(☃, d, ☃, 10, 46, ☃);
                  this.a(☃, d, ☃, 10, 51, ☃);
                  this.a(☃, d, ☃, 10, 52, ☃);
                  this.a(☃, d, ☃, 11, 47, ☃);
                  this.a(☃, d, ☃, 11, 50, ☃);
                  this.a(☃, d, ☃, 12, 48, ☃);
                  this.a(☃, d, ☃, 12, 49, ☃);
               }
            }

            for (int ☃x = 0; ☃x < 3; ☃x++) {
               this.a(☃, ☃, 8 + ☃x, 5 + ☃x, 54, 49 - ☃x, 5 + ☃x, 54, a, a, false);
            }

            this.a(☃, ☃, 11, 8, 54, 46, 8, 54, b, b, false);
            this.a(☃, ☃, 14, 8, 44, 43, 8, 53, a, a, false);
         }
      }

      private void g(adm var1, Random var2, aqe var3) {
         if (this.a(☃, 14, 21, 20, 43)) {
            this.a(☃, ☃, 14, 0, 21, 20, 0, 43, a, a, false);
            this.a(☃, ☃, 14, 1, 22, 20, 14, 43, false);
            this.a(☃, ☃, 18, 12, 22, 20, 12, 39, a, a, false);
            this.a(☃, ☃, 18, 12, 21, 20, 12, 21, b, b, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, ☃ + 14, ☃ + 9, 21, ☃ + 14, ☃ + 9, 43 - ☃, b, b, false);
            }

            for (int ☃ = 23; ☃ <= 39; ☃ += 3) {
               this.a(☃, d, 19, 13, ☃, ☃);
            }
         }

         if (this.a(☃, 37, 21, 43, 43)) {
            this.a(☃, ☃, 37, 0, 21, 43, 0, 43, a, a, false);
            this.a(☃, ☃, 37, 1, 22, 43, 14, 43, false);
            this.a(☃, ☃, 37, 12, 22, 39, 12, 39, a, a, false);
            this.a(☃, ☃, 37, 12, 21, 39, 12, 21, b, b, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, 43 - ☃, ☃ + 9, 21, 43 - ☃, ☃ + 9, 43 - ☃, b, b, false);
            }

            for (int ☃ = 23; ☃ <= 39; ☃ += 3) {
               this.a(☃, d, 38, 13, ☃, ☃);
            }
         }

         if (this.a(☃, 15, 37, 42, 43)) {
            this.a(☃, ☃, 21, 0, 37, 36, 0, 43, a, a, false);
            this.a(☃, ☃, 21, 1, 37, 36, 14, 43, false);
            this.a(☃, ☃, 21, 12, 37, 36, 12, 39, a, a, false);

            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, 15 + ☃, ☃ + 9, 43 - ☃, 42 - ☃, ☃ + 9, 43 - ☃, b, b, false);
            }

            for (int ☃ = 21; ☃ <= 36; ☃ += 3) {
               this.a(☃, d, ☃, 13, 38, ☃);
            }
         }
      }
   }

   interface i {
      boolean a(aql.v var1);

      aql.r a(cq var1, aql.v var2, Random var3);
   }

   public static class j extends aql.r {
      public j() {
      }

      public j(cq var1, aql.v var2, Random var3) {
         super(1, ☃, ☃, 2, 2, 2);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 1, 8, 0, 14, 8, 14, a);
         int ☃ = 7;
         alz ☃x = b;
         this.a(☃, ☃, 0, ☃, 0, 0, ☃, 15, ☃x, ☃x, false);
         this.a(☃, ☃, 15, ☃, 0, 15, ☃, 15, ☃x, ☃x, false);
         this.a(☃, ☃, 1, ☃, 0, 15, ☃, 0, ☃x, ☃x, false);
         this.a(☃, ☃, 1, ☃, 15, 14, ☃, 15, ☃x, ☃x, false);

         for (int ☃xx = 1; ☃xx <= 6; ☃xx++) {
            ☃x = b;
            if (☃xx == 2 || ☃xx == 6) {
               ☃x = a;
            }

            for (int ☃xxx = 0; ☃xxx <= 15; ☃xxx += 15) {
               this.a(☃, ☃, ☃xxx, ☃xx, 0, ☃xxx, ☃xx, 1, ☃x, ☃x, false);
               this.a(☃, ☃, ☃xxx, ☃xx, 6, ☃xxx, ☃xx, 9, ☃x, ☃x, false);
               this.a(☃, ☃, ☃xxx, ☃xx, 14, ☃xxx, ☃xx, 15, ☃x, ☃x, false);
            }

            this.a(☃, ☃, 1, ☃xx, 0, 1, ☃xx, 0, ☃x, ☃x, false);
            this.a(☃, ☃, 6, ☃xx, 0, 9, ☃xx, 0, ☃x, ☃x, false);
            this.a(☃, ☃, 14, ☃xx, 0, 14, ☃xx, 0, ☃x, ☃x, false);
            this.a(☃, ☃, 1, ☃xx, 15, 14, ☃xx, 15, ☃x, ☃x, false);
         }

         this.a(☃, ☃, 6, 3, 6, 9, 6, 9, c, c, false);
         this.a(☃, ☃, 7, 4, 7, 8, 5, 8, afi.R.Q(), afi.R.Q(), false);

         for (int ☃xx = 3; ☃xx <= 6; ☃xx += 3) {
            for (int ☃xxx = 6; ☃xxx <= 9; ☃xxx += 3) {
               this.a(☃, e, ☃xxx, ☃xx, 6, ☃);
               this.a(☃, e, ☃xxx, ☃xx, 9, ☃);
            }
         }

         this.a(☃, ☃, 5, 1, 6, 5, 2, 6, b, b, false);
         this.a(☃, ☃, 5, 1, 9, 5, 2, 9, b, b, false);
         this.a(☃, ☃, 10, 1, 6, 10, 2, 6, b, b, false);
         this.a(☃, ☃, 10, 1, 9, 10, 2, 9, b, b, false);
         this.a(☃, ☃, 6, 1, 5, 6, 2, 5, b, b, false);
         this.a(☃, ☃, 9, 1, 5, 9, 2, 5, b, b, false);
         this.a(☃, ☃, 6, 1, 10, 6, 2, 10, b, b, false);
         this.a(☃, ☃, 9, 1, 10, 9, 2, 10, b, b, false);
         this.a(☃, ☃, 5, 2, 5, 5, 6, 5, b, b, false);
         this.a(☃, ☃, 5, 2, 10, 5, 6, 10, b, b, false);
         this.a(☃, ☃, 10, 2, 5, 10, 6, 5, b, b, false);
         this.a(☃, ☃, 10, 2, 10, 10, 6, 10, b, b, false);
         this.a(☃, ☃, 5, 7, 1, 5, 7, 6, b, b, false);
         this.a(☃, ☃, 10, 7, 1, 10, 7, 6, b, b, false);
         this.a(☃, ☃, 5, 7, 9, 5, 7, 14, b, b, false);
         this.a(☃, ☃, 10, 7, 9, 10, 7, 14, b, b, false);
         this.a(☃, ☃, 1, 7, 5, 6, 7, 5, b, b, false);
         this.a(☃, ☃, 1, 7, 10, 6, 7, 10, b, b, false);
         this.a(☃, ☃, 9, 7, 5, 14, 7, 5, b, b, false);
         this.a(☃, ☃, 9, 7, 10, 14, 7, 10, b, b, false);
         this.a(☃, ☃, 2, 1, 2, 2, 1, 3, b, b, false);
         this.a(☃, ☃, 3, 1, 2, 3, 1, 2, b, b, false);
         this.a(☃, ☃, 13, 1, 2, 13, 1, 3, b, b, false);
         this.a(☃, ☃, 12, 1, 2, 12, 1, 2, b, b, false);
         this.a(☃, ☃, 2, 1, 12, 2, 1, 13, b, b, false);
         this.a(☃, ☃, 3, 1, 13, 3, 1, 13, b, b, false);
         this.a(☃, ☃, 13, 1, 12, 13, 1, 13, b, b, false);
         this.a(☃, ☃, 12, 1, 13, 12, 1, 13, b, b, false);
         return true;
      }
   }

   public static class k extends aql.r {
      public k() {
      }

      public k(cq var1, aql.v var2, Random var3) {
         super(1, ☃, ☃, 2, 1, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         aql.v ☃ = this.k.b[cq.f.a()];
         aql.v ☃x = this.k;
         if (this.k.a / 25 > 0) {
            this.a(☃, ☃, 8, 0, ☃.c[cq.a.a()]);
            this.a(☃, ☃, 0, 0, ☃x.c[cq.a.a()]);
         }

         if (☃x.b[cq.b.a()] == null) {
            this.a(☃, ☃, 1, 4, 1, 7, 4, 6, a);
         }

         if (☃.b[cq.b.a()] == null) {
            this.a(☃, ☃, 8, 4, 1, 14, 4, 6, a);
         }

         this.a(☃, ☃, 0, 3, 0, 0, 3, 7, b, b, false);
         this.a(☃, ☃, 15, 3, 0, 15, 3, 7, b, b, false);
         this.a(☃, ☃, 1, 3, 0, 15, 3, 0, b, b, false);
         this.a(☃, ☃, 1, 3, 7, 14, 3, 7, b, b, false);
         this.a(☃, ☃, 0, 2, 0, 0, 2, 7, a, a, false);
         this.a(☃, ☃, 15, 2, 0, 15, 2, 7, a, a, false);
         this.a(☃, ☃, 1, 2, 0, 15, 2, 0, a, a, false);
         this.a(☃, ☃, 1, 2, 7, 14, 2, 7, a, a, false);
         this.a(☃, ☃, 0, 1, 0, 0, 1, 7, b, b, false);
         this.a(☃, ☃, 15, 1, 0, 15, 1, 7, b, b, false);
         this.a(☃, ☃, 1, 1, 0, 15, 1, 0, b, b, false);
         this.a(☃, ☃, 1, 1, 7, 14, 1, 7, b, b, false);
         this.a(☃, ☃, 5, 1, 0, 10, 1, 4, b, b, false);
         this.a(☃, ☃, 6, 2, 0, 9, 2, 3, a, a, false);
         this.a(☃, ☃, 5, 3, 0, 10, 3, 4, b, b, false);
         this.a(☃, e, 6, 2, 3, ☃);
         this.a(☃, e, 9, 2, 3, ☃);
         if (☃x.c[cq.d.a()]) {
            this.a(☃, ☃, 3, 1, 0, 4, 2, 0, false);
         }

         if (☃x.c[cq.c.a()]) {
            this.a(☃, ☃, 3, 1, 7, 4, 2, 7, false);
         }

         if (☃x.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 1, 3, 0, 2, 4, false);
         }

         if (☃.c[cq.d.a()]) {
            this.a(☃, ☃, 11, 1, 0, 12, 2, 0, false);
         }

         if (☃.c[cq.c.a()]) {
            this.a(☃, ☃, 11, 1, 7, 12, 2, 7, false);
         }

         if (☃.c[cq.f.a()]) {
            this.a(☃, ☃, 15, 1, 3, 15, 2, 4, false);
         }

         return true;
      }
   }

   public static class l extends aql.r {
      public l() {
      }

      public l(cq var1, aql.v var2, Random var3) {
         super(1, ☃, ☃, 2, 2, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         aql.v ☃ = this.k.b[cq.f.a()];
         aql.v ☃x = this.k;
         aql.v ☃xx = ☃x.b[cq.b.a()];
         aql.v ☃xxx = ☃.b[cq.b.a()];
         if (this.k.a / 25 > 0) {
            this.a(☃, ☃, 8, 0, ☃.c[cq.a.a()]);
            this.a(☃, ☃, 0, 0, ☃x.c[cq.a.a()]);
         }

         if (☃xx.b[cq.b.a()] == null) {
            this.a(☃, ☃, 1, 8, 1, 7, 8, 6, a);
         }

         if (☃xxx.b[cq.b.a()] == null) {
            this.a(☃, ☃, 8, 8, 1, 14, 8, 6, a);
         }

         for (int ☃xxxx = 1; ☃xxxx <= 7; ☃xxxx++) {
            alz ☃xxxxx = b;
            if (☃xxxx == 2 || ☃xxxx == 6) {
               ☃xxxxx = a;
            }

            this.a(☃, ☃, 0, ☃xxxx, 0, 0, ☃xxxx, 7, ☃xxxxx, ☃xxxxx, false);
            this.a(☃, ☃, 15, ☃xxxx, 0, 15, ☃xxxx, 7, ☃xxxxx, ☃xxxxx, false);
            this.a(☃, ☃, 1, ☃xxxx, 0, 15, ☃xxxx, 0, ☃xxxxx, ☃xxxxx, false);
            this.a(☃, ☃, 1, ☃xxxx, 7, 14, ☃xxxx, 7, ☃xxxxx, ☃xxxxx, false);
         }

         this.a(☃, ☃, 2, 1, 3, 2, 7, 4, b, b, false);
         this.a(☃, ☃, 3, 1, 2, 4, 7, 2, b, b, false);
         this.a(☃, ☃, 3, 1, 5, 4, 7, 5, b, b, false);
         this.a(☃, ☃, 13, 1, 3, 13, 7, 4, b, b, false);
         this.a(☃, ☃, 11, 1, 2, 12, 7, 2, b, b, false);
         this.a(☃, ☃, 11, 1, 5, 12, 7, 5, b, b, false);
         this.a(☃, ☃, 5, 1, 3, 5, 3, 4, b, b, false);
         this.a(☃, ☃, 10, 1, 3, 10, 3, 4, b, b, false);
         this.a(☃, ☃, 5, 7, 2, 10, 7, 5, b, b, false);
         this.a(☃, ☃, 5, 5, 2, 5, 7, 2, b, b, false);
         this.a(☃, ☃, 10, 5, 2, 10, 7, 2, b, b, false);
         this.a(☃, ☃, 5, 5, 5, 5, 7, 5, b, b, false);
         this.a(☃, ☃, 10, 5, 5, 10, 7, 5, b, b, false);
         this.a(☃, b, 6, 6, 2, ☃);
         this.a(☃, b, 9, 6, 2, ☃);
         this.a(☃, b, 6, 6, 5, ☃);
         this.a(☃, b, 9, 6, 5, ☃);
         this.a(☃, ☃, 5, 4, 3, 6, 4, 4, b, b, false);
         this.a(☃, ☃, 9, 4, 3, 10, 4, 4, b, b, false);
         this.a(☃, e, 5, 4, 2, ☃);
         this.a(☃, e, 5, 4, 5, ☃);
         this.a(☃, e, 10, 4, 2, ☃);
         this.a(☃, e, 10, 4, 5, ☃);
         if (☃x.c[cq.d.a()]) {
            this.a(☃, ☃, 3, 1, 0, 4, 2, 0, false);
         }

         if (☃x.c[cq.c.a()]) {
            this.a(☃, ☃, 3, 1, 7, 4, 2, 7, false);
         }

         if (☃x.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 1, 3, 0, 2, 4, false);
         }

         if (☃.c[cq.d.a()]) {
            this.a(☃, ☃, 11, 1, 0, 12, 2, 0, false);
         }

         if (☃.c[cq.c.a()]) {
            this.a(☃, ☃, 11, 1, 7, 12, 2, 7, false);
         }

         if (☃.c[cq.f.a()]) {
            this.a(☃, ☃, 15, 1, 3, 15, 2, 4, false);
         }

         if (☃xx.c[cq.d.a()]) {
            this.a(☃, ☃, 3, 5, 0, 4, 6, 0, false);
         }

         if (☃xx.c[cq.c.a()]) {
            this.a(☃, ☃, 3, 5, 7, 4, 6, 7, false);
         }

         if (☃xx.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 5, 3, 0, 6, 4, false);
         }

         if (☃xxx.c[cq.d.a()]) {
            this.a(☃, ☃, 11, 5, 0, 12, 6, 0, false);
         }

         if (☃xxx.c[cq.c.a()]) {
            this.a(☃, ☃, 11, 5, 7, 12, 6, 7, false);
         }

         if (☃xxx.c[cq.f.a()]) {
            this.a(☃, ☃, 15, 5, 3, 15, 6, 4, false);
         }

         return true;
      }
   }

   public static class m extends aql.r {
      public m() {
      }

      public m(cq var1, aql.v var2, Random var3) {
         super(1, ☃, ☃, 1, 2, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.k.a / 25 > 0) {
            this.a(☃, ☃, 0, 0, this.k.c[cq.a.a()]);
         }

         aql.v ☃ = this.k.b[cq.b.a()];
         if (☃.b[cq.b.a()] == null) {
            this.a(☃, ☃, 1, 8, 1, 6, 8, 6, a);
         }

         this.a(☃, ☃, 0, 4, 0, 0, 4, 7, b, b, false);
         this.a(☃, ☃, 7, 4, 0, 7, 4, 7, b, b, false);
         this.a(☃, ☃, 1, 4, 0, 6, 4, 0, b, b, false);
         this.a(☃, ☃, 1, 4, 7, 6, 4, 7, b, b, false);
         this.a(☃, ☃, 2, 4, 1, 2, 4, 2, b, b, false);
         this.a(☃, ☃, 1, 4, 2, 1, 4, 2, b, b, false);
         this.a(☃, ☃, 5, 4, 1, 5, 4, 2, b, b, false);
         this.a(☃, ☃, 6, 4, 2, 6, 4, 2, b, b, false);
         this.a(☃, ☃, 2, 4, 5, 2, 4, 6, b, b, false);
         this.a(☃, ☃, 1, 4, 5, 1, 4, 5, b, b, false);
         this.a(☃, ☃, 5, 4, 5, 5, 4, 6, b, b, false);
         this.a(☃, ☃, 6, 4, 5, 6, 4, 5, b, b, false);
         aql.v ☃x = this.k;

         for (int ☃xx = 1; ☃xx <= 5; ☃xx += 4) {
            int ☃xxx = 0;
            if (☃x.c[cq.d.a()]) {
               this.a(☃, ☃, 2, ☃xx, ☃xxx, 2, ☃xx + 2, ☃xxx, b, b, false);
               this.a(☃, ☃, 5, ☃xx, ☃xxx, 5, ☃xx + 2, ☃xxx, b, b, false);
               this.a(☃, ☃, 3, ☃xx + 2, ☃xxx, 4, ☃xx + 2, ☃xxx, b, b, false);
            } else {
               this.a(☃, ☃, 0, ☃xx, ☃xxx, 7, ☃xx + 2, ☃xxx, b, b, false);
               this.a(☃, ☃, 0, ☃xx + 1, ☃xxx, 7, ☃xx + 1, ☃xxx, a, a, false);
            }

            int var9 = 7;
            if (☃x.c[cq.c.a()]) {
               this.a(☃, ☃, 2, ☃xx, var9, 2, ☃xx + 2, var9, b, b, false);
               this.a(☃, ☃, 5, ☃xx, var9, 5, ☃xx + 2, var9, b, b, false);
               this.a(☃, ☃, 3, ☃xx + 2, var9, 4, ☃xx + 2, var9, b, b, false);
            } else {
               this.a(☃, ☃, 0, ☃xx, var9, 7, ☃xx + 2, var9, b, b, false);
               this.a(☃, ☃, 0, ☃xx + 1, var9, 7, ☃xx + 1, var9, a, a, false);
            }

            int ☃xxxx = 0;
            if (☃x.c[cq.e.a()]) {
               this.a(☃, ☃, ☃xxxx, ☃xx, 2, ☃xxxx, ☃xx + 2, 2, b, b, false);
               this.a(☃, ☃, ☃xxxx, ☃xx, 5, ☃xxxx, ☃xx + 2, 5, b, b, false);
               this.a(☃, ☃, ☃xxxx, ☃xx + 2, 3, ☃xxxx, ☃xx + 2, 4, b, b, false);
            } else {
               this.a(☃, ☃, ☃xxxx, ☃xx, 0, ☃xxxx, ☃xx + 2, 7, b, b, false);
               this.a(☃, ☃, ☃xxxx, ☃xx + 1, 0, ☃xxxx, ☃xx + 1, 7, a, a, false);
            }

            int var10 = 7;
            if (☃x.c[cq.f.a()]) {
               this.a(☃, ☃, var10, ☃xx, 2, var10, ☃xx + 2, 2, b, b, false);
               this.a(☃, ☃, var10, ☃xx, 5, var10, ☃xx + 2, 5, b, b, false);
               this.a(☃, ☃, var10, ☃xx + 2, 3, var10, ☃xx + 2, 4, b, b, false);
            } else {
               this.a(☃, ☃, var10, ☃xx, 0, var10, ☃xx + 2, 7, b, b, false);
               this.a(☃, ☃, var10, ☃xx + 1, 0, var10, ☃xx + 1, 7, a, a, false);
            }

            ☃x = ☃;
         }

         return true;
      }
   }

   public static class n extends aql.r {
      public n() {
      }

      public n(cq var1, aql.v var2, Random var3) {
         super(1, ☃, ☃, 1, 2, 2);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         aql.v ☃ = this.k.b[cq.c.a()];
         aql.v ☃x = this.k;
         aql.v ☃xx = ☃.b[cq.b.a()];
         aql.v ☃xxx = ☃x.b[cq.b.a()];
         if (this.k.a / 25 > 0) {
            this.a(☃, ☃, 0, 8, ☃.c[cq.a.a()]);
            this.a(☃, ☃, 0, 0, ☃x.c[cq.a.a()]);
         }

         if (☃xxx.b[cq.b.a()] == null) {
            this.a(☃, ☃, 1, 8, 1, 6, 8, 7, a);
         }

         if (☃xx.b[cq.b.a()] == null) {
            this.a(☃, ☃, 1, 8, 8, 6, 8, 14, a);
         }

         for (int ☃xxxx = 1; ☃xxxx <= 7; ☃xxxx++) {
            alz ☃xxxxx = b;
            if (☃xxxx == 2 || ☃xxxx == 6) {
               ☃xxxxx = a;
            }

            this.a(☃, ☃, 0, ☃xxxx, 0, 0, ☃xxxx, 15, ☃xxxxx, ☃xxxxx, false);
            this.a(☃, ☃, 7, ☃xxxx, 0, 7, ☃xxxx, 15, ☃xxxxx, ☃xxxxx, false);
            this.a(☃, ☃, 1, ☃xxxx, 0, 6, ☃xxxx, 0, ☃xxxxx, ☃xxxxx, false);
            this.a(☃, ☃, 1, ☃xxxx, 15, 6, ☃xxxx, 15, ☃xxxxx, ☃xxxxx, false);
         }

         for (int ☃xxxx = 1; ☃xxxx <= 7; ☃xxxx++) {
            alz ☃xxxxx = c;
            if (☃xxxx == 2 || ☃xxxx == 6) {
               ☃xxxxx = e;
            }

            this.a(☃, ☃, 3, ☃xxxx, 7, 4, ☃xxxx, 8, ☃xxxxx, ☃xxxxx, false);
         }

         if (☃x.c[cq.d.a()]) {
            this.a(☃, ☃, 3, 1, 0, 4, 2, 0, false);
         }

         if (☃x.c[cq.f.a()]) {
            this.a(☃, ☃, 7, 1, 3, 7, 2, 4, false);
         }

         if (☃x.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 1, 3, 0, 2, 4, false);
         }

         if (☃.c[cq.c.a()]) {
            this.a(☃, ☃, 3, 1, 15, 4, 2, 15, false);
         }

         if (☃.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 1, 11, 0, 2, 12, false);
         }

         if (☃.c[cq.f.a()]) {
            this.a(☃, ☃, 7, 1, 11, 7, 2, 12, false);
         }

         if (☃xxx.c[cq.d.a()]) {
            this.a(☃, ☃, 3, 5, 0, 4, 6, 0, false);
         }

         if (☃xxx.c[cq.f.a()]) {
            this.a(☃, ☃, 7, 5, 3, 7, 6, 4, false);
            this.a(☃, ☃, 5, 4, 2, 6, 4, 5, b, b, false);
            this.a(☃, ☃, 6, 1, 2, 6, 3, 2, b, b, false);
            this.a(☃, ☃, 6, 1, 5, 6, 3, 5, b, b, false);
         }

         if (☃xxx.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 5, 3, 0, 6, 4, false);
            this.a(☃, ☃, 1, 4, 2, 2, 4, 5, b, b, false);
            this.a(☃, ☃, 1, 1, 2, 1, 3, 2, b, b, false);
            this.a(☃, ☃, 1, 1, 5, 1, 3, 5, b, b, false);
         }

         if (☃xx.c[cq.c.a()]) {
            this.a(☃, ☃, 3, 5, 15, 4, 6, 15, false);
         }

         if (☃xx.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 5, 11, 0, 6, 12, false);
            this.a(☃, ☃, 1, 4, 10, 2, 4, 13, b, b, false);
            this.a(☃, ☃, 1, 1, 10, 1, 3, 10, b, b, false);
            this.a(☃, ☃, 1, 1, 13, 1, 3, 13, b, b, false);
         }

         if (☃xx.c[cq.f.a()]) {
            this.a(☃, ☃, 7, 5, 11, 7, 6, 12, false);
            this.a(☃, ☃, 5, 4, 10, 6, 4, 13, b, b, false);
            this.a(☃, ☃, 6, 1, 10, 6, 3, 10, b, b, false);
            this.a(☃, ☃, 6, 1, 13, 6, 3, 13, b, b, false);
         }

         return true;
      }
   }

   public static class o extends aql.r {
      public o() {
      }

      public o(cq var1, aql.v var2, Random var3) {
         super(1, ☃, ☃, 1, 1, 2);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         aql.v ☃ = this.k.b[cq.c.a()];
         aql.v ☃x = this.k;
         if (this.k.a / 25 > 0) {
            this.a(☃, ☃, 0, 8, ☃.c[cq.a.a()]);
            this.a(☃, ☃, 0, 0, ☃x.c[cq.a.a()]);
         }

         if (☃x.b[cq.b.a()] == null) {
            this.a(☃, ☃, 1, 4, 1, 6, 4, 7, a);
         }

         if (☃.b[cq.b.a()] == null) {
            this.a(☃, ☃, 1, 4, 8, 6, 4, 14, a);
         }

         this.a(☃, ☃, 0, 3, 0, 0, 3, 15, b, b, false);
         this.a(☃, ☃, 7, 3, 0, 7, 3, 15, b, b, false);
         this.a(☃, ☃, 1, 3, 0, 7, 3, 0, b, b, false);
         this.a(☃, ☃, 1, 3, 15, 6, 3, 15, b, b, false);
         this.a(☃, ☃, 0, 2, 0, 0, 2, 15, a, a, false);
         this.a(☃, ☃, 7, 2, 0, 7, 2, 15, a, a, false);
         this.a(☃, ☃, 1, 2, 0, 7, 2, 0, a, a, false);
         this.a(☃, ☃, 1, 2, 15, 6, 2, 15, a, a, false);
         this.a(☃, ☃, 0, 1, 0, 0, 1, 15, b, b, false);
         this.a(☃, ☃, 7, 1, 0, 7, 1, 15, b, b, false);
         this.a(☃, ☃, 1, 1, 0, 7, 1, 0, b, b, false);
         this.a(☃, ☃, 1, 1, 15, 6, 1, 15, b, b, false);
         this.a(☃, ☃, 1, 1, 1, 1, 1, 2, b, b, false);
         this.a(☃, ☃, 6, 1, 1, 6, 1, 2, b, b, false);
         this.a(☃, ☃, 1, 3, 1, 1, 3, 2, b, b, false);
         this.a(☃, ☃, 6, 3, 1, 6, 3, 2, b, b, false);
         this.a(☃, ☃, 1, 1, 13, 1, 1, 14, b, b, false);
         this.a(☃, ☃, 6, 1, 13, 6, 1, 14, b, b, false);
         this.a(☃, ☃, 1, 3, 13, 1, 3, 14, b, b, false);
         this.a(☃, ☃, 6, 3, 13, 6, 3, 14, b, b, false);
         this.a(☃, ☃, 2, 1, 6, 2, 3, 6, b, b, false);
         this.a(☃, ☃, 5, 1, 6, 5, 3, 6, b, b, false);
         this.a(☃, ☃, 2, 1, 9, 2, 3, 9, b, b, false);
         this.a(☃, ☃, 5, 1, 9, 5, 3, 9, b, b, false);
         this.a(☃, ☃, 3, 2, 6, 4, 2, 6, b, b, false);
         this.a(☃, ☃, 3, 2, 9, 4, 2, 9, b, b, false);
         this.a(☃, ☃, 2, 2, 7, 2, 2, 8, b, b, false);
         this.a(☃, ☃, 5, 2, 7, 5, 2, 8, b, b, false);
         this.a(☃, e, 2, 2, 5, ☃);
         this.a(☃, e, 5, 2, 5, ☃);
         this.a(☃, e, 2, 2, 10, ☃);
         this.a(☃, e, 5, 2, 10, ☃);
         this.a(☃, b, 2, 3, 5, ☃);
         this.a(☃, b, 5, 3, 5, ☃);
         this.a(☃, b, 2, 3, 10, ☃);
         this.a(☃, b, 5, 3, 10, ☃);
         if (☃x.c[cq.d.a()]) {
            this.a(☃, ☃, 3, 1, 0, 4, 2, 0, false);
         }

         if (☃x.c[cq.f.a()]) {
            this.a(☃, ☃, 7, 1, 3, 7, 2, 4, false);
         }

         if (☃x.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 1, 3, 0, 2, 4, false);
         }

         if (☃.c[cq.c.a()]) {
            this.a(☃, ☃, 3, 1, 15, 4, 2, 15, false);
         }

         if (☃.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 1, 11, 0, 2, 12, false);
         }

         if (☃.c[cq.f.a()]) {
            this.a(☃, ☃, 7, 1, 11, 7, 2, 12, false);
         }

         return true;
      }
   }

   public static class p extends aql.r {
      public p() {
      }

      public p(cq var1, aql.v var2) {
         super(1, ☃, ☃, 1, 1, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 3, 0, 2, 3, 7, b, b, false);
         this.a(☃, ☃, 5, 3, 0, 7, 3, 7, b, b, false);
         this.a(☃, ☃, 0, 2, 0, 1, 2, 7, b, b, false);
         this.a(☃, ☃, 6, 2, 0, 7, 2, 7, b, b, false);
         this.a(☃, ☃, 0, 1, 0, 0, 1, 7, b, b, false);
         this.a(☃, ☃, 7, 1, 0, 7, 1, 7, b, b, false);
         this.a(☃, ☃, 0, 1, 7, 7, 3, 7, b, b, false);
         this.a(☃, ☃, 1, 1, 0, 2, 3, 0, b, b, false);
         this.a(☃, ☃, 5, 1, 0, 6, 3, 0, b, b, false);
         if (this.k.c[cq.c.a()]) {
            this.a(☃, ☃, 3, 1, 7, 4, 2, 7, false);
         }

         if (this.k.c[cq.e.a()]) {
            this.a(☃, ☃, 0, 1, 3, 1, 2, 4, false);
         }

         if (this.k.c[cq.f.a()]) {
            this.a(☃, ☃, 6, 1, 3, 7, 2, 4, false);
         }

         return true;
      }
   }

   public static class q extends aql.r {
      public q() {
      }

      public q(cq var1, aqe var2) {
         super(☃, ☃);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 2, -1, 2, 11, -1, 11, b, b, false);
         this.a(☃, ☃, 0, -1, 0, 1, -1, 11, a, a, false);
         this.a(☃, ☃, 12, -1, 0, 13, -1, 11, a, a, false);
         this.a(☃, ☃, 2, -1, 0, 11, -1, 1, a, a, false);
         this.a(☃, ☃, 2, -1, 12, 11, -1, 13, a, a, false);
         this.a(☃, ☃, 0, 0, 0, 0, 0, 13, b, b, false);
         this.a(☃, ☃, 13, 0, 0, 13, 0, 13, b, b, false);
         this.a(☃, ☃, 1, 0, 0, 12, 0, 0, b, b, false);
         this.a(☃, ☃, 1, 0, 13, 12, 0, 13, b, b, false);

         for (int ☃ = 2; ☃ <= 11; ☃ += 3) {
            this.a(☃, e, 0, 0, ☃, ☃);
            this.a(☃, e, 13, 0, ☃, ☃);
            this.a(☃, e, ☃, 0, 0, ☃);
         }

         this.a(☃, ☃, 2, 0, 3, 4, 0, 9, b, b, false);
         this.a(☃, ☃, 9, 0, 3, 11, 0, 9, b, b, false);
         this.a(☃, ☃, 4, 0, 9, 9, 0, 11, b, b, false);
         this.a(☃, b, 5, 0, 8, ☃);
         this.a(☃, b, 8, 0, 8, ☃);
         this.a(☃, b, 10, 0, 10, ☃);
         this.a(☃, b, 3, 0, 10, ☃);
         this.a(☃, ☃, 3, 0, 3, 3, 0, 7, c, c, false);
         this.a(☃, ☃, 10, 0, 3, 10, 0, 7, c, c, false);
         this.a(☃, ☃, 6, 0, 10, 7, 0, 10, c, c, false);
         int ☃ = 3;

         for (int ☃x = 0; ☃x < 2; ☃x++) {
            for (int ☃xx = 2; ☃xx <= 8; ☃xx += 3) {
               this.a(☃, ☃, ☃, 0, ☃xx, ☃, 2, ☃xx, b, b, false);
            }

            ☃ = 10;
         }

         this.a(☃, ☃, 5, 0, 10, 5, 2, 10, b, b, false);
         this.a(☃, ☃, 8, 0, 10, 8, 2, 10, b, b, false);
         this.a(☃, ☃, 6, -1, 7, 7, -1, 8, c, c, false);
         this.a(☃, ☃, 6, -1, 3, 7, -1, 4, false);
         this.a(☃, ☃, 6, 1, 6);
         return true;
      }
   }

   public abstract static class r extends aqt {
      protected static final alz a = afi.cI.a(aiu.b);
      protected static final alz b = afi.cI.a(aiu.N);
      protected static final alz c = afi.cI.a(aiu.O);
      protected static final alz d = b;
      protected static final alz e = afi.cJ.Q();
      protected static final alz f = afi.j.Q();
      protected static final int g = b(2, 0, 0);
      protected static final int h = b(2, 2, 0);
      protected static final int i = b(0, 1, 0);
      protected static final int j = b(4, 1, 0);
      protected aql.v k;

      protected static final int b(int var0, int var1, int var2) {
         return ☃ * 25 + ☃ * 5 + ☃;
      }

      public r() {
         super(0);
      }

      public r(int var1) {
         super(☃);
      }

      public r(cq var1, aqe var2) {
         super(1);
         this.m = ☃;
         this.l = ☃;
      }

      protected r(int var1, cq var2, aql.v var3, int var4, int var5, int var6) {
         super(☃);
         this.m = ☃;
         this.k = ☃;
         int ☃ = ☃.a;
         int ☃x = ☃ % 5;
         int ☃xx = ☃ / 5 % 5;
         int ☃xxx = ☃ / 25;
         if (☃ != cq.c && ☃ != cq.d) {
            this.l = new aqe(0, 0, 0, ☃ * 8 - 1, ☃ * 4 - 1, ☃ * 8 - 1);
         } else {
            this.l = new aqe(0, 0, 0, ☃ * 8 - 1, ☃ * 4 - 1, ☃ * 8 - 1);
         }

         switch (☃) {
            case c:
               this.l.a(☃x * 8, ☃xxx * 4, -(☃xx + ☃) * 8 + 1);
               break;
            case d:
               this.l.a(☃x * 8, ☃xxx * 4, ☃xx * 8);
               break;
            case e:
               this.l.a(-(☃xx + ☃) * 8 + 1, ☃xxx * 4, ☃x * 8);
               break;
            default:
               this.l.a(☃xx * 8, ☃xxx * 4, ☃x * 8);
         }
      }

      @Override
      protected void a(dn var1) {
      }

      @Override
      protected void b(dn var1) {
      }

      protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
         for (int ☃ = ☃; ☃ <= ☃; ☃++) {
            for (int ☃x = ☃; ☃x <= ☃; ☃x++) {
               for (int ☃xx = ☃; ☃xx <= ☃; ☃xx++) {
                  if (!☃ || this.a(☃, ☃x, ☃, ☃xx, ☃).c().t() != arm.a) {
                     if (this.d(☃) >= ☃.F()) {
                        this.a(☃, afi.a.Q(), ☃x, ☃, ☃xx, ☃);
                     } else {
                        this.a(☃, f, ☃x, ☃, ☃xx, ☃);
                     }
                  }
               }
            }
         }
      }

      protected void a(adm var1, aqe var2, int var3, int var4, boolean var5) {
         if (☃) {
            this.a(☃, ☃, ☃ + 0, 0, ☃ + 0, ☃ + 2, 0, ☃ + 8 - 1, a, a, false);
            this.a(☃, ☃, ☃ + 5, 0, ☃ + 0, ☃ + 8 - 1, 0, ☃ + 8 - 1, a, a, false);
            this.a(☃, ☃, ☃ + 3, 0, ☃ + 0, ☃ + 4, 0, ☃ + 2, a, a, false);
            this.a(☃, ☃, ☃ + 3, 0, ☃ + 5, ☃ + 4, 0, ☃ + 8 - 1, a, a, false);
            this.a(☃, ☃, ☃ + 3, 0, ☃ + 2, ☃ + 4, 0, ☃ + 2, b, b, false);
            this.a(☃, ☃, ☃ + 3, 0, ☃ + 5, ☃ + 4, 0, ☃ + 5, b, b, false);
            this.a(☃, ☃, ☃ + 2, 0, ☃ + 3, ☃ + 2, 0, ☃ + 4, b, b, false);
            this.a(☃, ☃, ☃ + 5, 0, ☃ + 3, ☃ + 5, 0, ☃ + 4, b, b, false);
         } else {
            this.a(☃, ☃, ☃ + 0, 0, ☃ + 0, ☃ + 8 - 1, 0, ☃ + 8 - 1, a, a, false);
         }
      }

      protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, alz var9) {
         for (int ☃ = ☃; ☃ <= ☃; ☃++) {
            for (int ☃x = ☃; ☃x <= ☃; ☃x++) {
               for (int ☃xx = ☃; ☃xx <= ☃; ☃xx++) {
                  if (this.a(☃, ☃x, ☃, ☃xx, ☃) == f) {
                     this.a(☃, ☃, ☃x, ☃, ☃xx, ☃);
                  }
               }
            }
         }
      }

      protected boolean a(aqe var1, int var2, int var3, int var4, int var5) {
         int ☃ = this.a(☃, ☃);
         int ☃x = this.b(☃, ☃);
         int ☃xx = this.a(☃, ☃);
         int ☃xxx = this.b(☃, ☃);
         return ☃.a(Math.min(☃, ☃xx), Math.min(☃x, ☃xxx), Math.max(☃, ☃xx), Math.max(☃x, ☃xxx));
      }

      protected boolean a(adm var1, aqe var2, int var3, int var4, int var5) {
         int ☃ = this.a(☃, ☃);
         int ☃x = this.d(☃);
         int ☃xx = this.b(☃, ☃);
         if (☃.b(new cj(☃, ☃x, ☃xx))) {
            vt ☃xxx = new vt(☃);
            ☃xxx.a(true);
            ☃xxx.h(☃xxx.bu());
            ☃xxx.b(☃ + 0.5, ☃x, ☃xx + 0.5, 0.0F, 0.0F);
            ☃xxx.a(☃.E(new cj(☃xxx)), null);
            ☃.d(☃xxx);
            return true;
         } else {
            return false;
         }
      }
   }

   public static class s extends aql.r {
      private int o;

      public s() {
      }

      public s(cq var1, aql.v var2, Random var3) {
         super(1, ☃, ☃, 1, 1, 1);
         this.o = ☃.nextInt(3);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.k.a / 25 > 0) {
            this.a(☃, ☃, 0, 0, this.k.c[cq.a.a()]);
         }

         if (this.k.b[cq.b.a()] == null) {
            this.a(☃, ☃, 1, 4, 1, 6, 4, 6, a);
         }

         boolean ☃ = this.o != 0 && ☃.nextBoolean() && !this.k.c[cq.a.a()] && !this.k.c[cq.b.a()] && this.k.c() > 1;
         if (this.o == 0) {
            this.a(☃, ☃, 0, 1, 0, 2, 1, 2, b, b, false);
            this.a(☃, ☃, 0, 3, 0, 2, 3, 2, b, b, false);
            this.a(☃, ☃, 0, 2, 0, 0, 2, 2, a, a, false);
            this.a(☃, ☃, 1, 2, 0, 2, 2, 0, a, a, false);
            this.a(☃, e, 1, 2, 1, ☃);
            this.a(☃, ☃, 5, 1, 0, 7, 1, 2, b, b, false);
            this.a(☃, ☃, 5, 3, 0, 7, 3, 2, b, b, false);
            this.a(☃, ☃, 7, 2, 0, 7, 2, 2, a, a, false);
            this.a(☃, ☃, 5, 2, 0, 6, 2, 0, a, a, false);
            this.a(☃, e, 6, 2, 1, ☃);
            this.a(☃, ☃, 0, 1, 5, 2, 1, 7, b, b, false);
            this.a(☃, ☃, 0, 3, 5, 2, 3, 7, b, b, false);
            this.a(☃, ☃, 0, 2, 5, 0, 2, 7, a, a, false);
            this.a(☃, ☃, 1, 2, 7, 2, 2, 7, a, a, false);
            this.a(☃, e, 1, 2, 6, ☃);
            this.a(☃, ☃, 5, 1, 5, 7, 1, 7, b, b, false);
            this.a(☃, ☃, 5, 3, 5, 7, 3, 7, b, b, false);
            this.a(☃, ☃, 7, 2, 5, 7, 2, 7, a, a, false);
            this.a(☃, ☃, 5, 2, 7, 6, 2, 7, a, a, false);
            this.a(☃, e, 6, 2, 6, ☃);
            if (this.k.c[cq.d.a()]) {
               this.a(☃, ☃, 3, 3, 0, 4, 3, 0, b, b, false);
            } else {
               this.a(☃, ☃, 3, 3, 0, 4, 3, 1, b, b, false);
               this.a(☃, ☃, 3, 2, 0, 4, 2, 0, a, a, false);
               this.a(☃, ☃, 3, 1, 0, 4, 1, 1, b, b, false);
            }

            if (this.k.c[cq.c.a()]) {
               this.a(☃, ☃, 3, 3, 7, 4, 3, 7, b, b, false);
            } else {
               this.a(☃, ☃, 3, 3, 6, 4, 3, 7, b, b, false);
               this.a(☃, ☃, 3, 2, 7, 4, 2, 7, a, a, false);
               this.a(☃, ☃, 3, 1, 6, 4, 1, 7, b, b, false);
            }

            if (this.k.c[cq.e.a()]) {
               this.a(☃, ☃, 0, 3, 3, 0, 3, 4, b, b, false);
            } else {
               this.a(☃, ☃, 0, 3, 3, 1, 3, 4, b, b, false);
               this.a(☃, ☃, 0, 2, 3, 0, 2, 4, a, a, false);
               this.a(☃, ☃, 0, 1, 3, 1, 1, 4, b, b, false);
            }

            if (this.k.c[cq.f.a()]) {
               this.a(☃, ☃, 7, 3, 3, 7, 3, 4, b, b, false);
            } else {
               this.a(☃, ☃, 6, 3, 3, 7, 3, 4, b, b, false);
               this.a(☃, ☃, 7, 2, 3, 7, 2, 4, a, a, false);
               this.a(☃, ☃, 6, 1, 3, 7, 1, 4, b, b, false);
            }
         } else if (this.o == 1) {
            this.a(☃, ☃, 2, 1, 2, 2, 3, 2, b, b, false);
            this.a(☃, ☃, 2, 1, 5, 2, 3, 5, b, b, false);
            this.a(☃, ☃, 5, 1, 5, 5, 3, 5, b, b, false);
            this.a(☃, ☃, 5, 1, 2, 5, 3, 2, b, b, false);
            this.a(☃, e, 2, 2, 2, ☃);
            this.a(☃, e, 2, 2, 5, ☃);
            this.a(☃, e, 5, 2, 5, ☃);
            this.a(☃, e, 5, 2, 2, ☃);
            this.a(☃, ☃, 0, 1, 0, 1, 3, 0, b, b, false);
            this.a(☃, ☃, 0, 1, 1, 0, 3, 1, b, b, false);
            this.a(☃, ☃, 0, 1, 7, 1, 3, 7, b, b, false);
            this.a(☃, ☃, 0, 1, 6, 0, 3, 6, b, b, false);
            this.a(☃, ☃, 6, 1, 7, 7, 3, 7, b, b, false);
            this.a(☃, ☃, 7, 1, 6, 7, 3, 6, b, b, false);
            this.a(☃, ☃, 6, 1, 0, 7, 3, 0, b, b, false);
            this.a(☃, ☃, 7, 1, 1, 7, 3, 1, b, b, false);
            this.a(☃, a, 1, 2, 0, ☃);
            this.a(☃, a, 0, 2, 1, ☃);
            this.a(☃, a, 1, 2, 7, ☃);
            this.a(☃, a, 0, 2, 6, ☃);
            this.a(☃, a, 6, 2, 7, ☃);
            this.a(☃, a, 7, 2, 6, ☃);
            this.a(☃, a, 6, 2, 0, ☃);
            this.a(☃, a, 7, 2, 1, ☃);
            if (!this.k.c[cq.d.a()]) {
               this.a(☃, ☃, 1, 3, 0, 6, 3, 0, b, b, false);
               this.a(☃, ☃, 1, 2, 0, 6, 2, 0, a, a, false);
               this.a(☃, ☃, 1, 1, 0, 6, 1, 0, b, b, false);
            }

            if (!this.k.c[cq.c.a()]) {
               this.a(☃, ☃, 1, 3, 7, 6, 3, 7, b, b, false);
               this.a(☃, ☃, 1, 2, 7, 6, 2, 7, a, a, false);
               this.a(☃, ☃, 1, 1, 7, 6, 1, 7, b, b, false);
            }

            if (!this.k.c[cq.e.a()]) {
               this.a(☃, ☃, 0, 3, 1, 0, 3, 6, b, b, false);
               this.a(☃, ☃, 0, 2, 1, 0, 2, 6, a, a, false);
               this.a(☃, ☃, 0, 1, 1, 0, 1, 6, b, b, false);
            }

            if (!this.k.c[cq.f.a()]) {
               this.a(☃, ☃, 7, 3, 1, 7, 3, 6, b, b, false);
               this.a(☃, ☃, 7, 2, 1, 7, 2, 6, a, a, false);
               this.a(☃, ☃, 7, 1, 1, 7, 1, 6, b, b, false);
            }
         } else if (this.o == 2) {
            this.a(☃, ☃, 0, 1, 0, 0, 1, 7, b, b, false);
            this.a(☃, ☃, 7, 1, 0, 7, 1, 7, b, b, false);
            this.a(☃, ☃, 1, 1, 0, 6, 1, 0, b, b, false);
            this.a(☃, ☃, 1, 1, 7, 6, 1, 7, b, b, false);
            this.a(☃, ☃, 0, 2, 0, 0, 2, 7, c, c, false);
            this.a(☃, ☃, 7, 2, 0, 7, 2, 7, c, c, false);
            this.a(☃, ☃, 1, 2, 0, 6, 2, 0, c, c, false);
            this.a(☃, ☃, 1, 2, 7, 6, 2, 7, c, c, false);
            this.a(☃, ☃, 0, 3, 0, 0, 3, 7, b, b, false);
            this.a(☃, ☃, 7, 3, 0, 7, 3, 7, b, b, false);
            this.a(☃, ☃, 1, 3, 0, 6, 3, 0, b, b, false);
            this.a(☃, ☃, 1, 3, 7, 6, 3, 7, b, b, false);
            this.a(☃, ☃, 0, 1, 3, 0, 2, 4, c, c, false);
            this.a(☃, ☃, 7, 1, 3, 7, 2, 4, c, c, false);
            this.a(☃, ☃, 3, 1, 0, 4, 2, 0, c, c, false);
            this.a(☃, ☃, 3, 1, 7, 4, 2, 7, c, c, false);
            if (this.k.c[cq.d.a()]) {
               this.a(☃, ☃, 3, 1, 0, 4, 2, 0, false);
            }

            if (this.k.c[cq.c.a()]) {
               this.a(☃, ☃, 3, 1, 7, 4, 2, 7, false);
            }

            if (this.k.c[cq.e.a()]) {
               this.a(☃, ☃, 0, 1, 3, 0, 2, 4, false);
            }

            if (this.k.c[cq.f.a()]) {
               this.a(☃, ☃, 7, 1, 3, 7, 2, 4, false);
            }
         }

         if (☃) {
            this.a(☃, ☃, 3, 1, 3, 4, 1, 4, b, b, false);
            this.a(☃, ☃, 3, 2, 3, 4, 2, 4, a, a, false);
            this.a(☃, ☃, 3, 3, 3, 4, 3, 4, b, b, false);
         }

         return true;
      }
   }

   public static class t extends aql.r {
      public t() {
      }

      public t(cq var1, aql.v var2, Random var3) {
         super(1, ☃, ☃, 1, 1, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.k.a / 25 > 0) {
            this.a(☃, ☃, 0, 0, this.k.c[cq.a.a()]);
         }

         if (this.k.b[cq.b.a()] == null) {
            this.a(☃, ☃, 1, 4, 1, 6, 4, 6, a);
         }

         for (int ☃ = 1; ☃ <= 6; ☃++) {
            for (int ☃x = 1; ☃x <= 6; ☃x++) {
               if (☃.nextInt(3) != 0) {
                  int ☃xx = 2 + (☃.nextInt(4) == 0 ? 0 : 1);
                  this.a(☃, ☃, ☃, ☃xx, ☃x, ☃, 3, ☃x, afi.v.a(1), afi.v.a(1), false);
               }
            }
         }

         this.a(☃, ☃, 0, 1, 0, 0, 1, 7, b, b, false);
         this.a(☃, ☃, 7, 1, 0, 7, 1, 7, b, b, false);
         this.a(☃, ☃, 1, 1, 0, 6, 1, 0, b, b, false);
         this.a(☃, ☃, 1, 1, 7, 6, 1, 7, b, b, false);
         this.a(☃, ☃, 0, 2, 0, 0, 2, 7, c, c, false);
         this.a(☃, ☃, 7, 2, 0, 7, 2, 7, c, c, false);
         this.a(☃, ☃, 1, 2, 0, 6, 2, 0, c, c, false);
         this.a(☃, ☃, 1, 2, 7, 6, 2, 7, c, c, false);
         this.a(☃, ☃, 0, 3, 0, 0, 3, 7, b, b, false);
         this.a(☃, ☃, 7, 3, 0, 7, 3, 7, b, b, false);
         this.a(☃, ☃, 1, 3, 0, 6, 3, 0, b, b, false);
         this.a(☃, ☃, 1, 3, 7, 6, 3, 7, b, b, false);
         this.a(☃, ☃, 0, 1, 3, 0, 2, 4, c, c, false);
         this.a(☃, ☃, 7, 1, 3, 7, 2, 4, c, c, false);
         this.a(☃, ☃, 3, 1, 0, 4, 2, 0, c, c, false);
         this.a(☃, ☃, 3, 1, 7, 4, 2, 7, c, c, false);
         if (this.k.c[cq.d.a()]) {
            this.a(☃, ☃, 3, 1, 0, 4, 2, 0, false);
         }

         return true;
      }
   }

   public static class u extends aql.r {
      private int o;

      public u() {
      }

      public u(cq var1, aqe var2, int var3) {
         super(☃, ☃);
         this.o = ☃ & 1;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.o == 0) {
            for (int ☃ = 0; ☃ < 4; ☃++) {
               this.a(☃, ☃, 10 - ☃, 3 - ☃, 20 - ☃, 12 + ☃, 3 - ☃, 20, b, b, false);
            }

            this.a(☃, ☃, 7, 0, 6, 15, 0, 16, b, b, false);
            this.a(☃, ☃, 6, 0, 6, 6, 3, 20, b, b, false);
            this.a(☃, ☃, 16, 0, 6, 16, 3, 20, b, b, false);
            this.a(☃, ☃, 7, 1, 7, 7, 1, 20, b, b, false);
            this.a(☃, ☃, 15, 1, 7, 15, 1, 20, b, b, false);
            this.a(☃, ☃, 7, 1, 6, 9, 3, 6, b, b, false);
            this.a(☃, ☃, 13, 1, 6, 15, 3, 6, b, b, false);
            this.a(☃, ☃, 8, 1, 7, 9, 1, 7, b, b, false);
            this.a(☃, ☃, 13, 1, 7, 14, 1, 7, b, b, false);
            this.a(☃, ☃, 9, 0, 5, 13, 0, 5, b, b, false);
            this.a(☃, ☃, 10, 0, 7, 12, 0, 7, c, c, false);
            this.a(☃, ☃, 8, 0, 10, 8, 0, 12, c, c, false);
            this.a(☃, ☃, 14, 0, 10, 14, 0, 12, c, c, false);

            for (int ☃ = 18; ☃ >= 7; ☃ -= 3) {
               this.a(☃, e, 6, 3, ☃, ☃);
               this.a(☃, e, 16, 3, ☃, ☃);
            }

            this.a(☃, e, 10, 0, 10, ☃);
            this.a(☃, e, 12, 0, 10, ☃);
            this.a(☃, e, 10, 0, 12, ☃);
            this.a(☃, e, 12, 0, 12, ☃);
            this.a(☃, e, 8, 3, 6, ☃);
            this.a(☃, e, 14, 3, 6, ☃);
            this.a(☃, b, 4, 2, 4, ☃);
            this.a(☃, e, 4, 1, 4, ☃);
            this.a(☃, b, 4, 0, 4, ☃);
            this.a(☃, b, 18, 2, 4, ☃);
            this.a(☃, e, 18, 1, 4, ☃);
            this.a(☃, b, 18, 0, 4, ☃);
            this.a(☃, b, 4, 2, 18, ☃);
            this.a(☃, e, 4, 1, 18, ☃);
            this.a(☃, b, 4, 0, 18, ☃);
            this.a(☃, b, 18, 2, 18, ☃);
            this.a(☃, e, 18, 1, 18, ☃);
            this.a(☃, b, 18, 0, 18, ☃);
            this.a(☃, b, 9, 7, 20, ☃);
            this.a(☃, b, 13, 7, 20, ☃);
            this.a(☃, ☃, 6, 0, 21, 7, 4, 21, b, b, false);
            this.a(☃, ☃, 15, 0, 21, 16, 4, 21, b, b, false);
            this.a(☃, ☃, 11, 2, 16);
         } else if (this.o == 1) {
            this.a(☃, ☃, 9, 3, 18, 13, 3, 20, b, b, false);
            this.a(☃, ☃, 9, 0, 18, 9, 2, 18, b, b, false);
            this.a(☃, ☃, 13, 0, 18, 13, 2, 18, b, b, false);
            int ☃ = 9;
            int ☃x = 20;
            int ☃xx = 5;

            for (int ☃xxx = 0; ☃xxx < 2; ☃xxx++) {
               this.a(☃, b, ☃, ☃xx + 1, ☃x, ☃);
               this.a(☃, e, ☃, ☃xx, ☃x, ☃);
               this.a(☃, b, ☃, ☃xx - 1, ☃x, ☃);
               ☃ = 13;
            }

            this.a(☃, ☃, 7, 3, 7, 15, 3, 14, b, b, false);
            int var10 = 10;

            for (int ☃xxx = 0; ☃xxx < 2; ☃xxx++) {
               this.a(☃, ☃, var10, 0, 10, var10, 6, 10, b, b, false);
               this.a(☃, ☃, var10, 0, 12, var10, 6, 12, b, b, false);
               this.a(☃, e, var10, 0, 10, ☃);
               this.a(☃, e, var10, 0, 12, ☃);
               this.a(☃, e, var10, 4, 10, ☃);
               this.a(☃, e, var10, 4, 12, ☃);
               var10 = 12;
            }

            var10 = 8;

            for (int ☃xxx = 0; ☃xxx < 2; ☃xxx++) {
               this.a(☃, ☃, var10, 0, 7, var10, 2, 7, b, b, false);
               this.a(☃, ☃, var10, 0, 14, var10, 2, 14, b, b, false);
               var10 = 14;
            }

            this.a(☃, ☃, 8, 3, 8, 8, 3, 13, c, c, false);
            this.a(☃, ☃, 14, 3, 8, 14, 3, 13, c, c, false);
            this.a(☃, ☃, 11, 5, 13);
         }

         return true;
      }
   }

   static class v {
      int a;
      aql.v[] b = new aql.v[6];
      boolean[] c = new boolean[6];
      boolean d;
      boolean e;
      int f;

      public v(int var1) {
         this.a = ☃;
      }

      public void a(cq var1, aql.v var2) {
         this.b[☃.a()] = ☃;
         ☃.b[☃.d().a()] = this;
      }

      public void a() {
         for (int ☃ = 0; ☃ < 6; ☃++) {
            this.c[☃] = this.b[☃] != null;
         }
      }

      public boolean a(int var1) {
         if (this.e) {
            return true;
         } else {
            this.f = ☃;

            for (int ☃ = 0; ☃ < 6; ☃++) {
               if (this.b[☃] != null && this.c[☃] && this.b[☃].f != ☃ && this.b[☃].a(☃)) {
                  return true;
               }
            }

            return false;
         }
      }

      public boolean b() {
         return this.a >= 75;
      }

      public int c() {
         int ☃ = 0;

         for (int ☃x = 0; ☃x < 6; ☃x++) {
            if (this.c[☃x]) {
               ☃++;
            }
         }

         return ☃;
      }
   }
}
