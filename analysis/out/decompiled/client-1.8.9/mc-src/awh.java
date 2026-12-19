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
      this.f = ☃;
      this.g = ☃;
   }

   public String a(bdc var1) {
      return ☃.k() != null ? ☃.k().d() : aul.a(☃.i(), ☃.a().getName());
   }

   public void a(boolean var1) {
      if (☃ && !this.k) {
         this.j = ave.J();
      }

      this.k = ☃;
   }

   public void a(int var1, auo var2, auk var3) {
      bcy ☃ = this.f.h.a;
      List<bdc> ☃x = a.sortedCopy(☃.d());
      int ☃xx = 0;
      int ☃xxx = 0;

      for (bdc ☃xxxx : ☃x) {
         int ☃xxxxx = this.f.k.a(this.a(☃xxxx));
         ☃xx = Math.max(☃xx, ☃xxxxx);
         if (☃ != null && ☃.e() != auu.a.b) {
            ☃xxxxx = this.f.k.a(" " + ☃.c(☃xxxx.a().getName(), ☃).c());
            ☃xxx = Math.max(☃xxx, ☃xxxxx);
         }
      }

      ☃x = ☃x.subList(0, Math.min(☃x.size(), 80));
      int ☃xxxxx = ☃x.size();
      int ☃xxxxxx = ☃xxxxx;

      int ☃xxxxxxx;
      for (☃xxxxxxx = 1; ☃xxxxxx > 20; ☃xxxxxx = (☃xxxxx + ☃xxxxxxx - 1) / ☃xxxxxxx) {
         ☃xxxxxxx++;
      }

      boolean ☃xxxxxxxx = this.f.E() || this.f.u().a().f();
      int ☃xxxxxxxxx;
      if (☃ != null) {
         if (☃.e() == auu.a.b) {
            ☃xxxxxxxxx = 90;
         } else {
            ☃xxxxxxxxx = ☃xxx;
         }
      } else {
         ☃xxxxxxxxx = 0;
      }

      int ☃xxxxxxxxxx = Math.min(☃xxxxxxx * ((☃xxxxxxxx ? 9 : 0) + ☃xx + ☃xxxxxxxxx + 13), ☃ - 50) / ☃xxxxxxx;
      int ☃xxxxxxxxxxx = ☃ / 2 - (☃xxxxxxxxxx * ☃xxxxxxx + (☃xxxxxxx - 1) * 5) / 2;
      int ☃xxxxxxxxxxxx = 10;
      int ☃xxxxxxxxxxxxx = ☃xxxxxxxxxx * ☃xxxxxxx + (☃xxxxxxx - 1) * 5;
      List<String> ☃xxxxxxxxxxxxxx = null;
      List<String> ☃xxxxxxxxxxxxxxx = null;
      if (this.i != null) {
         ☃xxxxxxxxxxxxxx = this.f.k.c(this.i.d(), ☃ - 50);

         for (String ☃xxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
            ☃xxxxxxxxxxxxx = Math.max(☃xxxxxxxxxxxxx, this.f.k.a(☃xxxxxxxxxxxxxxxx));
         }
      }

      if (this.h != null) {
         ☃xxxxxxxxxxxxxxx = this.f.k.c(this.h.d(), ☃ - 50);

         for (String ☃xxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxxx) {
            ☃xxxxxxxxxxxxx = Math.max(☃xxxxxxxxxxxxx, this.f.k.a(☃xxxxxxxxxxxxxxxx));
         }
      }

      if (☃xxxxxxxxxxxxxx != null) {
         a(
            ☃ / 2 - ☃xxxxxxxxxxxxx / 2 - 1,
            ☃xxxxxxxxxxxx - 1,
            ☃ / 2 + ☃xxxxxxxxxxxxx / 2 + 1,
            ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxx.size() * this.f.k.a,
            Integer.MIN_VALUE
         );

         for (String ☃xxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
            int ☃xxxxxxxxxxxxxxxxx = this.f.k.a(☃xxxxxxxxxxxxxxxx);
            this.f.k.a(☃xxxxxxxxxxxxxxxx, (float)(☃ / 2 - ☃xxxxxxxxxxxxxxxxx / 2), (float)☃xxxxxxxxxxxx, -1);
            ☃xxxxxxxxxxxx += this.f.k.a;
         }

         ☃xxxxxxxxxxxx++;
      }

      a(☃ / 2 - ☃xxxxxxxxxxxxx / 2 - 1, ☃xxxxxxxxxxxx - 1, ☃ / 2 + ☃xxxxxxxxxxxxx / 2 + 1, ☃xxxxxxxxxxxx + ☃xxxxxx * 9, Integer.MIN_VALUE);

      for (int ☃xxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxx < ☃xxxxx; ☃xxxxxxxxxxxxxxxx++) {
         int ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx / ☃xxxxxx;
         int ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx % ☃xxxxxx;
         int ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxx + ☃xxxxxxxxxxxxxxxxx * 5;
         int ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx * 9;
         a(☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx + 8, 553648127);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.d();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         if (☃xxxxxxxxxxxxxxxx < ☃x.size()) {
            bdc ☃xxxxxxxxxxxxxxxxxxxxx = ☃x.get(☃xxxxxxxxxxxxxxxx);
            String ☃xxxxxxxxxxxxxxxxxxxxxx = this.a(☃xxxxxxxxxxxxxxxxxxxxx);
            GameProfile ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.a();
            if (☃xxxxxxxx) {
               wn ☃xxxxxxxxxxxxxxxxxxxxxxxx = this.f.f.b(☃xxxxxxxxxxxxxxxxxxxxxxx.getId());
               boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxx != null
                  && ☃xxxxxxxxxxxxxxxxxxxxxxxx.a(wo.a)
                  && (☃xxxxxxxxxxxxxxxxxxxxxxx.getName().equals("Dinnerbone") || ☃xxxxxxxxxxxxxxxxxxxxxxx.getName().equals("Grumm"));
               this.f.P().a(☃xxxxxxxxxxxxxxxxxxxxx.g());
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = 8 + (☃xxxxxxxxxxxxxxxxxxxxxxxxx ? 8 : 0);
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = 8 * (☃xxxxxxxxxxxxxxxxxxxxxxxxx ? -1 : 1);
               avp.a(☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, 8.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx, 8, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, 8, 8, 64.0F, 64.0F);
               if (☃xxxxxxxxxxxxxxxxxxxxxxxx != null && ☃xxxxxxxxxxxxxxxxxxxxxxxx.a(wo.g)) {
                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8 + (☃xxxxxxxxxxxxxxxxxxxxxxxxx ? 8 : 0);
                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8 * (☃xxxxxxxxxxxxxxxxxxxxxxxxx ? -1 : 1);
                  avp.a(
                     ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, 40.0F, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 8, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 8, 8, 64.0F, 64.0F
                  );
               }

               ☃xxxxxxxxxxxxxxxxxxx += 9;
            }

            if (☃xxxxxxxxxxxxxxxxxxxxx.b() == adp.a.e) {
               ☃xxxxxxxxxxxxxxxxxxxxxx = a.u + ☃xxxxxxxxxxxxxxxxxxxxxx;
               this.f.k.a(☃xxxxxxxxxxxxxxxxxxxxxx, (float)☃xxxxxxxxxxxxxxxxxxx, (float)☃xxxxxxxxxxxxxxxxxxxx, -1862270977);
            } else {
               this.f.k.a(☃xxxxxxxxxxxxxxxxxxxxxx, (float)☃xxxxxxxxxxxxxxxxxxx, (float)☃xxxxxxxxxxxxxxxxxxxx, -1);
            }

            if (☃ != null && ☃xxxxxxxxxxxxxxxxxxxxx.b() != adp.a.e) {
               int ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx + ☃xx + 1;
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxx;
               if (☃xxxxxxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxx > 5) {
                  this.a(
                     ☃,
                     ☃xxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxx.getName(),
                     ☃xxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxx
                  );
               }
            }

            this.a(☃xxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx - (☃xxxxxxxx ? 9 : 0), ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx);
         }
      }

      if (☃xxxxxxxxxxxxxxx != null) {
         ☃xxxxxxxxxxxx += ☃xxxxxx * 9 + 1;
         a(
            ☃ / 2 - ☃xxxxxxxxxxxxx / 2 - 1,
            ☃xxxxxxxxxxxx - 1,
            ☃ / 2 + ☃xxxxxxxxxxxxx / 2 + 1,
            ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxx.size() * this.f.k.a,
            Integer.MIN_VALUE
         );

         for (String ☃xxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxxx) {
            int ☃xxxxxxxxxxxxxxxxxx = this.f.k.a(☃xxxxxxxxxxxxxxxxx);
            this.f.k.a(☃xxxxxxxxxxxxxxxxx, (float)(☃ / 2 - ☃xxxxxxxxxxxxxxxxxx / 2), (float)☃xxxxxxxxxxxx, -1);
            ☃xxxxxxxxxxxx += this.f.k.a;
         }
      }
   }

   protected void a(int var1, int var2, int var3, bdc var4) {
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.f.P().a(d);
      int ☃ = 0;
      int ☃x = 0;
      byte var7;
      if (☃.c() < 0) {
         var7 = 5;
      } else if (☃.c() < 150) {
         var7 = 0;
      } else if (☃.c() < 300) {
         var7 = 1;
      } else if (☃.c() < 600) {
         var7 = 2;
      } else if (☃.c() < 1000) {
         var7 = 3;
      } else {
         var7 = 4;
      }

      this.e += 100.0F;
      this.b(☃ + ☃ - 11, ☃, 0 + ☃ * 10, 176 + var7 * 8, 10, 8);
      this.e -= 100.0F;
   }

   private void a(auk var1, int var2, String var3, int var4, int var5, bdc var6) {
      int ☃ = ☃.a().c(☃, ☃).c();
      if (☃.e() == auu.a.b) {
         this.f.P().a(d);
         if (this.j == ☃.p()) {
            if (☃ < ☃.l()) {
               ☃.a(ave.J());
               ☃.b((long)(this.g.e() + 20));
            } else if (☃ > ☃.l()) {
               ☃.a(ave.J());
               ☃.b((long)(this.g.e() + 10));
            }
         }

         if (ave.J() - ☃.n() > 1000L || this.j != ☃.p()) {
            ☃.b(☃);
            ☃.c(☃);
            ☃.a(ave.J());
         }

         ☃.c(this.j);
         ☃.b(☃);
         int ☃x = ns.f(Math.max(☃, ☃.m()) / 2.0F);
         int ☃xx = Math.max(ns.f((float)(☃ / 2)), Math.max(ns.f((float)(☃.m() / 2)), 10));
         boolean ☃xxx = ☃.o() > this.g.e() && (☃.o() - this.g.e()) / 3L % 2L == 1L;
         if (☃x > 0) {
            float ☃xxxx = Math.min((float)(☃ - ☃ - 4) / ☃xx, 9.0F);
            if (☃xxxx > 3.0F) {
               for (int ☃xxxxx = ☃x; ☃xxxxx < ☃xx; ☃xxxxx++) {
                  this.a(☃ + ☃xxxxx * ☃xxxx, ☃, ☃xxx ? 25 : 16, 0, 9, 9);
               }

               for (int ☃xxxxx = 0; ☃xxxxx < ☃x; ☃xxxxx++) {
                  this.a(☃ + ☃xxxxx * ☃xxxx, ☃, ☃xxx ? 25 : 16, 0, 9, 9);
                  if (☃xxx) {
                     if (☃xxxxx * 2 + 1 < ☃.m()) {
                        this.a(☃ + ☃xxxxx * ☃xxxx, ☃, 70, 0, 9, 9);
                     }

                     if (☃xxxxx * 2 + 1 == ☃.m()) {
                        this.a(☃ + ☃xxxxx * ☃xxxx, ☃, 79, 0, 9, 9);
                     }
                  }

                  if (☃xxxxx * 2 + 1 < ☃) {
                     this.a(☃ + ☃xxxxx * ☃xxxx, ☃, ☃xxxxx >= 10 ? 160 : 52, 0, 9, 9);
                  }

                  if (☃xxxxx * 2 + 1 == ☃) {
                     this.a(☃ + ☃xxxxx * ☃xxxx, ☃, ☃xxxxx >= 10 ? 169 : 61, 0, 9, 9);
                  }
               }
            } else {
               float ☃xxxxx = ns.a(☃ / 20.0F, 0.0F, 1.0F);
               int ☃xxxxxx = (int)((1.0F - ☃xxxxx) * 255.0F) << 16 | (int)(☃xxxxx * 255.0F) << 8;
               String ☃xxxxxxx = "" + ☃ / 2.0F;
               if (☃ - this.f.k.a(☃xxxxxxx + "hp") >= ☃) {
                  ☃xxxxxxx = ☃xxxxxxx + "hp";
               }

               this.f.k.a(☃xxxxxxx, (float)((☃ + ☃) / 2 - this.f.k.a(☃xxxxxxx) / 2), (float)☃, ☃xxxxxx);
            }
         }
      } else {
         String ☃x = a.o + "" + ☃;
         this.f.k.a(☃x, (float)(☃ - this.f.k.a(☃x)), (float)☃, 16777215);
      }
   }

   public void a(eu var1) {
      this.h = ☃;
   }

   public void b(eu var1) {
      this.i = ☃;
   }

   public void a() {
      this.i = null;
      this.h = null;
   }

   static class a implements Comparator<bdc> {
      private a() {
      }

      public int a(bdc var1, bdc var2) {
         aul ☃ = ☃.i();
         aul ☃x = ☃.i();
         return ComparisonChain.start()
            .compareTrueFirst(☃.b() != adp.a.e, ☃.b() != adp.a.e)
            .compare(☃ != null ? ☃.b() : "", ☃x != null ? ☃x.b() : "")
            .compare(☃.a().getName(), ☃.a().getName())
            .result();
      }
   }
}
