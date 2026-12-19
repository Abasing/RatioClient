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
      this.f = ☃;
   }

   public void a(int var1) {
      if (this.f.t.m != wn.b.c) {
         int ☃ = this.i();
         boolean ☃x = false;
         int ☃xx = 0;
         int ☃xxx = this.i.size();
         float ☃xxxx = this.f.t.q * 0.9F + 0.1F;
         if (☃xxx > 0) {
            if (this.e()) {
               ☃x = true;
            }

            float ☃xxxxx = this.h();
            int ☃xxxxxx = ns.f(this.f() / ☃xxxxx);
            bfl.E();
            bfl.b(2.0F, 20.0F, 0.0F);
            bfl.a(☃xxxxx, ☃xxxxx, 1.0F);

            for (int ☃xxxxxxx = 0; ☃xxxxxxx + this.j < this.i.size() && ☃xxxxxxx < ☃; ☃xxxxxxx++) {
               ava ☃xxxxxxxx = this.i.get(☃xxxxxxx + this.j);
               if (☃xxxxxxxx != null) {
                  int ☃xxxxxxxxx = ☃ - ☃xxxxxxxx.b();
                  if (☃xxxxxxxxx < 200 || ☃x) {
                     double ☃xxxxxxxxxx = ☃xxxxxxxxx / 200.0;
                     ☃xxxxxxxxxx = 1.0 - ☃xxxxxxxxxx;
                     ☃xxxxxxxxxx *= 10.0;
                     ☃xxxxxxxxxx = ns.a(☃xxxxxxxxxx, 0.0, 1.0);
                     ☃xxxxxxxxxx *= ☃xxxxxxxxxx;
                     int ☃xxxxxxxxxxx = (int)(255.0 * ☃xxxxxxxxxx);
                     if (☃x) {
                        ☃xxxxxxxxxxx = 255;
                     }

                     ☃xxxxxxxxxxx = (int)(☃xxxxxxxxxxx * ☃xxxx);
                     ☃xx++;
                     if (☃xxxxxxxxxxx > 3) {
                        int ☃xxxxxxxxxxxx = 0;
                        int ☃xxxxxxxxxxxxx = -☃xxxxxxx * 9;
                        a(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx - 9, ☃xxxxxxxxxxxx + ☃xxxxxx + 4, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxx / 2 << 24);
                        String ☃xxxxxxxxxxxxxx = ☃xxxxxxxx.a().d();
                        bfl.l();
                        this.f.k.a(☃xxxxxxxxxxxxxx, (float)☃xxxxxxxxxxxx, (float)(☃xxxxxxxxxxxxx - 8), 16777215 + (☃xxxxxxxxxxx << 24));
                        bfl.c();
                        bfl.k();
                     }
                  }
               }
            }

            if (☃x) {
               int ☃xxxxxxxx = this.f.k.a;
               bfl.b(-3.0F, 0.0F, 0.0F);
               int ☃xxxxxxxxx = ☃xxx * ☃xxxxxxxx + ☃xxx;
               int ☃xxxxxxxxxxxx = ☃xx * ☃xxxxxxxx + ☃xx;
               int ☃xxxxxxxxxxxxx = this.j * ☃xxxxxxxxxxxx / ☃xxx;
               int ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx / ☃xxxxxxxxx;
               if (☃xxxxxxxxx != ☃xxxxxxxxxxxx) {
                  int ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx > 0 ? 170 : 96;
                  int ☃xxxxxxxxxxxxxxxx = this.k ? 13382451 : 3355562;
                  a(0, -☃xxxxxxxxxxxxx, 2, -☃xxxxxxxxxxxxx - ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx + (☃xxxxxxxxxxxxxxx << 24));
                  a(2, -☃xxxxxxxxxxxxx, 1, -☃xxxxxxxxxxxxx - ☃xxxxxxxxxxxxxx, 13421772 + (☃xxxxxxxxxxxxxxx << 24));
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
      this.a(☃, 0);
   }

   public void a(eu var1, int var2) {
      this.a(☃, ☃, this.f.q.e(), false);
      a.info("[CHAT] " + ☃.c());
   }

   private void a(eu var1, int var2, int var3, boolean var4) {
      if (☃ != 0) {
         this.c(☃);
      }

      int ☃ = ns.d(this.f() / this.h());
      List<eu> ☃x = avu.a(☃, ☃, this.f.k, false, false);
      boolean ☃xx = this.e();

      for (eu ☃xxx : ☃x) {
         if (☃xx && this.j > 0) {
            this.k = true;
            this.b(1);
         }

         this.i.add(0, new ava(☃, ☃xxx, ☃));
      }

      while (this.i.size() > 100) {
         this.i.remove(this.i.size() - 1);
      }

      if (!☃) {
         this.h.add(0, new ava(☃, ☃, ☃));

         while (this.h.size() > 100) {
            this.h.remove(this.h.size() - 1);
         }
      }
   }

   public void b() {
      this.i.clear();
      this.d();

      for (int ☃ = this.h.size() - 1; ☃ >= 0; ☃--) {
         ava ☃x = this.h.get(☃);
         this.a(☃x.a(), ☃x.c(), ☃x.b(), true);
      }
   }

   public List<String> c() {
      return this.g;
   }

   public void a(String var1) {
      if (this.g.isEmpty() || !this.g.get(this.g.size() - 1).equals(☃)) {
         this.g.add(☃);
      }
   }

   public void d() {
      this.j = 0;
      this.k = false;
   }

   public void b(int var1) {
      this.j += ☃;
      int ☃ = this.i.size();
      if (this.j > ☃ - this.i()) {
         this.j = ☃ - this.i();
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
         avr ☃ = new avr(this.f);
         int ☃x = ☃.e();
         float ☃xx = this.h();
         int ☃xxx = ☃ / ☃x - 3;
         int ☃xxxx = ☃ / ☃x - 27;
         ☃xxx = ns.d(☃xxx / ☃xx);
         ☃xxxx = ns.d(☃xxxx / ☃xx);
         if (☃xxx >= 0 && ☃xxxx >= 0) {
            int ☃xxxxx = Math.min(this.i(), this.i.size());
            if (☃xxx <= ns.d(this.f() / this.h()) && ☃xxxx < this.f.k.a * ☃xxxxx + ☃xxxxx) {
               int ☃xxxxxx = ☃xxxx / this.f.k.a + this.j;
               if (☃xxxxxx >= 0 && ☃xxxxxx < this.i.size()) {
                  ava ☃xxxxxxx = this.i.get(☃xxxxxx);
                  int ☃xxxxxxxx = 0;

                  for (eu ☃xxxxxxxxx : ☃xxxxxxx.a()) {
                     if (☃xxxxxxxxx instanceof fa) {
                        ☃xxxxxxxx += this.f.k.a(avu.a(((fa)☃xxxxxxxxx).g(), false));
                        if (☃xxxxxxxx > ☃xxx) {
                           return ☃xxxxxxxxx;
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
      Iterator<ava> ☃ = this.i.iterator();

      while (☃.hasNext()) {
         ava ☃x = ☃.next();
         if (☃x.c() == ☃) {
            ☃.remove();
         }
      }

      ☃ = this.h.iterator();

      while (☃.hasNext()) {
         ava ☃x = ☃.next();
         if (☃x.c() == ☃) {
            ☃.remove();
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
      int ☃ = 320;
      int ☃x = 40;
      return ns.d(☃ * (☃ - ☃x) + ☃x);
   }

   public static int b(float var0) {
      int ☃ = 180;
      int ☃x = 20;
      return ns.d(☃ * (☃ - ☃x) + ☃x);
   }

   public int i() {
      return this.g() / 9;
   }
}
