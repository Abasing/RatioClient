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
         return snowman.c[cq.f.a()] && !snowman.b[cq.f.a()].d;
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         snowman.d = true;
         snowman.b[cq.f.a()].d = true;
         return new aql.k(snowman, snowman, snowman);
      }
   }

   static class b implements aql.i {
      private b() {
      }

      @Override
      public boolean a(aql.v var1) {
         if (snowman.c[cq.f.a()] && !snowman.b[cq.f.a()].d && snowman.c[cq.b.a()] && !snowman.b[cq.b.a()].d) {
            aql.v snowman = snowman.b[cq.f.a()];
            return snowman.c[cq.b.a()] && !snowman.b[cq.b.a()].d;
         } else {
            return false;
         }
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         snowman.d = true;
         snowman.b[cq.f.a()].d = true;
         snowman.b[cq.b.a()].d = true;
         snowman.b[cq.f.a()].b[cq.b.a()].d = true;
         return new aql.l(snowman, snowman, snowman);
      }
   }

   static class c implements aql.i {
      private c() {
      }

      @Override
      public boolean a(aql.v var1) {
         return snowman.c[cq.b.a()] && !snowman.b[cq.b.a()].d;
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         snowman.d = true;
         snowman.b[cq.b.a()].d = true;
         return new aql.m(snowman, snowman, snowman);
      }
   }

   static class d implements aql.i {
      private d() {
      }

      @Override
      public boolean a(aql.v var1) {
         if (snowman.c[cq.c.a()] && !snowman.b[cq.c.a()].d && snowman.c[cq.b.a()] && !snowman.b[cq.b.a()].d) {
            aql.v snowman = snowman.b[cq.c.a()];
            return snowman.c[cq.b.a()] && !snowman.b[cq.b.a()].d;
         } else {
            return false;
         }
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         snowman.d = true;
         snowman.b[cq.c.a()].d = true;
         snowman.b[cq.b.a()].d = true;
         snowman.b[cq.c.a()].b[cq.b.a()].d = true;
         return new aql.n(snowman, snowman, snowman);
      }
   }

   static class e implements aql.i {
      private e() {
      }

      @Override
      public boolean a(aql.v var1) {
         return snowman.c[cq.c.a()] && !snowman.b[cq.c.a()].d;
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         aql.v snowman = snowman;
         if (!snowman.c[cq.c.a()] || snowman.b[cq.c.a()].d) {
            snowman = snowman.b[cq.d.a()];
         }

         snowman.d = true;
         snowman.b[cq.c.a()].d = true;
         return new aql.o(snowman, snowman, snowman);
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
         snowman.d = true;
         return new aql.s(snowman, snowman, snowman);
      }
   }

   static class g implements aql.i {
      private g() {
      }

      @Override
      public boolean a(aql.v var1) {
         return !snowman.c[cq.e.a()] && !snowman.c[cq.f.a()] && !snowman.c[cq.c.a()] && !snowman.c[cq.d.a()] && !snowman.c[cq.b.a()];
      }

      @Override
      public aql.r a(cq var1, aql.v var2, Random var3) {
         snowman.d = true;
         return new aql.t(snowman, snowman, snowman);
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
         this.m = snowman;
         switch (this.m) {
            case c:
            case d:
               this.l = new aqe(snowman, 39, snowman, snowman + 58 - 1, 61, snowman + 58 - 1);
               break;
            default:
               this.l = new aqe(snowman, 39, snowman, snowman + 58 - 1, 61, snowman + 58 - 1);
         }

         List<aql.v> snowman = this.a(snowman);
         this.o.d = true;
         this.q.add(new aql.p(this.m, this.o));
         this.q.add(new aql.j(this.m, this.p, snowman));
         List<aql.i> snowmanx = Lists.newArrayList();
         snowmanx.add(new aql.b());
         snowmanx.add(new aql.d());
         snowmanx.add(new aql.e());
         snowmanx.add(new aql.a());
         snowmanx.add(new aql.c());
         snowmanx.add(new aql.g());
         snowmanx.add(new aql.f());

         for (aql.v snowmanxx : snowman) {
            if (!snowmanxx.d && !snowmanxx.b()) {
               for (aql.i snowmanxxx : snowmanx) {
                  if (snowmanxxx.a(snowmanxx)) {
                     this.q.add(snowmanxxx.a(this.m, snowmanxx, snowman));
                     break;
                  }
               }
            }
         }

         int snowmanxxxx = this.l.b;
         int snowmanxxxxx = this.a(9, 22);
         int snowmanxxxxxx = this.b(9, 22);

         for (aql.r snowmanxxxxxxx : this.q) {
            snowmanxxxxxxx.c().a(snowmanxxxxx, snowmanxxxx, snowmanxxxxxx);
         }

         aqe snowmanxxxxxxx = aqe.a(this.a(1, 1), this.d(1), this.b(1, 1), this.a(23, 21), this.d(8), this.b(23, 21));
         aqe snowmanxxxxxxxx = aqe.a(this.a(34, 1), this.d(1), this.b(34, 1), this.a(56, 21), this.d(8), this.b(56, 21));
         aqe snowmanxxxxxxxxx = aqe.a(this.a(22, 22), this.d(13), this.b(22, 22), this.a(35, 35), this.d(17), this.b(35, 35));
         int snowmanxxxxxxxxxx = snowman.nextInt();
         this.q.add(new aql.u(this.m, snowmanxxxxxxx, snowmanxxxxxxxxxx++));
         this.q.add(new aql.u(this.m, snowmanxxxxxxxx, snowmanxxxxxxxxxx++));
         this.q.add(new aql.q(this.m, snowmanxxxxxxxxx));
      }

      private List<aql.v> a(Random var1) {
         aql.v[] snowman = new aql.v[75];

         for (int snowmanx = 0; snowmanx < 5; snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < 4; snowmanxx++) {
               int snowmanxxx = 0;
               int snowmanxxxx = b(snowmanx, snowmanxxx, snowmanxx);
               snowman[snowmanxxxx] = new aql.v(snowmanxxxx);
            }
         }

         for (int snowmanx = 0; snowmanx < 5; snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < 4; snowmanxx++) {
               int snowmanxxx = 1;
               int snowmanxxxx = b(snowmanx, snowmanxxx, snowmanxx);
               snowman[snowmanxxxx] = new aql.v(snowmanxxxx);
            }
         }

         for (int snowmanx = 1; snowmanx < 4; snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < 2; snowmanxx++) {
               int snowmanxxx = 2;
               int snowmanxxxx = b(snowmanx, snowmanxxx, snowmanxx);
               snowman[snowmanxxxx] = new aql.v(snowmanxxxx);
            }
         }

         this.o = snowman[g];

         for (int snowmanx = 0; snowmanx < 5; snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < 5; snowmanxx++) {
               for (int snowmanxxx = 0; snowmanxxx < 3; snowmanxxx++) {
                  int snowmanxxxx = b(snowmanx, snowmanxxx, snowmanxx);
                  if (snowman[snowmanxxxx] != null) {
                     for (cq snowmanxxxxx : cq.values()) {
                        int snowmanxxxxxx = snowmanx + snowmanxxxxx.g();
                        int snowmanxxxxxxx = snowmanxxx + snowmanxxxxx.h();
                        int snowmanxxxxxxxx = snowmanxx + snowmanxxxxx.i();
                        if (snowmanxxxxxx >= 0 && snowmanxxxxxx < 5 && snowmanxxxxxxxx >= 0 && snowmanxxxxxxxx < 5 && snowmanxxxxxxx >= 0 && snowmanxxxxxxx < 3) {
                           int snowmanxxxxxxxxx = b(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx);
                           if (snowman[snowmanxxxxxxxxx] != null) {
                              if (snowmanxxxxxxxx != snowmanxx) {
                                 snowman[snowmanxxxx].a(snowmanxxxxx.d(), snowman[snowmanxxxxxxxxx]);
                              } else {
                                 snowman[snowmanxxxx].a(snowmanxxxxx, snowman[snowmanxxxxxxxxx]);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         aql.v snowmanx;
         snowman[h].a(cq.b, snowmanx = new aql.v(1003));
         aql.v snowmanxx;
         snowman[i].a(cq.d, snowmanxx = new aql.v(1001));
         aql.v snowmanxxxx;
         snowman[j].a(cq.d, snowmanxxxx = new aql.v(1002));
         snowmanx.d = true;
         snowmanxx.d = true;
         snowmanxxxx.d = true;
         this.o.e = true;
         this.p = snowman[b(snowman.nextInt(4), 0, 2)];
         this.p.d = true;
         this.p.b[cq.f.a()].d = true;
         this.p.b[cq.c.a()].d = true;
         this.p.b[cq.f.a()].b[cq.c.a()].d = true;
         this.p.b[cq.b.a()].d = true;
         this.p.b[cq.f.a()].b[cq.b.a()].d = true;
         this.p.b[cq.c.a()].b[cq.b.a()].d = true;
         this.p.b[cq.f.a()].b[cq.c.a()].b[cq.b.a()].d = true;
         List<aql.v> snowmanxxxxxx = Lists.newArrayList();

         for (aql.v snowmanxxxxxxx : snowman) {
            if (snowmanxxxxxxx != null) {
               snowmanxxxxxxx.a();
               snowmanxxxxxx.add(snowmanxxxxxxx);
            }
         }

         snowmanx.a();
         Collections.shuffle(snowmanxxxxxx, snowman);
         int snowmanxxxxxxxx = 1;

         for (aql.v snowmanxxxxxxxxx : snowmanxxxxxx) {
            int snowmanxxxxxxxxxx = 0;
            int snowmanxxxxxxxxxxx = 0;

            while (snowmanxxxxxxxxxx < 2 && snowmanxxxxxxxxxxx < 5) {
               snowmanxxxxxxxxxxx++;
               int snowmanxxxxxxxxxxxx = snowman.nextInt(6);
               if (snowmanxxxxxxxxx.c[snowmanxxxxxxxxxxxx]) {
                  int snowmanxxxxxxxxxxxxx = cq.a(snowmanxxxxxxxxxxxx).d().a();
                  snowmanxxxxxxxxx.c[snowmanxxxxxxxxxxxx] = false;
                  snowmanxxxxxxxxx.b[snowmanxxxxxxxxxxxx].c[snowmanxxxxxxxxxxxxx] = false;
                  if (snowmanxxxxxxxxx.a(snowmanxxxxxxxx++) && snowmanxxxxxxxxx.b[snowmanxxxxxxxxxxxx].a(snowmanxxxxxxxx++)) {
                     snowmanxxxxxxxxxx++;
                  } else {
                     snowmanxxxxxxxxx.c[snowmanxxxxxxxxxxxx] = true;
                     snowmanxxxxxxxxx.b[snowmanxxxxxxxxxxxx].c[snowmanxxxxxxxxxxxxx] = true;
                  }
               }
            }
         }

         snowmanxxxxxx.add(snowmanx);
         snowmanxxxxxx.add(snowmanxx);
         snowmanxxxxxx.add(snowmanxxxx);
         return snowmanxxxxxx;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         int snowman = Math.max(snowman.F(), 64) - this.l.b;
         this.a(snowman, snowman, 0, 0, 0, 58, snowman, 58, false);
         this.a(false, 0, snowman, snowman, snowman);
         this.a(true, 33, snowman, snowman, snowman);
         this.b(snowman, snowman, snowman);
         this.c(snowman, snowman, snowman);
         this.d(snowman, snowman, snowman);
         this.e(snowman, snowman, snowman);
         this.f(snowman, snowman, snowman);
         this.g(snowman, snowman, snowman);

         for (int snowmanx = 0; snowmanx < 7; snowmanx++) {
            int snowmanxx = 0;

            while (snowmanxx < 7) {
               if (snowmanxx == 0 && snowmanx == 3) {
                  snowmanxx = 6;
               }

               int snowmanxxx = snowmanx * 9;
               int snowmanxxxx = snowmanxx * 9;

               for (int snowmanxxxxx = 0; snowmanxxxxx < 4; snowmanxxxxx++) {
                  for (int snowmanxxxxxx = 0; snowmanxxxxxx < 4; snowmanxxxxxx++) {
                     this.a(snowman, b, snowmanxxx + snowmanxxxxx, 0, snowmanxxxx + snowmanxxxxxx, snowman);
                     this.b(snowman, b, snowmanxxx + snowmanxxxxx, -1, snowmanxxxx + snowmanxxxxxx, snowman);
                  }
               }

               if (snowmanx != 0 && snowmanx != 6) {
                  snowmanxx += 6;
               } else {
                  snowmanxx++;
               }
            }
         }

         for (int snowmanx = 0; snowmanx < 5; snowmanx++) {
            this.a(snowman, snowman, -1 - snowmanx, 0 + snowmanx * 2, -1 - snowmanx, -1 - snowmanx, 23, 58 + snowmanx, false);
            this.a(snowman, snowman, 58 + snowmanx, 0 + snowmanx * 2, -1 - snowmanx, 58 + snowmanx, 23, 58 + snowmanx, false);
            this.a(snowman, snowman, 0 - snowmanx, 0 + snowmanx * 2, -1 - snowmanx, 57 + snowmanx, 23, -1 - snowmanx, false);
            this.a(snowman, snowman, 0 - snowmanx, 0 + snowmanx * 2, 58 + snowmanx, 57 + snowmanx, 23, 58 + snowmanx, false);
         }

         for (aql.r snowmanx : this.q) {
            if (snowmanx.c().a(snowman)) {
               snowmanx.a(snowman, snowman, snowman);
            }
         }

         return true;
      }

      private void a(boolean var1, int var2, adm var3, Random var4, aqe var5) {
         int snowman = 24;
         if (this.a(snowman, snowman, 0, snowman + 23, 20)) {
            this.a(snowman, snowman, snowman + 0, 0, 0, snowman + 24, 0, 20, a, a, false);
            this.a(snowman, snowman, snowman + 0, 1, 0, snowman + 24, 10, 20, false);

            for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
               this.a(snowman, snowman, snowman + snowmanx, snowmanx + 1, snowmanx, snowman + snowmanx, snowmanx + 1, 20, b, b, false);
               this.a(snowman, snowman, snowman + snowmanx + 7, snowmanx + 5, snowmanx + 7, snowman + snowmanx + 7, snowmanx + 5, 20, b, b, false);
               this.a(snowman, snowman, snowman + 17 - snowmanx, snowmanx + 5, snowmanx + 7, snowman + 17 - snowmanx, snowmanx + 5, 20, b, b, false);
               this.a(snowman, snowman, snowman + 24 - snowmanx, snowmanx + 1, snowmanx, snowman + 24 - snowmanx, snowmanx + 1, 20, b, b, false);
               this.a(snowman, snowman, snowman + snowmanx + 1, snowmanx + 1, snowmanx, snowman + 23 - snowmanx, snowmanx + 1, snowmanx, b, b, false);
               this.a(snowman, snowman, snowman + snowmanx + 8, snowmanx + 5, snowmanx + 7, snowman + 16 - snowmanx, snowmanx + 5, snowmanx + 7, b, b, false);
            }

            this.a(snowman, snowman, snowman + 4, 4, 4, snowman + 6, 4, 20, a, a, false);
            this.a(snowman, snowman, snowman + 7, 4, 4, snowman + 17, 4, 6, a, a, false);
            this.a(snowman, snowman, snowman + 18, 4, 4, snowman + 20, 4, 20, a, a, false);
            this.a(snowman, snowman, snowman + 11, 8, 11, snowman + 13, 8, 20, a, a, false);
            this.a(snowman, d, snowman + 12, 9, 12, snowman);
            this.a(snowman, d, snowman + 12, 9, 15, snowman);
            this.a(snowman, d, snowman + 12, 9, 18, snowman);
            int snowmanx = snowman ? snowman + 19 : snowman + 5;
            int snowmanxx = snowman ? snowman + 5 : snowman + 19;

            for (int snowmanxxx = 20; snowmanxxx >= 5; snowmanxxx -= 3) {
               this.a(snowman, d, snowmanx, 5, snowmanxxx, snowman);
            }

            for (int snowmanxxx = 19; snowmanxxx >= 7; snowmanxxx -= 3) {
               this.a(snowman, d, snowmanxx, 5, snowmanxxx, snowman);
            }

            for (int snowmanxxx = 0; snowmanxxx < 4; snowmanxxx++) {
               int snowmanxxxx = snowman ? snowman + (24 - (17 - snowmanxxx * 3)) : snowman + 17 - snowmanxxx * 3;
               this.a(snowman, d, snowmanxxxx, 5, 5, snowman);
            }

            this.a(snowman, d, snowmanxx, 5, 5, snowman);
            this.a(snowman, snowman, snowman + 11, 1, 12, snowman + 13, 7, 12, a, a, false);
            this.a(snowman, snowman, snowman + 12, 1, 11, snowman + 12, 7, 13, a, a, false);
         }
      }

      private void b(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, 22, 5, 35, 17)) {
            this.a(snowman, snowman, 25, 0, 0, 32, 8, 20, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, 24, 2, 5 + snowman * 4, 24, 4, 5 + snowman * 4, b, b, false);
               this.a(snowman, snowman, 22, 4, 5 + snowman * 4, 23, 4, 5 + snowman * 4, b, b, false);
               this.a(snowman, b, 25, 5, 5 + snowman * 4, snowman);
               this.a(snowman, b, 26, 6, 5 + snowman * 4, snowman);
               this.a(snowman, e, 26, 5, 5 + snowman * 4, snowman);
               this.a(snowman, snowman, 33, 2, 5 + snowman * 4, 33, 4, 5 + snowman * 4, b, b, false);
               this.a(snowman, snowman, 34, 4, 5 + snowman * 4, 35, 4, 5 + snowman * 4, b, b, false);
               this.a(snowman, b, 32, 5, 5 + snowman * 4, snowman);
               this.a(snowman, b, 31, 6, 5 + snowman * 4, snowman);
               this.a(snowman, e, 31, 5, 5 + snowman * 4, snowman);
               this.a(snowman, snowman, 27, 6, 5 + snowman * 4, 30, 6, 5 + snowman * 4, a, a, false);
            }
         }
      }

      private void c(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, 15, 20, 42, 21)) {
            this.a(snowman, snowman, 15, 0, 21, 42, 0, 21, a, a, false);
            this.a(snowman, snowman, 26, 1, 21, 31, 3, 21, false);
            this.a(snowman, snowman, 21, 12, 21, 36, 12, 21, a, a, false);
            this.a(snowman, snowman, 17, 11, 21, 40, 11, 21, a, a, false);
            this.a(snowman, snowman, 16, 10, 21, 41, 10, 21, a, a, false);
            this.a(snowman, snowman, 15, 7, 21, 42, 9, 21, a, a, false);
            this.a(snowman, snowman, 16, 6, 21, 41, 6, 21, a, a, false);
            this.a(snowman, snowman, 17, 5, 21, 40, 5, 21, a, a, false);
            this.a(snowman, snowman, 21, 4, 21, 36, 4, 21, a, a, false);
            this.a(snowman, snowman, 22, 3, 21, 26, 3, 21, a, a, false);
            this.a(snowman, snowman, 31, 3, 21, 35, 3, 21, a, a, false);
            this.a(snowman, snowman, 23, 2, 21, 25, 2, 21, a, a, false);
            this.a(snowman, snowman, 32, 2, 21, 34, 2, 21, a, a, false);
            this.a(snowman, snowman, 28, 4, 20, 29, 4, 21, b, b, false);
            this.a(snowman, b, 27, 3, 21, snowman);
            this.a(snowman, b, 30, 3, 21, snowman);
            this.a(snowman, b, 26, 2, 21, snowman);
            this.a(snowman, b, 31, 2, 21, snowman);
            this.a(snowman, b, 25, 1, 21, snowman);
            this.a(snowman, b, 32, 1, 21, snowman);

            for (int snowman = 0; snowman < 7; snowman++) {
               this.a(snowman, c, 28 - snowman, 6 + snowman, 21, snowman);
               this.a(snowman, c, 29 + snowman, 6 + snowman, 21, snowman);
            }

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, c, 28 - snowman, 9 + snowman, 21, snowman);
               this.a(snowman, c, 29 + snowman, 9 + snowman, 21, snowman);
            }

            this.a(snowman, c, 28, 12, 21, snowman);
            this.a(snowman, c, 29, 12, 21, snowman);

            for (int snowman = 0; snowman < 3; snowman++) {
               this.a(snowman, c, 22 - snowman * 2, 8, 21, snowman);
               this.a(snowman, c, 22 - snowman * 2, 9, 21, snowman);
               this.a(snowman, c, 35 + snowman * 2, 8, 21, snowman);
               this.a(snowman, c, 35 + snowman * 2, 9, 21, snowman);
            }

            this.a(snowman, snowman, 15, 13, 21, 42, 15, 21, false);
            this.a(snowman, snowman, 15, 1, 21, 15, 6, 21, false);
            this.a(snowman, snowman, 16, 1, 21, 16, 5, 21, false);
            this.a(snowman, snowman, 17, 1, 21, 20, 4, 21, false);
            this.a(snowman, snowman, 21, 1, 21, 21, 3, 21, false);
            this.a(snowman, snowman, 22, 1, 21, 22, 2, 21, false);
            this.a(snowman, snowman, 23, 1, 21, 24, 1, 21, false);
            this.a(snowman, snowman, 42, 1, 21, 42, 6, 21, false);
            this.a(snowman, snowman, 41, 1, 21, 41, 5, 21, false);
            this.a(snowman, snowman, 37, 1, 21, 40, 4, 21, false);
            this.a(snowman, snowman, 36, 1, 21, 36, 3, 21, false);
            this.a(snowman, snowman, 33, 1, 21, 34, 1, 21, false);
            this.a(snowman, snowman, 35, 1, 21, 35, 2, 21, false);
         }
      }

      private void d(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, 21, 21, 36, 36)) {
            this.a(snowman, snowman, 21, 0, 22, 36, 0, 36, a, a, false);
            this.a(snowman, snowman, 21, 1, 22, 36, 23, 36, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, 21 + snowman, 13 + snowman, 21 + snowman, 36 - snowman, 13 + snowman, 21 + snowman, b, b, false);
               this.a(snowman, snowman, 21 + snowman, 13 + snowman, 36 - snowman, 36 - snowman, 13 + snowman, 36 - snowman, b, b, false);
               this.a(snowman, snowman, 21 + snowman, 13 + snowman, 22 + snowman, 21 + snowman, 13 + snowman, 35 - snowman, b, b, false);
               this.a(snowman, snowman, 36 - snowman, 13 + snowman, 22 + snowman, 36 - snowman, 13 + snowman, 35 - snowman, b, b, false);
            }

            this.a(snowman, snowman, 25, 16, 25, 32, 16, 32, a, a, false);
            this.a(snowman, snowman, 25, 17, 25, 25, 19, 25, b, b, false);
            this.a(snowman, snowman, 32, 17, 25, 32, 19, 25, b, b, false);
            this.a(snowman, snowman, 25, 17, 32, 25, 19, 32, b, b, false);
            this.a(snowman, snowman, 32, 17, 32, 32, 19, 32, b, b, false);
            this.a(snowman, b, 26, 20, 26, snowman);
            this.a(snowman, b, 27, 21, 27, snowman);
            this.a(snowman, e, 27, 20, 27, snowman);
            this.a(snowman, b, 26, 20, 31, snowman);
            this.a(snowman, b, 27, 21, 30, snowman);
            this.a(snowman, e, 27, 20, 30, snowman);
            this.a(snowman, b, 31, 20, 31, snowman);
            this.a(snowman, b, 30, 21, 30, snowman);
            this.a(snowman, e, 30, 20, 30, snowman);
            this.a(snowman, b, 31, 20, 26, snowman);
            this.a(snowman, b, 30, 21, 27, snowman);
            this.a(snowman, e, 30, 20, 27, snowman);
            this.a(snowman, snowman, 28, 21, 27, 29, 21, 27, a, a, false);
            this.a(snowman, snowman, 27, 21, 28, 27, 21, 29, a, a, false);
            this.a(snowman, snowman, 28, 21, 30, 29, 21, 30, a, a, false);
            this.a(snowman, snowman, 30, 21, 28, 30, 21, 29, a, a, false);
         }
      }

      private void e(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, 0, 21, 6, 58)) {
            this.a(snowman, snowman, 0, 0, 21, 6, 0, 57, a, a, false);
            this.a(snowman, snowman, 0, 1, 21, 6, 7, 57, false);
            this.a(snowman, snowman, 4, 4, 21, 6, 4, 53, a, a, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, snowman, snowman + 1, 21, snowman, snowman + 1, 57 - snowman, b, b, false);
            }

            for (int snowman = 23; snowman < 53; snowman += 3) {
               this.a(snowman, d, 5, 5, snowman, snowman);
            }

            this.a(snowman, d, 5, 5, 52, snowman);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, snowman, snowman + 1, 21, snowman, snowman + 1, 57 - snowman, b, b, false);
            }

            this.a(snowman, snowman, 4, 1, 52, 6, 3, 52, a, a, false);
            this.a(snowman, snowman, 5, 1, 51, 5, 3, 53, a, a, false);
         }

         if (this.a(snowman, 51, 21, 58, 58)) {
            this.a(snowman, snowman, 51, 0, 21, 57, 0, 57, a, a, false);
            this.a(snowman, snowman, 51, 1, 21, 57, 7, 57, false);
            this.a(snowman, snowman, 51, 4, 21, 53, 4, 53, a, a, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, 57 - snowman, snowman + 1, 21, 57 - snowman, snowman + 1, 57 - snowman, b, b, false);
            }

            for (int snowman = 23; snowman < 53; snowman += 3) {
               this.a(snowman, d, 52, 5, snowman, snowman);
            }

            this.a(snowman, d, 52, 5, 52, snowman);
            this.a(snowman, snowman, 51, 1, 52, 53, 3, 52, a, a, false);
            this.a(snowman, snowman, 52, 1, 51, 52, 3, 53, a, a, false);
         }

         if (this.a(snowman, 0, 51, 57, 57)) {
            this.a(snowman, snowman, 7, 0, 51, 50, 0, 57, a, a, false);
            this.a(snowman, snowman, 7, 1, 51, 50, 10, 57, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, snowman + 1, snowman + 1, 57 - snowman, 56 - snowman, snowman + 1, 57 - snowman, b, b, false);
            }
         }
      }

      private void f(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, 7, 21, 13, 50)) {
            this.a(snowman, snowman, 7, 0, 21, 13, 0, 50, a, a, false);
            this.a(snowman, snowman, 7, 1, 21, 13, 10, 50, false);
            this.a(snowman, snowman, 11, 8, 21, 13, 8, 53, a, a, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, snowman + 7, snowman + 5, 21, snowman + 7, snowman + 5, 54, b, b, false);
            }

            for (int snowman = 21; snowman <= 45; snowman += 3) {
               this.a(snowman, d, 12, 9, snowman, snowman);
            }
         }

         if (this.a(snowman, 44, 21, 50, 54)) {
            this.a(snowman, snowman, 44, 0, 21, 50, 0, 50, a, a, false);
            this.a(snowman, snowman, 44, 1, 21, 50, 10, 50, false);
            this.a(snowman, snowman, 44, 8, 21, 46, 8, 53, a, a, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, 50 - snowman, snowman + 5, 21, 50 - snowman, snowman + 5, 54, b, b, false);
            }

            for (int snowman = 21; snowman <= 45; snowman += 3) {
               this.a(snowman, d, 45, 9, snowman, snowman);
            }
         }

         if (this.a(snowman, 8, 44, 49, 54)) {
            this.a(snowman, snowman, 14, 0, 44, 43, 0, 50, a, a, false);
            this.a(snowman, snowman, 14, 1, 44, 43, 10, 50, false);

            for (int snowman = 12; snowman <= 45; snowman += 3) {
               this.a(snowman, d, snowman, 9, 45, snowman);
               this.a(snowman, d, snowman, 9, 52, snowman);
               if (snowman == 12 || snowman == 18 || snowman == 24 || snowman == 33 || snowman == 39 || snowman == 45) {
                  this.a(snowman, d, snowman, 9, 47, snowman);
                  this.a(snowman, d, snowman, 9, 50, snowman);
                  this.a(snowman, d, snowman, 10, 45, snowman);
                  this.a(snowman, d, snowman, 10, 46, snowman);
                  this.a(snowman, d, snowman, 10, 51, snowman);
                  this.a(snowman, d, snowman, 10, 52, snowman);
                  this.a(snowman, d, snowman, 11, 47, snowman);
                  this.a(snowman, d, snowman, 11, 50, snowman);
                  this.a(snowman, d, snowman, 12, 48, snowman);
                  this.a(snowman, d, snowman, 12, 49, snowman);
               }
            }

            for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
               this.a(snowman, snowman, 8 + snowmanx, 5 + snowmanx, 54, 49 - snowmanx, 5 + snowmanx, 54, a, a, false);
            }

            this.a(snowman, snowman, 11, 8, 54, 46, 8, 54, b, b, false);
            this.a(snowman, snowman, 14, 8, 44, 43, 8, 53, a, a, false);
         }
      }

      private void g(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, 14, 21, 20, 43)) {
            this.a(snowman, snowman, 14, 0, 21, 20, 0, 43, a, a, false);
            this.a(snowman, snowman, 14, 1, 22, 20, 14, 43, false);
            this.a(snowman, snowman, 18, 12, 22, 20, 12, 39, a, a, false);
            this.a(snowman, snowman, 18, 12, 21, 20, 12, 21, b, b, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, snowman + 14, snowman + 9, 21, snowman + 14, snowman + 9, 43 - snowman, b, b, false);
            }

            for (int snowman = 23; snowman <= 39; snowman += 3) {
               this.a(snowman, d, 19, 13, snowman, snowman);
            }
         }

         if (this.a(snowman, 37, 21, 43, 43)) {
            this.a(snowman, snowman, 37, 0, 21, 43, 0, 43, a, a, false);
            this.a(snowman, snowman, 37, 1, 22, 43, 14, 43, false);
            this.a(snowman, snowman, 37, 12, 22, 39, 12, 39, a, a, false);
            this.a(snowman, snowman, 37, 12, 21, 39, 12, 21, b, b, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, 43 - snowman, snowman + 9, 21, 43 - snowman, snowman + 9, 43 - snowman, b, b, false);
            }

            for (int snowman = 23; snowman <= 39; snowman += 3) {
               this.a(snowman, d, 38, 13, snowman, snowman);
            }
         }

         if (this.a(snowman, 15, 37, 42, 43)) {
            this.a(snowman, snowman, 21, 0, 37, 36, 0, 43, a, a, false);
            this.a(snowman, snowman, 21, 1, 37, 36, 14, 43, false);
            this.a(snowman, snowman, 21, 12, 37, 36, 12, 39, a, a, false);

            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, 15 + snowman, snowman + 9, 43 - snowman, 42 - snowman, snowman + 9, 43 - snowman, b, b, false);
            }

            for (int snowman = 21; snowman <= 36; snowman += 3) {
               this.a(snowman, d, snowman, 13, 38, snowman);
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
         super(1, snowman, snowman, 2, 2, 2);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 1, 8, 0, 14, 8, 14, a);
         int snowman = 7;
         alz snowmanx = b;
         this.a(snowman, snowman, 0, snowman, 0, 0, snowman, 15, snowmanx, snowmanx, false);
         this.a(snowman, snowman, 15, snowman, 0, 15, snowman, 15, snowmanx, snowmanx, false);
         this.a(snowman, snowman, 1, snowman, 0, 15, snowman, 0, snowmanx, snowmanx, false);
         this.a(snowman, snowman, 1, snowman, 15, 14, snowman, 15, snowmanx, snowmanx, false);

         for (int snowmanxx = 1; snowmanxx <= 6; snowmanxx++) {
            snowmanx = b;
            if (snowmanxx == 2 || snowmanxx == 6) {
               snowmanx = a;
            }

            for (int snowmanxxx = 0; snowmanxxx <= 15; snowmanxxx += 15) {
               this.a(snowman, snowman, snowmanxxx, snowmanxx, 0, snowmanxxx, snowmanxx, 1, snowmanx, snowmanx, false);
               this.a(snowman, snowman, snowmanxxx, snowmanxx, 6, snowmanxxx, snowmanxx, 9, snowmanx, snowmanx, false);
               this.a(snowman, snowman, snowmanxxx, snowmanxx, 14, snowmanxxx, snowmanxx, 15, snowmanx, snowmanx, false);
            }

            this.a(snowman, snowman, 1, snowmanxx, 0, 1, snowmanxx, 0, snowmanx, snowmanx, false);
            this.a(snowman, snowman, 6, snowmanxx, 0, 9, snowmanxx, 0, snowmanx, snowmanx, false);
            this.a(snowman, snowman, 14, snowmanxx, 0, 14, snowmanxx, 0, snowmanx, snowmanx, false);
            this.a(snowman, snowman, 1, snowmanxx, 15, 14, snowmanxx, 15, snowmanx, snowmanx, false);
         }

         this.a(snowman, snowman, 6, 3, 6, 9, 6, 9, c, c, false);
         this.a(snowman, snowman, 7, 4, 7, 8, 5, 8, afi.R.Q(), afi.R.Q(), false);

         for (int snowmanxx = 3; snowmanxx <= 6; snowmanxx += 3) {
            for (int snowmanxxx = 6; snowmanxxx <= 9; snowmanxxx += 3) {
               this.a(snowman, e, snowmanxxx, snowmanxx, 6, snowman);
               this.a(snowman, e, snowmanxxx, snowmanxx, 9, snowman);
            }
         }

         this.a(snowman, snowman, 5, 1, 6, 5, 2, 6, b, b, false);
         this.a(snowman, snowman, 5, 1, 9, 5, 2, 9, b, b, false);
         this.a(snowman, snowman, 10, 1, 6, 10, 2, 6, b, b, false);
         this.a(snowman, snowman, 10, 1, 9, 10, 2, 9, b, b, false);
         this.a(snowman, snowman, 6, 1, 5, 6, 2, 5, b, b, false);
         this.a(snowman, snowman, 9, 1, 5, 9, 2, 5, b, b, false);
         this.a(snowman, snowman, 6, 1, 10, 6, 2, 10, b, b, false);
         this.a(snowman, snowman, 9, 1, 10, 9, 2, 10, b, b, false);
         this.a(snowman, snowman, 5, 2, 5, 5, 6, 5, b, b, false);
         this.a(snowman, snowman, 5, 2, 10, 5, 6, 10, b, b, false);
         this.a(snowman, snowman, 10, 2, 5, 10, 6, 5, b, b, false);
         this.a(snowman, snowman, 10, 2, 10, 10, 6, 10, b, b, false);
         this.a(snowman, snowman, 5, 7, 1, 5, 7, 6, b, b, false);
         this.a(snowman, snowman, 10, 7, 1, 10, 7, 6, b, b, false);
         this.a(snowman, snowman, 5, 7, 9, 5, 7, 14, b, b, false);
         this.a(snowman, snowman, 10, 7, 9, 10, 7, 14, b, b, false);
         this.a(snowman, snowman, 1, 7, 5, 6, 7, 5, b, b, false);
         this.a(snowman, snowman, 1, 7, 10, 6, 7, 10, b, b, false);
         this.a(snowman, snowman, 9, 7, 5, 14, 7, 5, b, b, false);
         this.a(snowman, snowman, 9, 7, 10, 14, 7, 10, b, b, false);
         this.a(snowman, snowman, 2, 1, 2, 2, 1, 3, b, b, false);
         this.a(snowman, snowman, 3, 1, 2, 3, 1, 2, b, b, false);
         this.a(snowman, snowman, 13, 1, 2, 13, 1, 3, b, b, false);
         this.a(snowman, snowman, 12, 1, 2, 12, 1, 2, b, b, false);
         this.a(snowman, snowman, 2, 1, 12, 2, 1, 13, b, b, false);
         this.a(snowman, snowman, 3, 1, 13, 3, 1, 13, b, b, false);
         this.a(snowman, snowman, 13, 1, 12, 13, 1, 13, b, b, false);
         this.a(snowman, snowman, 12, 1, 13, 12, 1, 13, b, b, false);
         return true;
      }
   }

   public static class k extends aql.r {
      public k() {
      }

      public k(cq var1, aql.v var2, Random var3) {
         super(1, snowman, snowman, 2, 1, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         aql.v snowman = this.k.b[cq.f.a()];
         aql.v snowmanx = this.k;
         if (this.k.a / 25 > 0) {
            this.a(snowman, snowman, 8, 0, snowman.c[cq.a.a()]);
            this.a(snowman, snowman, 0, 0, snowmanx.c[cq.a.a()]);
         }

         if (snowmanx.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 1, 4, 1, 7, 4, 6, a);
         }

         if (snowman.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 8, 4, 1, 14, 4, 6, a);
         }

         this.a(snowman, snowman, 0, 3, 0, 0, 3, 7, b, b, false);
         this.a(snowman, snowman, 15, 3, 0, 15, 3, 7, b, b, false);
         this.a(snowman, snowman, 1, 3, 0, 15, 3, 0, b, b, false);
         this.a(snowman, snowman, 1, 3, 7, 14, 3, 7, b, b, false);
         this.a(snowman, snowman, 0, 2, 0, 0, 2, 7, a, a, false);
         this.a(snowman, snowman, 15, 2, 0, 15, 2, 7, a, a, false);
         this.a(snowman, snowman, 1, 2, 0, 15, 2, 0, a, a, false);
         this.a(snowman, snowman, 1, 2, 7, 14, 2, 7, a, a, false);
         this.a(snowman, snowman, 0, 1, 0, 0, 1, 7, b, b, false);
         this.a(snowman, snowman, 15, 1, 0, 15, 1, 7, b, b, false);
         this.a(snowman, snowman, 1, 1, 0, 15, 1, 0, b, b, false);
         this.a(snowman, snowman, 1, 1, 7, 14, 1, 7, b, b, false);
         this.a(snowman, snowman, 5, 1, 0, 10, 1, 4, b, b, false);
         this.a(snowman, snowman, 6, 2, 0, 9, 2, 3, a, a, false);
         this.a(snowman, snowman, 5, 3, 0, 10, 3, 4, b, b, false);
         this.a(snowman, e, 6, 2, 3, snowman);
         this.a(snowman, e, 9, 2, 3, snowman);
         if (snowmanx.c[cq.d.a()]) {
            this.a(snowman, snowman, 3, 1, 0, 4, 2, 0, false);
         }

         if (snowmanx.c[cq.c.a()]) {
            this.a(snowman, snowman, 3, 1, 7, 4, 2, 7, false);
         }

         if (snowmanx.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 1, 3, 0, 2, 4, false);
         }

         if (snowman.c[cq.d.a()]) {
            this.a(snowman, snowman, 11, 1, 0, 12, 2, 0, false);
         }

         if (snowman.c[cq.c.a()]) {
            this.a(snowman, snowman, 11, 1, 7, 12, 2, 7, false);
         }

         if (snowman.c[cq.f.a()]) {
            this.a(snowman, snowman, 15, 1, 3, 15, 2, 4, false);
         }

         return true;
      }
   }

   public static class l extends aql.r {
      public l() {
      }

      public l(cq var1, aql.v var2, Random var3) {
         super(1, snowman, snowman, 2, 2, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         aql.v snowman = this.k.b[cq.f.a()];
         aql.v snowmanx = this.k;
         aql.v snowmanxx = snowmanx.b[cq.b.a()];
         aql.v snowmanxxx = snowman.b[cq.b.a()];
         if (this.k.a / 25 > 0) {
            this.a(snowman, snowman, 8, 0, snowman.c[cq.a.a()]);
            this.a(snowman, snowman, 0, 0, snowmanx.c[cq.a.a()]);
         }

         if (snowmanxx.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 1, 8, 1, 7, 8, 6, a);
         }

         if (snowmanxxx.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 8, 8, 1, 14, 8, 6, a);
         }

         for (int snowmanxxxx = 1; snowmanxxxx <= 7; snowmanxxxx++) {
            alz snowmanxxxxx = b;
            if (snowmanxxxx == 2 || snowmanxxxx == 6) {
               snowmanxxxxx = a;
            }

            this.a(snowman, snowman, 0, snowmanxxxx, 0, 0, snowmanxxxx, 7, snowmanxxxxx, snowmanxxxxx, false);
            this.a(snowman, snowman, 15, snowmanxxxx, 0, 15, snowmanxxxx, 7, snowmanxxxxx, snowmanxxxxx, false);
            this.a(snowman, snowman, 1, snowmanxxxx, 0, 15, snowmanxxxx, 0, snowmanxxxxx, snowmanxxxxx, false);
            this.a(snowman, snowman, 1, snowmanxxxx, 7, 14, snowmanxxxx, 7, snowmanxxxxx, snowmanxxxxx, false);
         }

         this.a(snowman, snowman, 2, 1, 3, 2, 7, 4, b, b, false);
         this.a(snowman, snowman, 3, 1, 2, 4, 7, 2, b, b, false);
         this.a(snowman, snowman, 3, 1, 5, 4, 7, 5, b, b, false);
         this.a(snowman, snowman, 13, 1, 3, 13, 7, 4, b, b, false);
         this.a(snowman, snowman, 11, 1, 2, 12, 7, 2, b, b, false);
         this.a(snowman, snowman, 11, 1, 5, 12, 7, 5, b, b, false);
         this.a(snowman, snowman, 5, 1, 3, 5, 3, 4, b, b, false);
         this.a(snowman, snowman, 10, 1, 3, 10, 3, 4, b, b, false);
         this.a(snowman, snowman, 5, 7, 2, 10, 7, 5, b, b, false);
         this.a(snowman, snowman, 5, 5, 2, 5, 7, 2, b, b, false);
         this.a(snowman, snowman, 10, 5, 2, 10, 7, 2, b, b, false);
         this.a(snowman, snowman, 5, 5, 5, 5, 7, 5, b, b, false);
         this.a(snowman, snowman, 10, 5, 5, 10, 7, 5, b, b, false);
         this.a(snowman, b, 6, 6, 2, snowman);
         this.a(snowman, b, 9, 6, 2, snowman);
         this.a(snowman, b, 6, 6, 5, snowman);
         this.a(snowman, b, 9, 6, 5, snowman);
         this.a(snowman, snowman, 5, 4, 3, 6, 4, 4, b, b, false);
         this.a(snowman, snowman, 9, 4, 3, 10, 4, 4, b, b, false);
         this.a(snowman, e, 5, 4, 2, snowman);
         this.a(snowman, e, 5, 4, 5, snowman);
         this.a(snowman, e, 10, 4, 2, snowman);
         this.a(snowman, e, 10, 4, 5, snowman);
         if (snowmanx.c[cq.d.a()]) {
            this.a(snowman, snowman, 3, 1, 0, 4, 2, 0, false);
         }

         if (snowmanx.c[cq.c.a()]) {
            this.a(snowman, snowman, 3, 1, 7, 4, 2, 7, false);
         }

         if (snowmanx.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 1, 3, 0, 2, 4, false);
         }

         if (snowman.c[cq.d.a()]) {
            this.a(snowman, snowman, 11, 1, 0, 12, 2, 0, false);
         }

         if (snowman.c[cq.c.a()]) {
            this.a(snowman, snowman, 11, 1, 7, 12, 2, 7, false);
         }

         if (snowman.c[cq.f.a()]) {
            this.a(snowman, snowman, 15, 1, 3, 15, 2, 4, false);
         }

         if (snowmanxx.c[cq.d.a()]) {
            this.a(snowman, snowman, 3, 5, 0, 4, 6, 0, false);
         }

         if (snowmanxx.c[cq.c.a()]) {
            this.a(snowman, snowman, 3, 5, 7, 4, 6, 7, false);
         }

         if (snowmanxx.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 5, 3, 0, 6, 4, false);
         }

         if (snowmanxxx.c[cq.d.a()]) {
            this.a(snowman, snowman, 11, 5, 0, 12, 6, 0, false);
         }

         if (snowmanxxx.c[cq.c.a()]) {
            this.a(snowman, snowman, 11, 5, 7, 12, 6, 7, false);
         }

         if (snowmanxxx.c[cq.f.a()]) {
            this.a(snowman, snowman, 15, 5, 3, 15, 6, 4, false);
         }

         return true;
      }
   }

   public static class m extends aql.r {
      public m() {
      }

      public m(cq var1, aql.v var2, Random var3) {
         super(1, snowman, snowman, 1, 2, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.k.a / 25 > 0) {
            this.a(snowman, snowman, 0, 0, this.k.c[cq.a.a()]);
         }

         aql.v snowman = this.k.b[cq.b.a()];
         if (snowman.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 1, 8, 1, 6, 8, 6, a);
         }

         this.a(snowman, snowman, 0, 4, 0, 0, 4, 7, b, b, false);
         this.a(snowman, snowman, 7, 4, 0, 7, 4, 7, b, b, false);
         this.a(snowman, snowman, 1, 4, 0, 6, 4, 0, b, b, false);
         this.a(snowman, snowman, 1, 4, 7, 6, 4, 7, b, b, false);
         this.a(snowman, snowman, 2, 4, 1, 2, 4, 2, b, b, false);
         this.a(snowman, snowman, 1, 4, 2, 1, 4, 2, b, b, false);
         this.a(snowman, snowman, 5, 4, 1, 5, 4, 2, b, b, false);
         this.a(snowman, snowman, 6, 4, 2, 6, 4, 2, b, b, false);
         this.a(snowman, snowman, 2, 4, 5, 2, 4, 6, b, b, false);
         this.a(snowman, snowman, 1, 4, 5, 1, 4, 5, b, b, false);
         this.a(snowman, snowman, 5, 4, 5, 5, 4, 6, b, b, false);
         this.a(snowman, snowman, 6, 4, 5, 6, 4, 5, b, b, false);
         aql.v snowmanx = this.k;

         for (int snowmanxx = 1; snowmanxx <= 5; snowmanxx += 4) {
            int snowmanxxx = 0;
            if (snowmanx.c[cq.d.a()]) {
               this.a(snowman, snowman, 2, snowmanxx, snowmanxxx, 2, snowmanxx + 2, snowmanxxx, b, b, false);
               this.a(snowman, snowman, 5, snowmanxx, snowmanxxx, 5, snowmanxx + 2, snowmanxxx, b, b, false);
               this.a(snowman, snowman, 3, snowmanxx + 2, snowmanxxx, 4, snowmanxx + 2, snowmanxxx, b, b, false);
            } else {
               this.a(snowman, snowman, 0, snowmanxx, snowmanxxx, 7, snowmanxx + 2, snowmanxxx, b, b, false);
               this.a(snowman, snowman, 0, snowmanxx + 1, snowmanxxx, 7, snowmanxx + 1, snowmanxxx, a, a, false);
            }

            int var9 = 7;
            if (snowmanx.c[cq.c.a()]) {
               this.a(snowman, snowman, 2, snowmanxx, var9, 2, snowmanxx + 2, var9, b, b, false);
               this.a(snowman, snowman, 5, snowmanxx, var9, 5, snowmanxx + 2, var9, b, b, false);
               this.a(snowman, snowman, 3, snowmanxx + 2, var9, 4, snowmanxx + 2, var9, b, b, false);
            } else {
               this.a(snowman, snowman, 0, snowmanxx, var9, 7, snowmanxx + 2, var9, b, b, false);
               this.a(snowman, snowman, 0, snowmanxx + 1, var9, 7, snowmanxx + 1, var9, a, a, false);
            }

            int snowmanxxxx = 0;
            if (snowmanx.c[cq.e.a()]) {
               this.a(snowman, snowman, snowmanxxxx, snowmanxx, 2, snowmanxxxx, snowmanxx + 2, 2, b, b, false);
               this.a(snowman, snowman, snowmanxxxx, snowmanxx, 5, snowmanxxxx, snowmanxx + 2, 5, b, b, false);
               this.a(snowman, snowman, snowmanxxxx, snowmanxx + 2, 3, snowmanxxxx, snowmanxx + 2, 4, b, b, false);
            } else {
               this.a(snowman, snowman, snowmanxxxx, snowmanxx, 0, snowmanxxxx, snowmanxx + 2, 7, b, b, false);
               this.a(snowman, snowman, snowmanxxxx, snowmanxx + 1, 0, snowmanxxxx, snowmanxx + 1, 7, a, a, false);
            }

            int var10 = 7;
            if (snowmanx.c[cq.f.a()]) {
               this.a(snowman, snowman, var10, snowmanxx, 2, var10, snowmanxx + 2, 2, b, b, false);
               this.a(snowman, snowman, var10, snowmanxx, 5, var10, snowmanxx + 2, 5, b, b, false);
               this.a(snowman, snowman, var10, snowmanxx + 2, 3, var10, snowmanxx + 2, 4, b, b, false);
            } else {
               this.a(snowman, snowman, var10, snowmanxx, 0, var10, snowmanxx + 2, 7, b, b, false);
               this.a(snowman, snowman, var10, snowmanxx + 1, 0, var10, snowmanxx + 1, 7, a, a, false);
            }

            snowmanx = snowman;
         }

         return true;
      }
   }

   public static class n extends aql.r {
      public n() {
      }

      public n(cq var1, aql.v var2, Random var3) {
         super(1, snowman, snowman, 1, 2, 2);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         aql.v snowman = this.k.b[cq.c.a()];
         aql.v snowmanx = this.k;
         aql.v snowmanxx = snowman.b[cq.b.a()];
         aql.v snowmanxxx = snowmanx.b[cq.b.a()];
         if (this.k.a / 25 > 0) {
            this.a(snowman, snowman, 0, 8, snowman.c[cq.a.a()]);
            this.a(snowman, snowman, 0, 0, snowmanx.c[cq.a.a()]);
         }

         if (snowmanxxx.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 1, 8, 1, 6, 8, 7, a);
         }

         if (snowmanxx.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 1, 8, 8, 6, 8, 14, a);
         }

         for (int snowmanxxxx = 1; snowmanxxxx <= 7; snowmanxxxx++) {
            alz snowmanxxxxx = b;
            if (snowmanxxxx == 2 || snowmanxxxx == 6) {
               snowmanxxxxx = a;
            }

            this.a(snowman, snowman, 0, snowmanxxxx, 0, 0, snowmanxxxx, 15, snowmanxxxxx, snowmanxxxxx, false);
            this.a(snowman, snowman, 7, snowmanxxxx, 0, 7, snowmanxxxx, 15, snowmanxxxxx, snowmanxxxxx, false);
            this.a(snowman, snowman, 1, snowmanxxxx, 0, 6, snowmanxxxx, 0, snowmanxxxxx, snowmanxxxxx, false);
            this.a(snowman, snowman, 1, snowmanxxxx, 15, 6, snowmanxxxx, 15, snowmanxxxxx, snowmanxxxxx, false);
         }

         for (int snowmanxxxx = 1; snowmanxxxx <= 7; snowmanxxxx++) {
            alz snowmanxxxxx = c;
            if (snowmanxxxx == 2 || snowmanxxxx == 6) {
               snowmanxxxxx = e;
            }

            this.a(snowman, snowman, 3, snowmanxxxx, 7, 4, snowmanxxxx, 8, snowmanxxxxx, snowmanxxxxx, false);
         }

         if (snowmanx.c[cq.d.a()]) {
            this.a(snowman, snowman, 3, 1, 0, 4, 2, 0, false);
         }

         if (snowmanx.c[cq.f.a()]) {
            this.a(snowman, snowman, 7, 1, 3, 7, 2, 4, false);
         }

         if (snowmanx.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 1, 3, 0, 2, 4, false);
         }

         if (snowman.c[cq.c.a()]) {
            this.a(snowman, snowman, 3, 1, 15, 4, 2, 15, false);
         }

         if (snowman.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 1, 11, 0, 2, 12, false);
         }

         if (snowman.c[cq.f.a()]) {
            this.a(snowman, snowman, 7, 1, 11, 7, 2, 12, false);
         }

         if (snowmanxxx.c[cq.d.a()]) {
            this.a(snowman, snowman, 3, 5, 0, 4, 6, 0, false);
         }

         if (snowmanxxx.c[cq.f.a()]) {
            this.a(snowman, snowman, 7, 5, 3, 7, 6, 4, false);
            this.a(snowman, snowman, 5, 4, 2, 6, 4, 5, b, b, false);
            this.a(snowman, snowman, 6, 1, 2, 6, 3, 2, b, b, false);
            this.a(snowman, snowman, 6, 1, 5, 6, 3, 5, b, b, false);
         }

         if (snowmanxxx.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 5, 3, 0, 6, 4, false);
            this.a(snowman, snowman, 1, 4, 2, 2, 4, 5, b, b, false);
            this.a(snowman, snowman, 1, 1, 2, 1, 3, 2, b, b, false);
            this.a(snowman, snowman, 1, 1, 5, 1, 3, 5, b, b, false);
         }

         if (snowmanxx.c[cq.c.a()]) {
            this.a(snowman, snowman, 3, 5, 15, 4, 6, 15, false);
         }

         if (snowmanxx.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 5, 11, 0, 6, 12, false);
            this.a(snowman, snowman, 1, 4, 10, 2, 4, 13, b, b, false);
            this.a(snowman, snowman, 1, 1, 10, 1, 3, 10, b, b, false);
            this.a(snowman, snowman, 1, 1, 13, 1, 3, 13, b, b, false);
         }

         if (snowmanxx.c[cq.f.a()]) {
            this.a(snowman, snowman, 7, 5, 11, 7, 6, 12, false);
            this.a(snowman, snowman, 5, 4, 10, 6, 4, 13, b, b, false);
            this.a(snowman, snowman, 6, 1, 10, 6, 3, 10, b, b, false);
            this.a(snowman, snowman, 6, 1, 13, 6, 3, 13, b, b, false);
         }

         return true;
      }
   }

   public static class o extends aql.r {
      public o() {
      }

      public o(cq var1, aql.v var2, Random var3) {
         super(1, snowman, snowman, 1, 1, 2);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         aql.v snowman = this.k.b[cq.c.a()];
         aql.v snowmanx = this.k;
         if (this.k.a / 25 > 0) {
            this.a(snowman, snowman, 0, 8, snowman.c[cq.a.a()]);
            this.a(snowman, snowman, 0, 0, snowmanx.c[cq.a.a()]);
         }

         if (snowmanx.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 1, 4, 1, 6, 4, 7, a);
         }

         if (snowman.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 1, 4, 8, 6, 4, 14, a);
         }

         this.a(snowman, snowman, 0, 3, 0, 0, 3, 15, b, b, false);
         this.a(snowman, snowman, 7, 3, 0, 7, 3, 15, b, b, false);
         this.a(snowman, snowman, 1, 3, 0, 7, 3, 0, b, b, false);
         this.a(snowman, snowman, 1, 3, 15, 6, 3, 15, b, b, false);
         this.a(snowman, snowman, 0, 2, 0, 0, 2, 15, a, a, false);
         this.a(snowman, snowman, 7, 2, 0, 7, 2, 15, a, a, false);
         this.a(snowman, snowman, 1, 2, 0, 7, 2, 0, a, a, false);
         this.a(snowman, snowman, 1, 2, 15, 6, 2, 15, a, a, false);
         this.a(snowman, snowman, 0, 1, 0, 0, 1, 15, b, b, false);
         this.a(snowman, snowman, 7, 1, 0, 7, 1, 15, b, b, false);
         this.a(snowman, snowman, 1, 1, 0, 7, 1, 0, b, b, false);
         this.a(snowman, snowman, 1, 1, 15, 6, 1, 15, b, b, false);
         this.a(snowman, snowman, 1, 1, 1, 1, 1, 2, b, b, false);
         this.a(snowman, snowman, 6, 1, 1, 6, 1, 2, b, b, false);
         this.a(snowman, snowman, 1, 3, 1, 1, 3, 2, b, b, false);
         this.a(snowman, snowman, 6, 3, 1, 6, 3, 2, b, b, false);
         this.a(snowman, snowman, 1, 1, 13, 1, 1, 14, b, b, false);
         this.a(snowman, snowman, 6, 1, 13, 6, 1, 14, b, b, false);
         this.a(snowman, snowman, 1, 3, 13, 1, 3, 14, b, b, false);
         this.a(snowman, snowman, 6, 3, 13, 6, 3, 14, b, b, false);
         this.a(snowman, snowman, 2, 1, 6, 2, 3, 6, b, b, false);
         this.a(snowman, snowman, 5, 1, 6, 5, 3, 6, b, b, false);
         this.a(snowman, snowman, 2, 1, 9, 2, 3, 9, b, b, false);
         this.a(snowman, snowman, 5, 1, 9, 5, 3, 9, b, b, false);
         this.a(snowman, snowman, 3, 2, 6, 4, 2, 6, b, b, false);
         this.a(snowman, snowman, 3, 2, 9, 4, 2, 9, b, b, false);
         this.a(snowman, snowman, 2, 2, 7, 2, 2, 8, b, b, false);
         this.a(snowman, snowman, 5, 2, 7, 5, 2, 8, b, b, false);
         this.a(snowman, e, 2, 2, 5, snowman);
         this.a(snowman, e, 5, 2, 5, snowman);
         this.a(snowman, e, 2, 2, 10, snowman);
         this.a(snowman, e, 5, 2, 10, snowman);
         this.a(snowman, b, 2, 3, 5, snowman);
         this.a(snowman, b, 5, 3, 5, snowman);
         this.a(snowman, b, 2, 3, 10, snowman);
         this.a(snowman, b, 5, 3, 10, snowman);
         if (snowmanx.c[cq.d.a()]) {
            this.a(snowman, snowman, 3, 1, 0, 4, 2, 0, false);
         }

         if (snowmanx.c[cq.f.a()]) {
            this.a(snowman, snowman, 7, 1, 3, 7, 2, 4, false);
         }

         if (snowmanx.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 1, 3, 0, 2, 4, false);
         }

         if (snowman.c[cq.c.a()]) {
            this.a(snowman, snowman, 3, 1, 15, 4, 2, 15, false);
         }

         if (snowman.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 1, 11, 0, 2, 12, false);
         }

         if (snowman.c[cq.f.a()]) {
            this.a(snowman, snowman, 7, 1, 11, 7, 2, 12, false);
         }

         return true;
      }
   }

   public static class p extends aql.r {
      public p() {
      }

      public p(cq var1, aql.v var2) {
         super(1, snowman, snowman, 1, 1, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 3, 0, 2, 3, 7, b, b, false);
         this.a(snowman, snowman, 5, 3, 0, 7, 3, 7, b, b, false);
         this.a(snowman, snowman, 0, 2, 0, 1, 2, 7, b, b, false);
         this.a(snowman, snowman, 6, 2, 0, 7, 2, 7, b, b, false);
         this.a(snowman, snowman, 0, 1, 0, 0, 1, 7, b, b, false);
         this.a(snowman, snowman, 7, 1, 0, 7, 1, 7, b, b, false);
         this.a(snowman, snowman, 0, 1, 7, 7, 3, 7, b, b, false);
         this.a(snowman, snowman, 1, 1, 0, 2, 3, 0, b, b, false);
         this.a(snowman, snowman, 5, 1, 0, 6, 3, 0, b, b, false);
         if (this.k.c[cq.c.a()]) {
            this.a(snowman, snowman, 3, 1, 7, 4, 2, 7, false);
         }

         if (this.k.c[cq.e.a()]) {
            this.a(snowman, snowman, 0, 1, 3, 1, 2, 4, false);
         }

         if (this.k.c[cq.f.a()]) {
            this.a(snowman, snowman, 6, 1, 3, 7, 2, 4, false);
         }

         return true;
      }
   }

   public static class q extends aql.r {
      public q() {
      }

      public q(cq var1, aqe var2) {
         super(snowman, snowman);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 2, -1, 2, 11, -1, 11, b, b, false);
         this.a(snowman, snowman, 0, -1, 0, 1, -1, 11, a, a, false);
         this.a(snowman, snowman, 12, -1, 0, 13, -1, 11, a, a, false);
         this.a(snowman, snowman, 2, -1, 0, 11, -1, 1, a, a, false);
         this.a(snowman, snowman, 2, -1, 12, 11, -1, 13, a, a, false);
         this.a(snowman, snowman, 0, 0, 0, 0, 0, 13, b, b, false);
         this.a(snowman, snowman, 13, 0, 0, 13, 0, 13, b, b, false);
         this.a(snowman, snowman, 1, 0, 0, 12, 0, 0, b, b, false);
         this.a(snowman, snowman, 1, 0, 13, 12, 0, 13, b, b, false);

         for (int snowman = 2; snowman <= 11; snowman += 3) {
            this.a(snowman, e, 0, 0, snowman, snowman);
            this.a(snowman, e, 13, 0, snowman, snowman);
            this.a(snowman, e, snowman, 0, 0, snowman);
         }

         this.a(snowman, snowman, 2, 0, 3, 4, 0, 9, b, b, false);
         this.a(snowman, snowman, 9, 0, 3, 11, 0, 9, b, b, false);
         this.a(snowman, snowman, 4, 0, 9, 9, 0, 11, b, b, false);
         this.a(snowman, b, 5, 0, 8, snowman);
         this.a(snowman, b, 8, 0, 8, snowman);
         this.a(snowman, b, 10, 0, 10, snowman);
         this.a(snowman, b, 3, 0, 10, snowman);
         this.a(snowman, snowman, 3, 0, 3, 3, 0, 7, c, c, false);
         this.a(snowman, snowman, 10, 0, 3, 10, 0, 7, c, c, false);
         this.a(snowman, snowman, 6, 0, 10, 7, 0, 10, c, c, false);
         int snowman = 3;

         for (int snowmanx = 0; snowmanx < 2; snowmanx++) {
            for (int snowmanxx = 2; snowmanxx <= 8; snowmanxx += 3) {
               this.a(snowman, snowman, snowman, 0, snowmanxx, snowman, 2, snowmanxx, b, b, false);
            }

            snowman = 10;
         }

         this.a(snowman, snowman, 5, 0, 10, 5, 2, 10, b, b, false);
         this.a(snowman, snowman, 8, 0, 10, 8, 2, 10, b, b, false);
         this.a(snowman, snowman, 6, -1, 7, 7, -1, 8, c, c, false);
         this.a(snowman, snowman, 6, -1, 3, 7, -1, 4, false);
         this.a(snowman, snowman, 6, 1, 6);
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
         return snowman * 25 + snowman * 5 + snowman;
      }

      public r() {
         super(0);
      }

      public r(int var1) {
         super(snowman);
      }

      public r(cq var1, aqe var2) {
         super(1);
         this.m = snowman;
         this.l = snowman;
      }

      protected r(int var1, cq var2, aql.v var3, int var4, int var5, int var6) {
         super(snowman);
         this.m = snowman;
         this.k = snowman;
         int snowman = snowman.a;
         int snowmanx = snowman % 5;
         int snowmanxx = snowman / 5 % 5;
         int snowmanxxx = snowman / 25;
         if (snowman != cq.c && snowman != cq.d) {
            this.l = new aqe(0, 0, 0, snowman * 8 - 1, snowman * 4 - 1, snowman * 8 - 1);
         } else {
            this.l = new aqe(0, 0, 0, snowman * 8 - 1, snowman * 4 - 1, snowman * 8 - 1);
         }

         switch (snowman) {
            case c:
               this.l.a(snowmanx * 8, snowmanxxx * 4, -(snowmanxx + snowman) * 8 + 1);
               break;
            case d:
               this.l.a(snowmanx * 8, snowmanxxx * 4, snowmanxx * 8);
               break;
            case e:
               this.l.a(-(snowmanxx + snowman) * 8 + 1, snowmanxxx * 4, snowmanx * 8);
               break;
            default:
               this.l.a(snowmanxx * 8, snowmanxxx * 4, snowmanx * 8);
         }
      }

      @Override
      protected void a(dn var1) {
      }

      @Override
      protected void b(dn var1) {
      }

      protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
         for (int snowman = snowman; snowman <= snowman; snowman++) {
            for (int snowmanx = snowman; snowmanx <= snowman; snowmanx++) {
               for (int snowmanxx = snowman; snowmanxx <= snowman; snowmanxx++) {
                  if (!snowman || this.a(snowman, snowmanx, snowman, snowmanxx, snowman).c().t() != arm.a) {
                     if (this.d(snowman) >= snowman.F()) {
                        this.a(snowman, afi.a.Q(), snowmanx, snowman, snowmanxx, snowman);
                     } else {
                        this.a(snowman, f, snowmanx, snowman, snowmanxx, snowman);
                     }
                  }
               }
            }
         }
      }

      protected void a(adm var1, aqe var2, int var3, int var4, boolean var5) {
         if (snowman) {
            this.a(snowman, snowman, snowman + 0, 0, snowman + 0, snowman + 2, 0, snowman + 8 - 1, a, a, false);
            this.a(snowman, snowman, snowman + 5, 0, snowman + 0, snowman + 8 - 1, 0, snowman + 8 - 1, a, a, false);
            this.a(snowman, snowman, snowman + 3, 0, snowman + 0, snowman + 4, 0, snowman + 2, a, a, false);
            this.a(snowman, snowman, snowman + 3, 0, snowman + 5, snowman + 4, 0, snowman + 8 - 1, a, a, false);
            this.a(snowman, snowman, snowman + 3, 0, snowman + 2, snowman + 4, 0, snowman + 2, b, b, false);
            this.a(snowman, snowman, snowman + 3, 0, snowman + 5, snowman + 4, 0, snowman + 5, b, b, false);
            this.a(snowman, snowman, snowman + 2, 0, snowman + 3, snowman + 2, 0, snowman + 4, b, b, false);
            this.a(snowman, snowman, snowman + 5, 0, snowman + 3, snowman + 5, 0, snowman + 4, b, b, false);
         } else {
            this.a(snowman, snowman, snowman + 0, 0, snowman + 0, snowman + 8 - 1, 0, snowman + 8 - 1, a, a, false);
         }
      }

      protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, alz var9) {
         for (int snowman = snowman; snowman <= snowman; snowman++) {
            for (int snowmanx = snowman; snowmanx <= snowman; snowmanx++) {
               for (int snowmanxx = snowman; snowmanxx <= snowman; snowmanxx++) {
                  if (this.a(snowman, snowmanx, snowman, snowmanxx, snowman) == f) {
                     this.a(snowman, snowman, snowmanx, snowman, snowmanxx, snowman);
                  }
               }
            }
         }
      }

      protected boolean a(aqe var1, int var2, int var3, int var4, int var5) {
         int snowman = this.a(snowman, snowman);
         int snowmanx = this.b(snowman, snowman);
         int snowmanxx = this.a(snowman, snowman);
         int snowmanxxx = this.b(snowman, snowman);
         return snowman.a(Math.min(snowman, snowmanxx), Math.min(snowmanx, snowmanxxx), Math.max(snowman, snowmanxx), Math.max(snowmanx, snowmanxxx));
      }

      protected boolean a(adm var1, aqe var2, int var3, int var4, int var5) {
         int snowman = this.a(snowman, snowman);
         int snowmanx = this.d(snowman);
         int snowmanxx = this.b(snowman, snowman);
         if (snowman.b(new cj(snowman, snowmanx, snowmanxx))) {
            vt snowmanxxx = new vt(snowman);
            snowmanxxx.a(true);
            snowmanxxx.h(snowmanxxx.bu());
            snowmanxxx.b(snowman + 0.5, snowmanx, snowmanxx + 0.5, 0.0F, 0.0F);
            snowmanxxx.a(snowman.E(new cj(snowmanxxx)), null);
            snowman.d(snowmanxxx);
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
         super(1, snowman, snowman, 1, 1, 1);
         this.o = snowman.nextInt(3);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.k.a / 25 > 0) {
            this.a(snowman, snowman, 0, 0, this.k.c[cq.a.a()]);
         }

         if (this.k.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 1, 4, 1, 6, 4, 6, a);
         }

         boolean snowman = this.o != 0 && snowman.nextBoolean() && !this.k.c[cq.a.a()] && !this.k.c[cq.b.a()] && this.k.c() > 1;
         if (this.o == 0) {
            this.a(snowman, snowman, 0, 1, 0, 2, 1, 2, b, b, false);
            this.a(snowman, snowman, 0, 3, 0, 2, 3, 2, b, b, false);
            this.a(snowman, snowman, 0, 2, 0, 0, 2, 2, a, a, false);
            this.a(snowman, snowman, 1, 2, 0, 2, 2, 0, a, a, false);
            this.a(snowman, e, 1, 2, 1, snowman);
            this.a(snowman, snowman, 5, 1, 0, 7, 1, 2, b, b, false);
            this.a(snowman, snowman, 5, 3, 0, 7, 3, 2, b, b, false);
            this.a(snowman, snowman, 7, 2, 0, 7, 2, 2, a, a, false);
            this.a(snowman, snowman, 5, 2, 0, 6, 2, 0, a, a, false);
            this.a(snowman, e, 6, 2, 1, snowman);
            this.a(snowman, snowman, 0, 1, 5, 2, 1, 7, b, b, false);
            this.a(snowman, snowman, 0, 3, 5, 2, 3, 7, b, b, false);
            this.a(snowman, snowman, 0, 2, 5, 0, 2, 7, a, a, false);
            this.a(snowman, snowman, 1, 2, 7, 2, 2, 7, a, a, false);
            this.a(snowman, e, 1, 2, 6, snowman);
            this.a(snowman, snowman, 5, 1, 5, 7, 1, 7, b, b, false);
            this.a(snowman, snowman, 5, 3, 5, 7, 3, 7, b, b, false);
            this.a(snowman, snowman, 7, 2, 5, 7, 2, 7, a, a, false);
            this.a(snowman, snowman, 5, 2, 7, 6, 2, 7, a, a, false);
            this.a(snowman, e, 6, 2, 6, snowman);
            if (this.k.c[cq.d.a()]) {
               this.a(snowman, snowman, 3, 3, 0, 4, 3, 0, b, b, false);
            } else {
               this.a(snowman, snowman, 3, 3, 0, 4, 3, 1, b, b, false);
               this.a(snowman, snowman, 3, 2, 0, 4, 2, 0, a, a, false);
               this.a(snowman, snowman, 3, 1, 0, 4, 1, 1, b, b, false);
            }

            if (this.k.c[cq.c.a()]) {
               this.a(snowman, snowman, 3, 3, 7, 4, 3, 7, b, b, false);
            } else {
               this.a(snowman, snowman, 3, 3, 6, 4, 3, 7, b, b, false);
               this.a(snowman, snowman, 3, 2, 7, 4, 2, 7, a, a, false);
               this.a(snowman, snowman, 3, 1, 6, 4, 1, 7, b, b, false);
            }

            if (this.k.c[cq.e.a()]) {
               this.a(snowman, snowman, 0, 3, 3, 0, 3, 4, b, b, false);
            } else {
               this.a(snowman, snowman, 0, 3, 3, 1, 3, 4, b, b, false);
               this.a(snowman, snowman, 0, 2, 3, 0, 2, 4, a, a, false);
               this.a(snowman, snowman, 0, 1, 3, 1, 1, 4, b, b, false);
            }

            if (this.k.c[cq.f.a()]) {
               this.a(snowman, snowman, 7, 3, 3, 7, 3, 4, b, b, false);
            } else {
               this.a(snowman, snowman, 6, 3, 3, 7, 3, 4, b, b, false);
               this.a(snowman, snowman, 7, 2, 3, 7, 2, 4, a, a, false);
               this.a(snowman, snowman, 6, 1, 3, 7, 1, 4, b, b, false);
            }
         } else if (this.o == 1) {
            this.a(snowman, snowman, 2, 1, 2, 2, 3, 2, b, b, false);
            this.a(snowman, snowman, 2, 1, 5, 2, 3, 5, b, b, false);
            this.a(snowman, snowman, 5, 1, 5, 5, 3, 5, b, b, false);
            this.a(snowman, snowman, 5, 1, 2, 5, 3, 2, b, b, false);
            this.a(snowman, e, 2, 2, 2, snowman);
            this.a(snowman, e, 2, 2, 5, snowman);
            this.a(snowman, e, 5, 2, 5, snowman);
            this.a(snowman, e, 5, 2, 2, snowman);
            this.a(snowman, snowman, 0, 1, 0, 1, 3, 0, b, b, false);
            this.a(snowman, snowman, 0, 1, 1, 0, 3, 1, b, b, false);
            this.a(snowman, snowman, 0, 1, 7, 1, 3, 7, b, b, false);
            this.a(snowman, snowman, 0, 1, 6, 0, 3, 6, b, b, false);
            this.a(snowman, snowman, 6, 1, 7, 7, 3, 7, b, b, false);
            this.a(snowman, snowman, 7, 1, 6, 7, 3, 6, b, b, false);
            this.a(snowman, snowman, 6, 1, 0, 7, 3, 0, b, b, false);
            this.a(snowman, snowman, 7, 1, 1, 7, 3, 1, b, b, false);
            this.a(snowman, a, 1, 2, 0, snowman);
            this.a(snowman, a, 0, 2, 1, snowman);
            this.a(snowman, a, 1, 2, 7, snowman);
            this.a(snowman, a, 0, 2, 6, snowman);
            this.a(snowman, a, 6, 2, 7, snowman);
            this.a(snowman, a, 7, 2, 6, snowman);
            this.a(snowman, a, 6, 2, 0, snowman);
            this.a(snowman, a, 7, 2, 1, snowman);
            if (!this.k.c[cq.d.a()]) {
               this.a(snowman, snowman, 1, 3, 0, 6, 3, 0, b, b, false);
               this.a(snowman, snowman, 1, 2, 0, 6, 2, 0, a, a, false);
               this.a(snowman, snowman, 1, 1, 0, 6, 1, 0, b, b, false);
            }

            if (!this.k.c[cq.c.a()]) {
               this.a(snowman, snowman, 1, 3, 7, 6, 3, 7, b, b, false);
               this.a(snowman, snowman, 1, 2, 7, 6, 2, 7, a, a, false);
               this.a(snowman, snowman, 1, 1, 7, 6, 1, 7, b, b, false);
            }

            if (!this.k.c[cq.e.a()]) {
               this.a(snowman, snowman, 0, 3, 1, 0, 3, 6, b, b, false);
               this.a(snowman, snowman, 0, 2, 1, 0, 2, 6, a, a, false);
               this.a(snowman, snowman, 0, 1, 1, 0, 1, 6, b, b, false);
            }

            if (!this.k.c[cq.f.a()]) {
               this.a(snowman, snowman, 7, 3, 1, 7, 3, 6, b, b, false);
               this.a(snowman, snowman, 7, 2, 1, 7, 2, 6, a, a, false);
               this.a(snowman, snowman, 7, 1, 1, 7, 1, 6, b, b, false);
            }
         } else if (this.o == 2) {
            this.a(snowman, snowman, 0, 1, 0, 0, 1, 7, b, b, false);
            this.a(snowman, snowman, 7, 1, 0, 7, 1, 7, b, b, false);
            this.a(snowman, snowman, 1, 1, 0, 6, 1, 0, b, b, false);
            this.a(snowman, snowman, 1, 1, 7, 6, 1, 7, b, b, false);
            this.a(snowman, snowman, 0, 2, 0, 0, 2, 7, c, c, false);
            this.a(snowman, snowman, 7, 2, 0, 7, 2, 7, c, c, false);
            this.a(snowman, snowman, 1, 2, 0, 6, 2, 0, c, c, false);
            this.a(snowman, snowman, 1, 2, 7, 6, 2, 7, c, c, false);
            this.a(snowman, snowman, 0, 3, 0, 0, 3, 7, b, b, false);
            this.a(snowman, snowman, 7, 3, 0, 7, 3, 7, b, b, false);
            this.a(snowman, snowman, 1, 3, 0, 6, 3, 0, b, b, false);
            this.a(snowman, snowman, 1, 3, 7, 6, 3, 7, b, b, false);
            this.a(snowman, snowman, 0, 1, 3, 0, 2, 4, c, c, false);
            this.a(snowman, snowman, 7, 1, 3, 7, 2, 4, c, c, false);
            this.a(snowman, snowman, 3, 1, 0, 4, 2, 0, c, c, false);
            this.a(snowman, snowman, 3, 1, 7, 4, 2, 7, c, c, false);
            if (this.k.c[cq.d.a()]) {
               this.a(snowman, snowman, 3, 1, 0, 4, 2, 0, false);
            }

            if (this.k.c[cq.c.a()]) {
               this.a(snowman, snowman, 3, 1, 7, 4, 2, 7, false);
            }

            if (this.k.c[cq.e.a()]) {
               this.a(snowman, snowman, 0, 1, 3, 0, 2, 4, false);
            }

            if (this.k.c[cq.f.a()]) {
               this.a(snowman, snowman, 7, 1, 3, 7, 2, 4, false);
            }
         }

         if (snowman) {
            this.a(snowman, snowman, 3, 1, 3, 4, 1, 4, b, b, false);
            this.a(snowman, snowman, 3, 2, 3, 4, 2, 4, a, a, false);
            this.a(snowman, snowman, 3, 3, 3, 4, 3, 4, b, b, false);
         }

         return true;
      }
   }

   public static class t extends aql.r {
      public t() {
      }

      public t(cq var1, aql.v var2, Random var3) {
         super(1, snowman, snowman, 1, 1, 1);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.k.a / 25 > 0) {
            this.a(snowman, snowman, 0, 0, this.k.c[cq.a.a()]);
         }

         if (this.k.b[cq.b.a()] == null) {
            this.a(snowman, snowman, 1, 4, 1, 6, 4, 6, a);
         }

         for (int snowman = 1; snowman <= 6; snowman++) {
            for (int snowmanx = 1; snowmanx <= 6; snowmanx++) {
               if (snowman.nextInt(3) != 0) {
                  int snowmanxx = 2 + (snowman.nextInt(4) == 0 ? 0 : 1);
                  this.a(snowman, snowman, snowman, snowmanxx, snowmanx, snowman, 3, snowmanx, afi.v.a(1), afi.v.a(1), false);
               }
            }
         }

         this.a(snowman, snowman, 0, 1, 0, 0, 1, 7, b, b, false);
         this.a(snowman, snowman, 7, 1, 0, 7, 1, 7, b, b, false);
         this.a(snowman, snowman, 1, 1, 0, 6, 1, 0, b, b, false);
         this.a(snowman, snowman, 1, 1, 7, 6, 1, 7, b, b, false);
         this.a(snowman, snowman, 0, 2, 0, 0, 2, 7, c, c, false);
         this.a(snowman, snowman, 7, 2, 0, 7, 2, 7, c, c, false);
         this.a(snowman, snowman, 1, 2, 0, 6, 2, 0, c, c, false);
         this.a(snowman, snowman, 1, 2, 7, 6, 2, 7, c, c, false);
         this.a(snowman, snowman, 0, 3, 0, 0, 3, 7, b, b, false);
         this.a(snowman, snowman, 7, 3, 0, 7, 3, 7, b, b, false);
         this.a(snowman, snowman, 1, 3, 0, 6, 3, 0, b, b, false);
         this.a(snowman, snowman, 1, 3, 7, 6, 3, 7, b, b, false);
         this.a(snowman, snowman, 0, 1, 3, 0, 2, 4, c, c, false);
         this.a(snowman, snowman, 7, 1, 3, 7, 2, 4, c, c, false);
         this.a(snowman, snowman, 3, 1, 0, 4, 2, 0, c, c, false);
         this.a(snowman, snowman, 3, 1, 7, 4, 2, 7, c, c, false);
         if (this.k.c[cq.d.a()]) {
            this.a(snowman, snowman, 3, 1, 0, 4, 2, 0, false);
         }

         return true;
      }
   }

   public static class u extends aql.r {
      private int o;

      public u() {
      }

      public u(cq var1, aqe var2, int var3) {
         super(snowman, snowman);
         this.o = snowman & 1;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.o == 0) {
            for (int snowman = 0; snowman < 4; snowman++) {
               this.a(snowman, snowman, 10 - snowman, 3 - snowman, 20 - snowman, 12 + snowman, 3 - snowman, 20, b, b, false);
            }

            this.a(snowman, snowman, 7, 0, 6, 15, 0, 16, b, b, false);
            this.a(snowman, snowman, 6, 0, 6, 6, 3, 20, b, b, false);
            this.a(snowman, snowman, 16, 0, 6, 16, 3, 20, b, b, false);
            this.a(snowman, snowman, 7, 1, 7, 7, 1, 20, b, b, false);
            this.a(snowman, snowman, 15, 1, 7, 15, 1, 20, b, b, false);
            this.a(snowman, snowman, 7, 1, 6, 9, 3, 6, b, b, false);
            this.a(snowman, snowman, 13, 1, 6, 15, 3, 6, b, b, false);
            this.a(snowman, snowman, 8, 1, 7, 9, 1, 7, b, b, false);
            this.a(snowman, snowman, 13, 1, 7, 14, 1, 7, b, b, false);
            this.a(snowman, snowman, 9, 0, 5, 13, 0, 5, b, b, false);
            this.a(snowman, snowman, 10, 0, 7, 12, 0, 7, c, c, false);
            this.a(snowman, snowman, 8, 0, 10, 8, 0, 12, c, c, false);
            this.a(snowman, snowman, 14, 0, 10, 14, 0, 12, c, c, false);

            for (int snowman = 18; snowman >= 7; snowman -= 3) {
               this.a(snowman, e, 6, 3, snowman, snowman);
               this.a(snowman, e, 16, 3, snowman, snowman);
            }

            this.a(snowman, e, 10, 0, 10, snowman);
            this.a(snowman, e, 12, 0, 10, snowman);
            this.a(snowman, e, 10, 0, 12, snowman);
            this.a(snowman, e, 12, 0, 12, snowman);
            this.a(snowman, e, 8, 3, 6, snowman);
            this.a(snowman, e, 14, 3, 6, snowman);
            this.a(snowman, b, 4, 2, 4, snowman);
            this.a(snowman, e, 4, 1, 4, snowman);
            this.a(snowman, b, 4, 0, 4, snowman);
            this.a(snowman, b, 18, 2, 4, snowman);
            this.a(snowman, e, 18, 1, 4, snowman);
            this.a(snowman, b, 18, 0, 4, snowman);
            this.a(snowman, b, 4, 2, 18, snowman);
            this.a(snowman, e, 4, 1, 18, snowman);
            this.a(snowman, b, 4, 0, 18, snowman);
            this.a(snowman, b, 18, 2, 18, snowman);
            this.a(snowman, e, 18, 1, 18, snowman);
            this.a(snowman, b, 18, 0, 18, snowman);
            this.a(snowman, b, 9, 7, 20, snowman);
            this.a(snowman, b, 13, 7, 20, snowman);
            this.a(snowman, snowman, 6, 0, 21, 7, 4, 21, b, b, false);
            this.a(snowman, snowman, 15, 0, 21, 16, 4, 21, b, b, false);
            this.a(snowman, snowman, 11, 2, 16);
         } else if (this.o == 1) {
            this.a(snowman, snowman, 9, 3, 18, 13, 3, 20, b, b, false);
            this.a(snowman, snowman, 9, 0, 18, 9, 2, 18, b, b, false);
            this.a(snowman, snowman, 13, 0, 18, 13, 2, 18, b, b, false);
            int snowman = 9;
            int snowmanx = 20;
            int snowmanxx = 5;

            for (int snowmanxxx = 0; snowmanxxx < 2; snowmanxxx++) {
               this.a(snowman, b, snowman, snowmanxx + 1, snowmanx, snowman);
               this.a(snowman, e, snowman, snowmanxx, snowmanx, snowman);
               this.a(snowman, b, snowman, snowmanxx - 1, snowmanx, snowman);
               snowman = 13;
            }

            this.a(snowman, snowman, 7, 3, 7, 15, 3, 14, b, b, false);
            int var10 = 10;

            for (int snowmanxxx = 0; snowmanxxx < 2; snowmanxxx++) {
               this.a(snowman, snowman, var10, 0, 10, var10, 6, 10, b, b, false);
               this.a(snowman, snowman, var10, 0, 12, var10, 6, 12, b, b, false);
               this.a(snowman, e, var10, 0, 10, snowman);
               this.a(snowman, e, var10, 0, 12, snowman);
               this.a(snowman, e, var10, 4, 10, snowman);
               this.a(snowman, e, var10, 4, 12, snowman);
               var10 = 12;
            }

            var10 = 8;

            for (int snowmanxxx = 0; snowmanxxx < 2; snowmanxxx++) {
               this.a(snowman, snowman, var10, 0, 7, var10, 2, 7, b, b, false);
               this.a(snowman, snowman, var10, 0, 14, var10, 2, 14, b, b, false);
               var10 = 14;
            }

            this.a(snowman, snowman, 8, 3, 8, 8, 3, 13, c, c, false);
            this.a(snowman, snowman, 14, 3, 8, 14, 3, 13, c, c, false);
            this.a(snowman, snowman, 11, 5, 13);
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
         this.a = snowman;
      }

      public void a(cq var1, aql.v var2) {
         this.b[snowman.a()] = snowman;
         snowman.b[snowman.d().a()] = this;
      }

      public void a() {
         for (int snowman = 0; snowman < 6; snowman++) {
            this.c[snowman] = this.b[snowman] != null;
         }
      }

      public boolean a(int var1) {
         if (this.e) {
            return true;
         } else {
            this.f = snowman;

            for (int snowman = 0; snowman < 6; snowman++) {
               if (this.b[snowman] != null && this.c[snowman] && this.b[snowman].f != snowman && this.b[snowman].a(snowman)) {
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
         int snowman = 0;

         for (int snowmanx = 0; snowmanx < 6; snowmanx++) {
            if (this.c[snowmanx]) {
               snowman++;
            }
         }

         return snowman;
      }
   }
}
