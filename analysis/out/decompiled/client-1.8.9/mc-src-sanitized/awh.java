import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import java.util.List;

public class awh extends avp {
   private static final Ordering<bdc> a = Ordering.from(new awh.a());
   private final ave f;
   private final avo g;
   private eu h;
   private eu i;
   private long j;
   private boolean k;

   public awh(ave var1, avo var2) {
      this.f = snowman;
      this.g = snowman;
   }

   public String a(bdc var1) {
      return snowman.k() != null ? snowman.k().d() : aul.a(snowman.i(), snowman.a().getName());
   }

   public void a(boolean var1) {
      if (snowman && !this.k) {
         this.j = ave.J();
      }

      this.k = snowman;
   }

   public void a(int var1, auo var2, auk var3) {
      bcy snowman = this.f.h.a;
      List<bdc> snowmanx = a.sortedCopy(snowman.d());
      int snowmanxx = 0;
      int snowmanxxx = 0;

      for (bdc snowmanxxxx : snowmanx) {
         int snowmanxxxxx = this.f.k.a(this.a(snowmanxxxx));
         snowmanxx = Math.max(snowmanxx, snowmanxxxxx);
         if (snowman != null && snowman.e() != auu.a.b) {
            snowmanxxxxx = this.f.k.a(" " + snowman.c(snowmanxxxx.a().getName(), snowman).c());
            snowmanxxx = Math.max(snowmanxxx, snowmanxxxxx);
         }
      }

      snowmanx = snowmanx.subList(0, Math.min(snowmanx.size(), 80));
      int snowmanxxxxx = snowmanx.size();
      int snowmanxxxxxx = snowmanxxxxx;

      int snowmanxxxxxxx;
      for (snowmanxxxxxxx = 1; snowmanxxxxxx > 20; snowmanxxxxxx = (snowmanxxxxx + snowmanxxxxxxx - 1) / snowmanxxxxxxx) {
         snowmanxxxxxxx++;
      }

      boolean snowmanxxxxxxxx = this.f.E() || this.f.u().a().f();
      int snowmanxxxxxxxxx;
      if (snowman != null) {
         if (snowman.e() == auu.a.b) {
            snowmanxxxxxxxxx = 90;
         } else {
            snowmanxxxxxxxxx = snowmanxxx;
         }
      } else {
         snowmanxxxxxxxxx = 0;
      }

      int snowmanxxxxxxxxxx = Math.min(snowmanxxxxxxx * ((snowmanxxxxxxxx ? 9 : 0) + snowmanxx + snowmanxxxxxxxxx + 13), snowman - 50) / snowmanxxxxxxx;
      int snowmanxxxxxxxxxxx = snowman / 2 - (snowmanxxxxxxxxxx * snowmanxxxxxxx + (snowmanxxxxxxx - 1) * 5) / 2;
      int snowmanxxxxxxxxxxxx = 10;
      int snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxx * snowmanxxxxxxx + (snowmanxxxxxxx - 1) * 5;
      List<String> snowmanxxxxxxxxxxxxxx = null;
      List<String> snowmanxxxxxxxxxxxxxxx = null;
      if (this.i != null) {
         snowmanxxxxxxxxxxxxxx = this.f.k.c(this.i.d(), snowman - 50);

         for (String snowmanxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
            snowmanxxxxxxxxxxxxx = Math.max(snowmanxxxxxxxxxxxxx, this.f.k.a(snowmanxxxxxxxxxxxxxxxx));
         }
      }

      if (this.h != null) {
         snowmanxxxxxxxxxxxxxxx = this.f.k.c(this.h.d(), snowman - 50);

         for (String snowmanxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxxx) {
            snowmanxxxxxxxxxxxxx = Math.max(snowmanxxxxxxxxxxxxx, this.f.k.a(snowmanxxxxxxxxxxxxxxxx));
         }
      }

      if (snowmanxxxxxxxxxxxxxx != null) {
         a(
            snowman / 2 - snowmanxxxxxxxxxxxxx / 2 - 1,
            snowmanxxxxxxxxxxxx - 1,
            snowman / 2 + snowmanxxxxxxxxxxxxx / 2 + 1,
            snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx.size() * this.f.k.a,
            Integer.MIN_VALUE
         );

         for (String snowmanxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
            int snowmanxxxxxxxxxxxxxxxxx = this.f.k.a(snowmanxxxxxxxxxxxxxxxx);
            this.f.k.a(snowmanxxxxxxxxxxxxxxxx, (float)(snowman / 2 - snowmanxxxxxxxxxxxxxxxxx / 2), (float)snowmanxxxxxxxxxxxx, -1);
            snowmanxxxxxxxxxxxx += this.f.k.a;
         }

         snowmanxxxxxxxxxxxx++;
      }

      a(snowman / 2 - snowmanxxxxxxxxxxxxx / 2 - 1, snowmanxxxxxxxxxxxx - 1, snowman / 2 + snowmanxxxxxxxxxxxxx / 2 + 1, snowmanxxxxxxxxxxxx + snowmanxxxxxx * 9, Integer.MIN_VALUE);

      for (int snowmanxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxx < snowmanxxxxx; snowmanxxxxxxxxxxxxxxxx++) {
         int snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx / snowmanxxxxxx;
         int snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx % snowmanxxxxxx;
         int snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxx * 5;
         int snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx * 9;
         a(snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx + 8, 553648127);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.d();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         if (snowmanxxxxxxxxxxxxxxxx < snowmanx.size()) {
            bdc snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanx.get(snowmanxxxxxxxxxxxxxxxx);
            String snowmanxxxxxxxxxxxxxxxxxxxxxx = this.a(snowmanxxxxxxxxxxxxxxxxxxxxx);
            GameProfile snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.a();
            if (snowmanxxxxxxxx) {
               wn snowmanxxxxxxxxxxxxxxxxxxxxxxxx = this.f.f.b(snowmanxxxxxxxxxxxxxxxxxxxxxxx.getId());
               boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxx != null
                  && snowmanxxxxxxxxxxxxxxxxxxxxxxxx.a(wo.a)
                  && (snowmanxxxxxxxxxxxxxxxxxxxxxxx.getName().equals("Dinnerbone") || snowmanxxxxxxxxxxxxxxxxxxxxxxx.getName().equals("Grumm"));
               this.f.P().a(snowmanxxxxxxxxxxxxxxxxxxxxx.g());
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = 8 + (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx ? 8 : 0);
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8 * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx ? -1 : 1);
               avp.a(snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, 8.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, 8, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, 8, 8, 64.0F, 64.0F);
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx != null && snowmanxxxxxxxxxxxxxxxxxxxxxxxx.a(wo.g)) {
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8 + (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx ? 8 : 0);
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8 * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx ? -1 : 1);
                  avp.a(
                     snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, 40.0F, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 8, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 8, 8, 64.0F, 64.0F
                  );
               }

               snowmanxxxxxxxxxxxxxxxxxxx += 9;
            }

