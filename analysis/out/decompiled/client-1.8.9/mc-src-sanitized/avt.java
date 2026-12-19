import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class avt extends avp {
   private static final Logger a = LogManager.getLogger();
   private final ave f;
   private final List<String> g = Lists.newArrayList();
   private final List<ava> h = Lists.newArrayList();
   private final List<ava> i = Lists.newArrayList();
   private int j;
   private boolean k;

   public avt(ave var1) {
      this.f = snowman;
   }

   public void a(int var1) {
      if (this.f.t.m != wn.b.c) {
         int snowman = this.i();
         boolean snowmanx = false;
         int snowmanxx = 0;
         int snowmanxxx = this.i.size();
         float snowmanxxxx = this.f.t.q * 0.9F + 0.1F;
         if (snowmanxxx > 0) {
            if (this.e()) {
               snowmanx = true;
            }

            float snowmanxxxxx = this.h();
            int snowmanxxxxxx = ns.f(this.f() / snowmanxxxxx);
            bfl.E();
            bfl.b(2.0F, 20.0F, 0.0F);
            bfl.a(snowmanxxxxx, snowmanxxxxx, 1.0F);

            for (int snowmanxxxxxxx = 0; snowmanxxxxxxx + this.j < this.i.size() && snowmanxxxxxxx < snowman; snowmanxxxxxxx++) {
               ava snowmanxxxxxxxx = this.i.get(snowmanxxxxxxx + this.j);
               if (snowmanxxxxxxxx != null) {
                  int snowmanxxxxxxxxx = snowman - snowmanxxxxxxxx.b();
                  if (snowmanxxxxxxxxx < 200 || snowmanx) {
                     double snowmanxxxxxxxxxx = snowmanxxxxxxxxx / 200.0;
                     snowmanxxxxxxxxxx = 1.0 - snowmanxxxxxxxxxx;
                     snowmanxxxxxxxxxx *= 10.0;
                     snowmanxxxxxxxxxx = ns.a(snowmanxxxxxxxxxx, 0.0, 1.0);
                     snowmanxxxxxxxxxx *= snowmanxxxxxxxxxx;
                     int snowmanxxxxxxxxxxx = (int)(255.0 * snowmanxxxxxxxxxx);
                     if (snowmanx) {
                        snowmanxxxxxxxxxxx = 255;
                     }

                     snowmanxxxxxxxxxxx = (int)(snowmanxxxxxxxxxxx * snowmanxxxx);
                     snowmanxx++;
                     if (snowmanxxxxxxxxxxx > 3) {
                        int snowmanxxxxxxxxxxxx = 0;
                        int snowmanxxxxxxxxxxxxx = -snowmanxxxxxxx * 9;
                        a(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx - 9, snowmanxxxxxxxxxxxx + snowmanxxxxxx + 4, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxx / 2 << 24);
                        String snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxx.a().d();
                        bfl.l();
                        this.f.k.a(snowmanxxxxxxxxxxxxxx, (float)snowmanxxxxxxxxxxxx, (float)(snowmanxxxxxxxxxxxxx - 8), 16777215 + (snowmanxxxxxxxxxxx << 24));
                        bfl.c();
                        bfl.k();
                     }
                  }
               }
            }

            if (snowmanx) {
               int snowmanxxxxxxxx = this.f.k.a;
               bfl.b(-3.0F, 0.0F, 0.0F);
               int snowmanxxxxxxxxx = snowmanxxx * snowmanxxxxxxxx + snowmanxxx;
               int snowmanxxxxxxxxxxxx = snowmanxx * snowmanxxxxxxxx + snowmanxx;
               int snowmanxxxxxxxxxxxxx = this.j * snowmanxxxxxxxxxxxx / snowmanxxx;
               int snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx / snowmanxxxxxxxxx;
               if (snowmanxxxxxxxxx != snowmanxxxxxxxxxxxx) {
                  int snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx > 0 ? 170 : 96;
                  int snowmanxxxxxxxxxxxxxxxx = this.k ? 13382451 : 3355562;
                  a(0, -snowmanxxxxxxxxxxxxx, 2, -snowmanxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx + (snowmanxxxxxxxxxxxxxxx << 24));
                  a(2, -snowmanxxxxxxxxxxxxx, 1, -snowmanxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxx, 13421772 + (snowmanxxxxxxxxxxxxxxx << 24));
               }
            }

            bfl.F();
         }
      }
   }

   public void a() {
      this.i.clear();
      this.h.clear();
      this.g.clear();
   }

   public void a(eu var1) {
      this.a(snowman, 0);
   }

   public void a(eu var1, int var2) {
      this.a(snowman, snowman, this.f.q.e(), false);
      a.info("[CHAT] " + snowman.c());
   }

   private void a(eu var1, int var2, int var3, boolean var4) {
      if (snowman != 0) {
         this.c(snowman);
      }

      int snowman = ns.d(this.f() / this.h());
      List<eu> snowmanx = avu.a(snowman, snowman, this.f.k, false, false);
      boolean snowmanxx = this.e();

      for (eu snowmanxxx : snowmanx) {
         if (snowmanxx && this.j > 0) {
            this.k = true;
            this.b(1);
         }

         this.i.add(0, new ava(snowman, snowmanxxx, snowman));
      }

      while (this.i.size() > 100) {
         this.i.remove(this.i.size() - 1);
      }

      if (!snowman) {
         this.h.add(0, new ava(snowman, snowman, snowman));

         while (this.h.size() > 100) {
            this.h.remove(this.h.size() - 1);
         }
      }
   }

   public void b() {
      this.i.clear();
      this.d();

      for (int snowman = this.h.size() - 1; snowman >= 0; snowman--) {
         ava snowmanx = this.h.get(snowman);
         this.a(snowmanx.a(), snowmanx.c(), snowmanx.b(), true);
      }
   }

   public List<String> c() {
      return this.g;
   }

   public void a(String var1) {
      if (this.g.isEmpty() || !this.g.get(this.g.size() - 1).equals(snowman)) {
         this.g.add(snowman);
      }
   }

   public void d() {
      this.j = 0;
      this.k = false;
   }

   public void b(int var1) {
      this.j += snowman;
      int snowman = this.i.size();
      if (this.j > snowman - this.i()) {
         this.j = snowman - this.i();
      }

      if (this.j <= 0) {
         this.j = 0;
         this.k = false;
      }
   }

   public eu a(int var1, int var2) {
      if (!this.e()) {
         return null;
      } else {
         avr snowman = new avr(this.f);
         int snowmanx = snowman.e();
         float snowmanxx = this.h();
         int snowmanxxx = snowman / snowmanx - 3;
         int snowmanxxxx = snowman / snowmanx - 27;
         snowmanxxx = ns.d(snowmanxxx / snowmanxx);
         snowmanxxxx = ns.d(snowmanxxxx / snowmanxx);
         if (snowmanxxx >= 0 && snowmanxxxx >= 0) {
            int snowmanxxxxx = Math.min(this.i(), this.i.size());
            if (snowmanxxx <= ns.d(this.f() / this.h()) && snowmanxxxx < this.f.k.a * snowmanxxxxx + snowmanxxxxx) {
               int snowmanxxxxxx = snowmanxxxx / this.f.k.a + this.j;
               if (snowmanxxxxxx >= 0 && snowmanxxxxxx < this.i.size()) {
                  ava snowmanxxxxxxx = this.i.get(snowmanxxxxxx);
                  int snowmanxxxxxxxx = 0;

                  for (eu snowmanxxxxxxxxx : snowmanxxxxxxx.a()) {
                     if (snowmanxxxxxxxxx instanceof fa) {
                        snowmanxxxxxxxx += this.f.k.a(avu.a(((fa)snowmanxxxxxxxxx).g(), false));
                        if (snowmanxxxxxxxx > snowmanxxx) {
                           return snowmanxxxxxxxxx;
                        }
                     }
                  }
               }

               return null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      }
   }

   public boolean e() {
      return this.f.m instanceof awv;
   }

   public void c(int var1) {
      Iterator<ava> snowman = this.i.iterator();

      while (snowman.hasNext()) {
         ava snowmanx = snowman.next();
         if (snowmanx.c() == snowman) {
            snowman.remove();
         }
      }

      snowman = this.h.iterator();

      while (snowman.hasNext()) {
         ava snowmanx = snowman.next();
         if (snowmanx.c() == snowman) {
            snowman.remove();
            break;
         }
      }
   }

   public int f() {
      return a(this.f.t.F);
   }

   public int g() {
      return b(this.e() ? this.f.t.H : this.f.t.G);
   }

   public float h() {
      return this.f.t.E;
   }

   public static int a(float var0) {
      int snowman = 320;
      int snowmanx = 40;
      return ns.d(snowman * (snowman - snowmanx) + snowmanx);
   }

   public static int b(float var0) {
      int snowman = 180;
      int snowmanx = 20;
      return ns.d(snowman * (snowman - snowmanx) + snowmanx);
   }

   public int i() {
      return this.g() / 9;
   }
}