            if (snowmanxxxxxxxxxxxxxxxxxxxxx.b() == adp.a.e) {
               snowmanxxxxxxxxxxxxxxxxxxxxxx = a.u + snowmanxxxxxxxxxxxxxxxxxxxxxx;
               this.f.k.a(snowmanxxxxxxxxxxxxxxxxxxxxxx, (float)snowmanxxxxxxxxxxxxxxxxxxx, (float)snowmanxxxxxxxxxxxxxxxxxxxx, -1862270977);
            } else {
               this.f.k.a(snowmanxxxxxxxxxxxxxxxxxxxxxx, (float)snowmanxxxxxxxxxxxxxxxxxxx, (float)snowmanxxxxxxxxxxxxxxxxxxxx, -1);
            }

            if (snowman != null && snowmanxxxxxxxxxxxxxxxxxxxxx.b() != adp.a.e) {
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx + snowmanxx + 1;
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxx;
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxx > 5) {
                  this.a(
                     snowman,
                     snowmanxxxxxxxxxxxxxxxxxxxx,
                     snowmanxxxxxxxxxxxxxxxxxxxxxxx.getName(),
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxx,
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxx,
                     snowmanxxxxxxxxxxxxxxxxxxxxx
                  );
               }
            }

            this.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx - (snowmanxxxxxxxx ? 9 : 0), snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx);
         }
      }

      if (snowmanxxxxxxxxxxxxxxx != null) {
         snowmanxxxxxxxxxxxx += snowmanxxxxxx * 9 + 1;
         a(
            snowman / 2 - snowmanxxxxxxxxxxxxx / 2 - 1,
            snowmanxxxxxxxxxxxx - 1,
            snowman / 2 + snowmanxxxxxxxxxxxxx / 2 + 1,
            snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxx.size() * this.f.k.a,
            Integer.MIN_VALUE
         );

         for (String snowmanxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxxx) {
            int snowmanxxxxxxxxxxxxxxxxxx = this.f.k.a(snowmanxxxxxxxxxxxxxxxxx);
            this.f.k.a(snowmanxxxxxxxxxxxxxxxxx, (float)(snowman / 2 - snowmanxxxxxxxxxxxxxxxxxx / 2), (float)snowmanxxxxxxxxxxxx, -1);
            snowmanxxxxxxxxxxxx += this.f.k.a;
         }
      }
   }

   protected void a(int var1, int var2, int var3, bdc var4) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.f.P().a(d);
      int snowman = 0;
      int snowmanx = 0;
      byte var7;
      if (snowman.c() < 0) {
         var7 = 5;
      } else if (snowman.c() < 150) {
         var7 = 0;
      } else if (snowman.c() < 300) {
         var7 = 1;
      } else if (snowman.c() < 600) {
         var7 = 2;
      } else if (snowman.c() < 1000) {
         var7 = 3;
      } else {
         var7 = 4;
      }

      this.e += 100.0F;
      this.b(snowman + snowman - 11, snowman, 0 + snowman * 10, 176 + var7 * 8, 10, 8);
      this.e -= 100.0F;
   }

   private void a(auk var1, int var2, String var3, int var4, int var5, bdc var6) {
      int snowman = snowman.a().c(snowman, snowman).c();
      if (snowman.e() == auu.a.b) {
         this.f.P().a(d);
         if (this.j == snowman.p()) {
            if (snowman < snowman.l()) {
               snowman.a(ave.J());
               snowman.b((long)(this.g.e() + 20));
            } else if (snowman > snowman.l()) {
               snowman.a(ave.J());
               snowman.b((long)(this.g.e() + 10));
            }
         }

         if (ave.J() - snowman.n() > 1000L || this.j != snowman.p()) {
            snowman.b(snowman);
            snowman.c(snowman);
            snowman.a(ave.J());
         }

         snowman.c(this.j);
         snowman.b(snowman);
         int snowmanx = ns.f(Math.max(snowman, snowman.m()) / 2.0F);
         int snowmanxx = Math.max(ns.f((float)(snowman / 2)), Math.max(ns.f((float)(snowman.m() / 2)), 10));
         boolean snowmanxxx = snowman.o() > this.g.e() && (snowman.o() - this.g.e()) / 3L % 2L == 1L;
         if (snowmanx > 0) {
            float snowmanxxxx = Math.min((float)(snowman - snowman - 4) / snowmanxx, 9.0F);
            if (snowmanxxxx > 3.0F) {
               for (int snowmanxxxxx = snowmanx; snowmanxxxxx < snowmanxx; snowmanxxxxx++) {
                  this.a(snowman + snowmanxxxxx * snowmanxxxx, snowman, snowmanxxx ? 25 : 16, 0, 9, 9);
               }

               for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanx; snowmanxxxxx++) {
                  this.a(snowman + snowmanxxxxx * snowmanxxxx, snowman, snowmanxxx ? 25 : 16, 0, 9, 9);
                  if (snowmanxxx) {
                     if (snowmanxxxxx * 2 + 1 < snowman.m()) {
                        this.a(snowman + snowmanxxxxx * snowmanxxxx, snowman, 70, 0, 9, 9);
                     }

                     if (snowmanxxxxx * 2 + 1 == snowman.m()) {
                        this.a(snowman + snowmanxxxxx * snowmanxxxx, snowman, 79, 0, 9, 9);
                     }
                  }

                  if (snowmanxxxxx * 2 + 1 < snowman) {
                     this.a(snowman + snowmanxxxxx * snowmanxxxx, snowman, snowmanxxxxx >= 10 ? 160 : 52, 0, 9, 9);
                  }

                  if (snowmanxxxxx * 2 + 1 == snowman) {
                     this.a(snowman + snowmanxxxxx * snowmanxxxx, snowman, snowmanxxxxx >= 10 ? 169 : 61, 0, 9, 9);
                  }
               }
            } else {
               float snowmanxxxxx = ns.a(snowman / 20.0F, 0.0F, 1.0F);
               int snowmanxxxxxx = (int)((1.0F - snowmanxxxxx) * 255.0F) << 16 | (int)(snowmanxxxxx * 255.0F) << 8;
               String snowmanxxxxxxx = "" + snowman / 2.0F;
               if (snowman - this.f.k.a(snowmanxxxxxxx + "hp") >= snowman) {
                  snowmanxxxxxxx = snowmanxxxxxxx + "hp";
               }

               this.f.k.a(snowmanxxxxxxx, (float)((snowman + snowman) / 2 - this.f.k.a(snowmanxxxxxxx) / 2), (float)snowman, snowmanxxxxxx);
            }
         }
      } else {
         String snowmanx = a.o + "" + snowman;
         this.f.k.a(snowmanx, (float)(snowman - this.f.k.a(snowmanx)), (float)snowman, 16777215);
      }
   }

   public void a(eu var1) {
      this.h = snowman;
   }

   public void b(eu var1) {
      this.i = snowman;
   }

   public void a() {
      this.i = null;
      this.h = null;
   }

   static class a implements Comparator<bdc> {
      private a() {
      }

      public int a(bdc var1, bdc var2) {
         aul snowman = snowman.i();
         aul snowmanx = snowman.i();
         return ComparisonChain.start()
            .compareTrueFirst(snowman.b() != adp.a.e, snowman.b() != adp.a.e)
            .compare(snowman != null ? snowman.b() : "", snowmanx != null ? snowmanx.b() : "")
            .compare(snowman.a().getName(), snowman.a().getName())
            .result();
      }
   }
}
